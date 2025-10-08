package rm;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import nm.j;
import nt0.kc;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f346920d;

    public d(e eVar, String str) {
        this.f346920d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iDelete;
        e eVarFa = ((j) n0.c(j.class)).fa();
        String str = this.f346920d;
        eVarFa.getClass();
        try {
            iDelete = eVarFa.f346924d.delete("GroupTodo", "createtime<? and username=?", new String[]{(kc.c() - e.f346921e.longValue()) + "", str});
        } catch (Exception e16) {
            m2.e("MicroMsg.roomTodo.GroupTodoStorage", "deleteExpireData Exception\uff1a[%s %s]", e16.getClass().getSimpleName(), e16.getMessage());
            iDelete = 0;
        }
        m2.j("MicroMsg.roomTodo.GroupTodoStorage", "onNotifyChange delete expire data : %s", Boolean.valueOf(iDelete > 0));
    }
}

package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.j4;
import qb2.fd;
import qb2.y5;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class c extends r62.s {

    /* renamed from: c */
    public final String f352183c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352183c = "LiveAppMsgBulletInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        tb2.e eVar = this.f342852a;
        t4 t4Var = (t4) eVar.a(t4.class);
        ArrayList arrayList = new ArrayList(ph5.d0.q(msgList, 10));
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            arrayList.add(new y5((xa1) it.next()));
        }
        t4Var.f444086g.addAll(arrayList);
        if (!j4.f304079a.E() || ((t4) eVar.a(t4.class)).f444086g.size() <= 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleBulletMsg size:");
        sb6.append(((t4) eVar.a(t4.class)).f444086g.size());
        sb6.append(',');
        List list = ((t4) eVar.a(t4.class)).f444086g;
        kotlin.jvm.internal.o.f(list, "<get-bulletCommetList>(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((fd) it5.next()).e());
        }
        sb6.append(arrayList2);
        m2.j(this.f352183c, sb6.toString(), null);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20047};
    }
}

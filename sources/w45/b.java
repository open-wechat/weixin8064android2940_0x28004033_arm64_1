package w45;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;

/* loaded from: classes7.dex */
public class b implements rw4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f388910a;

    public b(e eVar) {
        this.f388910a = eVar;
    }

    @Override // rw4.e
    public int a() {
        return this.f388910a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            e eVar = this.f388910a;
            if (i16 < eVar.getCount()) {
                p3 p3Var = (p3) eVar.getItem(i16);
                if (p3Var == null) {
                    return null;
                }
                return p3Var.l1();
            }
        }
        m2.e("MicroMsg.SearchConversationAdapter", "pos is invalid", null);
        return null;
    }
}

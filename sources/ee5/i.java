package ee5;

import android.os.Message;

/* loaded from: classes11.dex */
public class i implements q {

    /* renamed from: a */
    public final /* synthetic */ int f220780a;

    /* renamed from: b */
    public final /* synthetic */ Object f220781b;

    /* renamed from: c */
    public final /* synthetic */ o f220782c;

    public i(o oVar, int i16, Object obj) {
        this.f220782c = oVar;
        this.f220780a = i16;
        this.f220781b = obj;
    }

    @Override // ee5.q
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        boolean z16 = false;
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.f220793g == this.f220782c) {
                Message message = nVar.f220791e;
                if (message.what == this.f220780a && message.obj == this.f220781b) {
                    z16 = true;
                }
            }
            if (z16) {
                nVar.b();
            }
        }
        return z16;
    }
}

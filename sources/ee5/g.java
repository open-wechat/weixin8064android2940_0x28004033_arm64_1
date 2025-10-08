package ee5;

import android.os.Message;

/* loaded from: classes11.dex */
public class g implements q {

    /* renamed from: a */
    public final /* synthetic */ Runnable f220775a;

    /* renamed from: b */
    public final /* synthetic */ Object f220776b;

    /* renamed from: c */
    public final /* synthetic */ o f220777c;

    public g(o oVar, Runnable runnable, Object obj) {
        this.f220777c = oVar;
        this.f220775a = runnable;
        this.f220776b = obj;
    }

    @Override // ee5.q
    public boolean a(v vVar) {
        Object obj = vVar.f210811o;
        boolean z16 = false;
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (nVar.f220793g == this.f220777c) {
                Message message = nVar.f220791e;
                if (message.getCallback() == this.f220775a && message.obj == this.f220776b) {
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

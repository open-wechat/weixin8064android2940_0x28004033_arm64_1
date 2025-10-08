package s74;

import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f353594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qa0.z f353595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f353596f;

    public g1(String str, qa0.z zVar, w1 w1Var) {
        this.f353594d = str;
        this.f353595e = zVar;
        this.f353596f = w1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = (ArrayList) m1.f353628a.remove(this.f353594d);
        if (arrayList != null) {
            arrayList.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final f1 f1Var = new f1((qa0.x) it.next(), this.f353595e);
                w1 w1Var = this.f353596f;
                if (w1Var != null) {
                    ((f4) w1Var).a(new Runnable(f1Var) { // from class: s74.l1

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ di5.a f353624d;

                        {
                            kotlin.jvm.internal.o.g(f1Var, "function");
                            this.f353624d = f1Var;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f353624d.invoke();
                        }
                    });
                } else {
                    ah0.v.V(f1Var);
                }
            }
        }
    }
}

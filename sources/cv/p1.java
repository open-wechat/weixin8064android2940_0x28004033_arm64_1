package cv;

import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f206302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(WeakReference weakReference) {
        super(1);
        this.f206302d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (w6.k(str)) {
            WeakReference weakReference = this.f206302d;
            if (weakReference.get() != null) {
                e2 e2Var = e2.f206205a;
                MMActivity mMActivity = (MMActivity) weakReference.get();
                kotlin.jvm.internal.o.d(str);
                ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
                ey4.a aVar = new ey4.a();
                aVar.s(str);
                ds2.r rVar = new ds2.r();
                rVar.f215816a = true;
                rVar.f215819d.f215830a = 9;
                ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
                kotlin.jvm.internal.o.d(mMActivity);
                ((b45.d0) b0Var).da(mMActivity.getContext(), aVar, rVar);
            }
        }
        return oh5.f0.f319900a;
    }
}

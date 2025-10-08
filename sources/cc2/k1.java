package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f22377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f22378f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f22379g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.n f22380h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(p8 p8Var, kotlinx.coroutines.q qVar, boolean z16, m1 m1Var, us4.n nVar) {
        super(0);
        this.f22376d = p8Var;
        this.f22377e = qVar;
        this.f22378f = z16;
        this.f22379g = m1Var;
        this.f22380h = nVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        p8 p8Var = this.f22376d;
        MMActivity mMActivity = p8Var.f22521d;
        String string = mMActivity.getResources().getString(R.string.f9y);
        j1 j1Var = j1.f22347d;
        qp2.f fVar = new qp2.f();
        fVar.f338743c = 500L;
        new WeakReference(mMActivity);
        qp2.q qVar = new qp2.q();
        if (string != null) {
            qVar.f338764c = string;
        }
        qVar.f338765d = j1Var;
        qVar.f338767a = new WeakReference(mMActivity);
        fVar.f338742b = qVar;
        fVar.a();
        ((kotlinx.coroutines.r) this.f22377e).l(new h1(fVar));
        boolean z16 = this.f22378f;
        n1.f22451a = z16;
        m1 m1Var = this.f22379g;
        p8Var.i(16384, z16, m1Var.k(), new i1(z16, p8Var, m1Var, this.f22380h));
        fVar.b();
        return oh5.f0.f319900a;
    }
}

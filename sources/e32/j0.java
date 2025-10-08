package e32;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f218189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f218190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f218191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, n1 n1Var, boolean z16) {
        super(0);
        this.f218189d = l0Var;
        this.f218190e = n1Var;
        this.f218191f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f218189d.f218205d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderBulletUIC finderBulletUIC = (FinderBulletUIC) zVar.a((AppCompatActivity) context).e(FinderBulletUIC.class);
        if (finderBulletUIC != null) {
            f32.b bVar = (f32.b) this.f218190e;
            finderBulletUIC.R3(false, bVar.f225768o, bVar.f225767n, this.f218191f);
        }
        return oh5.f0.f319900a;
    }
}

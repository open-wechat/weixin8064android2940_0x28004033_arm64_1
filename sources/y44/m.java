package y44;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import e54.x;
import kotlin.jvm.internal.o;
import r44.f0;

/* loaded from: classes9.dex */
public final class m extends UIComponent {

    /* renamed from: f, reason: collision with root package name */
    public static final k f429761f = new k(null);

    /* renamed from: g, reason: collision with root package name */
    public static String f429762g = "";

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f429763d;

    /* renamed from: e, reason: collision with root package name */
    public int f429764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f429763d = oh5.h.a(new l(this));
    }

    public static void B3(m mVar, int i16, int i17, int i18, int i19, int i26, Object obj) {
        int iL = (i26 & 2) != 0 ? f0.f341985a.l() : i17;
        int iO0 = (i26 & 4) != 0 ? x.f218689d.n().O0() : i18;
        int iX0 = (i26 & 8) != 0 ? c54.b.x0(x.f218689d.p(), 0, 1, null) : i19;
        mVar.getClass();
        f64.o.i(f64.o.f226133a, i16, null, f429762g, 0, null, 0, iL, iO0, iX0, null, null, null, null, null, 15930, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int iL = f0.f341985a.l();
        x xVar = x.f218689d;
        int iO0 = xVar.n().O0();
        int iX0 = c54.b.x0(xVar.p(), 0, 1, null);
        Activity context = getContext();
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(j.class);
        o.f(c1VarA, "get(...)");
        f64.o.i(f64.o.f226133a, 1L, "0", f429762g, ((Number) ((oh5.n) this.f429763d).getValue()).intValue(), null, ((Number) ((oh5.n) ((j) c1VarA).f429759f).getValue()).intValue(), iL, iO0, iX0, null, null, null, null, null, 15888, null);
    }
}

package j35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class n0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f276561d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f276562e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f276563f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f276564g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f276565h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f276566i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f276567m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276561d = oh5.h.a(new h0(this));
        this.f276562e = oh5.h.a(new m0(this));
        this.f276563f = oh5.h.a(new l0(this));
        this.f276564g = oh5.h.a(new j0(this));
        this.f276565h = oh5.h.a(new k0(this));
        this.f276566i = oh5.h.a(new i0(this));
        this.f276567m = oh5.h.a(new e0(this));
    }

    public final int I3() {
        return ((Number) ((oh5.n) this.f276565h).getValue()).intValue();
    }

    public final int J3() {
        return ((Number) ((oh5.n) this.f276563f).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ea A[Catch: Exception -> 0x0149, TRY_LEAVE, TryCatch #0 {Exception -> 0x0149, blocks: (B:11:0x00ac, B:13:0x00bc, B:15:0x00c2, B:20:0x00cd, B:21:0x00ea, B:24:0x00f4, B:33:0x011d, B:26:0x0103, B:28:0x0109), top: B:41:0x00ac }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(x25.l0 r15) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j35.n0.K3(x25.l0):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new g0(this));
    }
}

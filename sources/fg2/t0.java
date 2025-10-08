package fg2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f229169a;

    /* renamed from: b, reason: collision with root package name */
    public final View f229170b;

    /* renamed from: c, reason: collision with root package name */
    public final View f229171c;

    /* renamed from: d, reason: collision with root package name */
    public final View f229172d;

    /* renamed from: e, reason: collision with root package name */
    public final View f229173e;

    /* renamed from: f, reason: collision with root package name */
    public final View f229174f;

    /* renamed from: g, reason: collision with root package name */
    public final View f229175g;

    /* renamed from: h, reason: collision with root package name */
    public final View f229176h;

    public t0(View view, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f229169a = z16;
        this.f229170b = view.findViewById(R.id.a7s);
        this.f229171c = view.findViewById(R.id.f41951i02);
        this.f229172d = view.findViewById(R.id.f41952i03);
        this.f229173e = view.findViewById(R.id.f41953i04);
        this.f229174f = view.findViewById(R.id.m3f);
        this.f229175g = view.findViewById(R.id.m3g);
        this.f229176h = view.findViewById(R.id.m3h);
    }

    public final boolean a() {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_LIVE_SQUARE_AUDIO_TIPS_COUNT_INT_SYNC;
        int iR = r2VarD.r(y2Var, 10);
        j1.u().d().x(y2Var, Integer.valueOf(iR - 1));
        return iR >= 0;
    }
}

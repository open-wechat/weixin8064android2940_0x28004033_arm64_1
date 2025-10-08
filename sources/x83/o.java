package x83;

import ah0.v;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class o extends w83.a {

    /* renamed from: a, reason: collision with root package name */
    public s83.c f421520a;

    /* renamed from: b, reason: collision with root package name */
    public b93.e f421521b;

    /* renamed from: c, reason: collision with root package name */
    public w83.d f421522c;

    /* renamed from: d, reason: collision with root package name */
    public w83.e f421523d;

    /* renamed from: e, reason: collision with root package name */
    public c93.d f421524e;

    /* renamed from: f, reason: collision with root package name */
    public long f421525f = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f421526g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f421527h;

    @Override // w83.a
    public void a(int i16) {
        b(i16, true, true);
    }

    public final void b(int i16, boolean z16, boolean z17) {
        if (!c().c()) {
            c93.d dVar = this.f421524e;
            if (dVar == null || dVar == null) {
                return;
            }
            dVar.f(i16);
            return;
        }
        if (!x3.e()) {
            c93.d dVar2 = this.f421524e;
            if (dVar2 == null || dVar2 == null) {
                return;
            }
            dVar2.f(i16);
            return;
        }
        c().f(new g(this));
        if (z17) {
            x3.h(new h(this, i16, z16));
            return;
        }
        w83.d dVar3 = this.f421522c;
        if ((dVar3 != null ? dVar3.f389835v : null) != null) {
            d(i16, z16, this.f421524e);
            return;
        }
        c93.d dVar4 = this.f421524e;
        if (dVar4 == null || dVar4 == null) {
            return;
        }
        dVar4.f(i16);
    }

    public final s83.c c() {
        s83.c cVar = this.f421520a;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("pageAdapter");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r24, boolean r25, c93.d r26) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x83.o.d(int, boolean, c93.d):void");
    }

    public void e(s83.c pageAdapter, b93.e multiTaskHelper, c93.d dVar) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        kotlin.jvm.internal.o.g(multiTaskHelper, "multiTaskHelper");
        this.f421520a = pageAdapter;
        this.f421521b = multiTaskHelper;
        this.f421524e = dVar;
        c().h(new n(this, multiTaskHelper));
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(c().getActivity(), R.anim.f34669cg);
        ViewGroup viewGroupA = c().a();
        if (viewGroupA != null) {
            v.V(new i(this, viewGroupA, interpolatorLoadInterpolator));
        }
    }
}

package y45;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.oj;

/* loaded from: classes12.dex */
public class w extends com.tencent.mm.ui.tools.r3 {

    /* renamed from: b, reason: collision with root package name */
    public final View f429939b;

    /* renamed from: c, reason: collision with root package name */
    public final v f429940c;

    /* renamed from: f, reason: collision with root package name */
    public int f429943f;

    /* renamed from: g, reason: collision with root package name */
    public int f429944g;

    /* renamed from: h, reason: collision with root package name */
    public final int f429945h;

    /* renamed from: i, reason: collision with root package name */
    public int f429946i;

    /* renamed from: k, reason: collision with root package name */
    public Runnable f429948k;

    /* renamed from: l, reason: collision with root package name */
    public Runnable f429949l;

    /* renamed from: m, reason: collision with root package name */
    public u f429950m;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f429941d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public boolean f429942e = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f429947j = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f429951n = true;

    public w(View view, v vVar) {
        this.f429939b = view;
        Activity activity = (Activity) view.getContext();
        this.f197386a = activity;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KeyBoardHeightChangeObs", "setActivity: activity:%s", activity);
        this.f429940c = vVar;
        this.f429945h = oj.j(view.getContext()) * 2;
        this.f429946i = com.tencent.mm.sdk.platformtools.d2.b(view.getContext(), true);
    }

    @Override // com.tencent.mm.ui.tools.r3
    public void b(int i16, boolean z16) {
        v vVar = this.f429940c;
        if (z16) {
            this.f429946i = i16;
            vVar.C2(true, i16);
        } else {
            vVar.C2(false, this.f429946i);
        }
        u uVar = this.f429950m;
        if (uVar != null) {
            uVar.a(z16);
        }
    }

    public void c() {
        if (eo.h.c(30) && this.f429951n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelHelper", "close. observer:%s", this);
            com.tencent.mm.ui.tools.v3.f197457a.b(this);
        }
    }

    public void d(int i16) {
        View view = this.f429939b;
        if (com.tencent.mm.sdk.platformtools.d2.j(view.getContext())) {
            if (!((eo.h.c(24) && (view.getContext() instanceof Activity)) ? ((Activity) view.getContext()).isInMultiWindowMode() : false)) {
                int i17 = this.f429943f;
                Rect rect = this.f429941d;
                int i18 = rect.bottom;
                this.f429943f = View.MeasureSpec.getSize(i16);
                view.getWindowVisibleDisplayFrame(rect);
                if (!this.f429942e) {
                    this.f429942e = i18 != rect.bottom;
                }
                int i19 = rect.bottom;
                int i26 = this.f429944g;
                int i27 = this.f429945h;
                if (i19 > i26 - i27) {
                    this.f429944g = i19;
                }
                int i28 = this.f429944g - i19;
                boolean z16 = i28 > i27;
                if (z16) {
                    this.f429946i = i28;
                }
                if (this.f429942e && z16 != this.f429947j && (eo.h.a(30) || !this.f429951n)) {
                    v vVar = this.f429940c;
                    if (i28 == i27) {
                        vVar.C2(false, this.f429946i - i28);
                        u uVar = this.f429950m;
                        if (uVar != null) {
                            uVar.a(false);
                        }
                    } else {
                        vVar.C2(z16, this.f429946i);
                        u uVar2 = this.f429950m;
                        if (uVar2 != null) {
                            uVar2.a(z16);
                        }
                    }
                }
                this.f429947j = z16;
                if ((!this.f429942e || i17 <= this.f429943f + i27) && i17 >= this.f429943f - i27) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelHelper", "onMeasure: run, %s", Boolean.valueOf(z16));
                this.f429942e = false;
                if (z16) {
                    Runnable runnable = this.f429948k;
                    if (runnable != null) {
                        runnable.run();
                        this.f429948k = null;
                        return;
                    }
                    return;
                }
                Runnable runnable2 = this.f429949l;
                if (runnable2 != null) {
                    runnable2.run();
                    this.f429949l = null;
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelHelper", "onMeasure: delay call runnable", null);
    }

    public void e(Runnable runnable) {
        this.f429949l = runnable;
        this.f429948k = null;
        this.f429939b.postDelayed(new t(this), 200L);
    }

    public void f(Runnable runnable) {
        this.f429948k = runnable;
        this.f429949l = null;
        this.f429939b.postDelayed(new s(this), 200L);
    }

    public void g() {
        if (eo.h.c(30) && this.f429951n) {
            View view = this.f429939b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InputPanelHelper", "start: observer:%s\uff0ccontext:%s", this, view.getContext());
            com.tencent.mm.ui.tools.v3.f197457a.a(this, (Activity) view.getContext(), true);
        }
    }
}

package ke;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.android.RenderMode;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class u0 extends c {

    /* renamed from: a */
    public final w f288697a;

    /* renamed from: b */
    public final w f288698b;

    /* renamed from: c */
    public final int f288699c;

    /* renamed from: d */
    public final z f288700d;

    /* renamed from: e */
    public w f288701e;

    /* renamed from: f */
    public d f288702f;

    /* renamed from: g */
    public boolean f288703g;

    /* renamed from: h */
    public q2 f288704h;

    public u0(w flutterView, w flutterImageView, int i16) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        kotlin.jvm.internal.o.g(flutterImageView, "flutterImageView");
        this.f288697a = flutterView;
        this.f288698b = flutterImageView;
        this.f288699c = i16;
        flutterView.getRenderMode();
        RenderMode renderMode = RenderMode.surface;
        flutterImageView.getRenderMode();
        RenderMode renderMode2 = RenderMode.surface;
        flutterView.setEnableSwitchSurface(false);
        flutterImageView.setEnableSwitchSurface(false);
        this.f288700d = z.f288732f;
        this.f288703g = true;
    }

    @Override // ke.x
    public void a(boolean z16) {
        n(this.f288697a, z16);
    }

    @Override // ke.x
    public void b(boolean z16) {
        m2.j("SkylineFlutterViewWrapperLegacyImpl", "setRenderSurfaceVisible(visible:" + z16 + "), id:" + this.f288699c, null);
        this.f288703g = z16;
        if (!z16) {
            w[] wVarArr = {this.f288697a, this.f288698b};
            for (int i16 = 0; i16 < 2; i16++) {
                w wVar = wVarArr[i16];
                wVar.setVisibility(4);
                wVar.setTranslationX(-wVar.getMeasuredWidth());
            }
            return;
        }
        w wVar2 = this.f288701e;
        if (wVar2 != null) {
            wVar2.setVisibility(0);
        }
        w wVar3 = this.f288701e;
        if (wVar3 == null) {
            return;
        }
        wVar3.setTranslationX(0.0f);
    }

    @Override // ke.x
    public void c() {
        q2 q2Var = this.f288704h;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f288704h = null;
        w[] wVarArr = {this.f288697a, this.f288698b};
        for (int i16 = 0; i16 < 2; i16++) {
            w wVar = wVarArr[i16];
            SkylineLogic.detachFlutterView(wVar);
            g.f288603a.c(wVar);
        }
    }

    @Override // ke.x
    public void d(boolean z16) {
        n(this.f288698b, z16);
    }

    @Override // ke.x
    public void e() {
        w wVar = this.f288701e;
        if (wVar == null) {
            n(this.f288698b, false);
        } else {
            kotlin.jvm.internal.o.d(wVar);
            n(wVar, false);
        }
    }

    @Override // ke.x
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        w[] wVarArr = {this.f288697a, this.f288698b};
        for (int i16 = 0; i16 < 2; i16++) {
            wVarArr[i16].d(context);
        }
    }

    @Override // ke.x
    public z i() {
        return this.f288700d;
    }

    @Override // ke.x
    public void j(d dVar) {
        m(this.f288697a, dVar);
        this.f288702f = dVar;
    }

    public final void n(w wVar, boolean z16) {
        StringBuilder sb6 = new StringBuilder("switchFlutterView, id:");
        int i16 = this.f288699c;
        sb6.append(i16);
        sb6.append(", target:");
        sb6.append(wVar.getRenderMode());
        sb6.append(", current:");
        w wVar2 = this.f288701e;
        sb6.append(wVar2 != null ? wVar2.getRenderMode() : null);
        sb6.append(", visible:");
        sb6.append(this.f288703g);
        m2.j("SkylineFlutterViewWrapperLegacyImpl", sb6.toString(), null);
        if (!kotlin.jvm.internal.o.b(this.f288701e, wVar)) {
            q2 q2Var = this.f288704h;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f288704h = null;
            w wVar3 = this.f288701e;
            if (wVar3 != null) {
                boolean zIsAttachedToFlutterEngine = wVar3.isAttachedToFlutterEngine();
                SkylineLogic.detachFlutterView(wVar3);
                wVar3.setWxKeyboardAction(null);
                t0 t0Var = new t0(wVar3);
                if (zIsAttachedToFlutterEngine && this.f288703g) {
                    kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    this.f288704h = kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new s0(this, t0Var, null), 2, null);
                } else {
                    t0Var.invoke();
                }
            }
        }
        this.f288701e = wVar;
        if (!wVar.isAttachedToFlutterEngine()) {
            SkylineLogic.attachFlutterEngine(i16, wVar);
            l(i16);
            m(wVar, this.f288702f);
        }
        b(this.f288703g);
    }

    @Override // ke.x
    public void setBackgroundColor(int i16) {
        w[] wVarArr = {this.f288697a, this.f288698b};
        for (int i17 = 0; i17 < 2; i17++) {
            wVarArr[i17].setBackgroundColor(i16);
        }
    }
}

package h93;

import android.content.Context;
import android.os.Looper;
import android.view.ViewGroup;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.plugin.multitask.ui.MultiTaskFloatBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l implements b93.f {

    /* renamed from: d, reason: collision with root package name */
    public e f260178d;

    /* renamed from: e, reason: collision with root package name */
    public s83.c f260179e;

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        if (o.b(Looper.getMainLooper(), Looper.myLooper())) {
            l(multiTaskInfo, aVar);
        } else {
            x3.h(new k(this, multiTaskInfo, aVar));
        }
    }

    public final void k() {
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        e eVar = new e(context);
        this.f260178d = eVar;
        s83.c cVar = this.f260179e;
        ViewGroup viewGroupA = cVar != null ? cVar.a() : null;
        MultiTaskFloatBallView multiTaskFloatBallView = eVar.f260161a;
        if (multiTaskFloatBallView != null) {
            multiTaskFloatBallView.setVisibility(8);
        }
        eVar.f260162b = viewGroupA;
        if (viewGroupA == null) {
            m2.e("MicroMsg.FloatBallContainer", "attachFloatBallViewToWindow, window manager is null", null);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.leftMargin = 0 - q0.f141674b;
        int i16 = q0.f141683k;
        int i17 = q0.f141675c;
        marginLayoutParams.topMargin = i16 - i17;
        m2.j("MicroMsg.FloatBallContainer", "attachFloatBallViewToWindow success, topMargin:" + marginLayoutParams.topMargin, null);
        int i18 = marginLayoutParams.topMargin;
        if (i18 > 0) {
            marginLayoutParams.topMargin = i18 - i17;
        }
        MultiTaskFloatBallView multiTaskFloatBallView2 = eVar.f260161a;
        if (multiTaskFloatBallView2 != null) {
            multiTaskFloatBallView2.setLayoutParams(marginLayoutParams);
        }
        try {
            viewGroupA.addView(eVar.f260161a, viewGroupA.getChildCount());
            m2.j("MicroMsg.FloatBallContainer", "attachFloatBallViewToWindow success", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallContainer", e16, "attachFloatBallViewToWindow fail", new Object[0]);
        }
    }

    public final void l(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        try {
            if (multiTaskInfo != null) {
                if (this.f260178d != null) {
                    m2.j("MicroMsg.MultiTaskUIManager", "float ball already created", null);
                    m(multiTaskInfo, aVar);
                } else {
                    m2.j("MicroMsg.MultiTaskUIManager", "float ball did not create", null);
                    k();
                    m(multiTaskInfo, aVar);
                }
            } else {
                m2.j("MicroMsg.MultiTaskUIManager", "empty ball info list", null);
                x3.h(new i(this));
                if (aVar != null) {
                    aVar.a(null);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MultiTaskUIManager", "doOnFloatBallInfoChanged exp:%s", e16);
            if (aVar != null) {
                aVar.a(null);
            }
        }
    }

    public final void m(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        e eVar = this.f260178d;
        if (!(eVar != null) || eVar == null) {
            return;
        }
        if (multiTaskInfo != null) {
            Object[] objArr = new Object[1];
            MultiTaskFloatBallView multiTaskFloatBallView = eVar.f260161a;
            objArr[0] = multiTaskFloatBallView != null ? Boolean.valueOf(multiTaskFloatBallView.f141711u) : null;
            m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, show FloatBallView %b", objArr);
            MultiTaskFloatBallView multiTaskFloatBallView2 = eVar.f260161a;
            if (multiTaskFloatBallView2 != null && !multiTaskFloatBallView2.f141711u) {
                multiTaskFloatBallView2.getVisibility();
                m2.j("MicroMsg.FloatBallView", "show without animation", null);
                multiTaskFloatBallView2.setVisibility(0);
            }
        } else {
            MultiTaskFloatBallView multiTaskFloatBallView3 = eVar.f260161a;
            if (multiTaskFloatBallView3 != null && multiTaskFloatBallView3.getVisibility() == 0) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, hide FloatBallView", null);
                MultiTaskFloatBallView multiTaskFloatBallView4 = eVar.f260161a;
                if (multiTaskFloatBallView4 != null) {
                    multiTaskFloatBallView4.l(false, false, aVar);
                }
            }
        }
        MultiTaskFloatBallView multiTaskFloatBallView5 = eVar.f260161a;
        if (multiTaskFloatBallView5 != null) {
            multiTaskFloatBallView5.h(multiTaskInfo, aVar);
        }
    }
}

package l83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h extends LinearLayout {

    /* renamed from: d */
    public final oh5.g f296610d;

    /* renamed from: e */
    public final oh5.g f296611e;

    /* renamed from: f */
    public final oh5.g f296612f;

    /* renamed from: g */
    public final androidx.lifecycle.k0 f296613g;

    /* renamed from: h */
    public final androidx.lifecycle.k0 f296614h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f296610d = oh5.h.a(new f(context));
        this.f296611e = oh5.h.a(new b(this));
        this.f296612f = oh5.h.a(new g(this));
        LayoutInflater.from(context).inflate(R.layout.c2z, (ViewGroup) this, true);
        this.f296613g = new a(this);
        this.f296614h = new e(this, context);
    }

    public final MultiTalkSmallControlIconLayout getCameraSwitcher() {
        return (MultiTalkSmallControlIconLayout) ((oh5.n) this.f296611e).getValue();
    }

    public final com.tencent.mm.plugin.multitalk.ui.b0 getViewModel() {
        return (com.tencent.mm.plugin.multitalk.ui.b0) ((oh5.n) this.f296610d).getValue();
    }

    public final MultiTalkSmallControlIconLayout getVirtualBackgroundSwitcher() {
        return (MultiTalkSmallControlIconLayout) ((oh5.n) this.f296612f).getValue();
    }

    public final void d() {
        if (getVisibility() == 0) {
            Boolean bool = (Boolean) getViewModel().f141454n.getValue();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            boolean zBooleanValue = bool.booleanValue();
            boolean zF = f();
            m2.j("MicroMsg.MT.MultiTalkAvatarControlLayout", "enable: " + zF + " cam: " + zBooleanValue, null);
            getCameraSwitcher().setVisibility(zBooleanValue ? 0 : 8);
            getVirtualBackgroundSwitcher().setVisibility((zF && zBooleanValue) ? 0 : 8);
        }
    }

    public final boolean e() {
        Boolean bool = (Boolean) getViewModel().f141454n.getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        f();
        return zBooleanValue;
    }

    public final boolean f() {
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_virtual_background_gpu_rating, 40);
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_multitalk_virtual_background_disable, false);
        int iF = um0.n.f374270d.f();
        m2.j("MicroMsg.MT.MultiTalkAvatarControlLayout", "gpuRatingLimiting: " + iSa + ", gpuRating: " + iF + ", disableVirtualBackground: " + zNa, null);
        return iF >= iSa && !zNa;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        androidx.lifecycle.k0 k0Var = this.f296614h;
        androidx.lifecycle.k0 k0Var2 = this.f296613g;
        if (i16 != 0) {
            getViewModel().f141454n.removeObserver(k0Var2);
            getViewModel().f141462v.removeObserver(k0Var);
            return;
        }
        d();
        Object context = getContext();
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar != null) {
            getViewModel().f141454n.observe(yVar, k0Var2);
            getViewModel().f141462v.observe(yVar, k0Var);
        }
        getCameraSwitcher().setOnClickListener(new c(this));
        if (e3.aa().e()) {
            MultiTalkSmallControlIconLayout cameraSwitcher = getCameraSwitcher();
            Context context2 = getContext();
            cameraSwitcher.setContentDescription(context2 != null ? context2.getString(R.string.h1s) : null);
        } else {
            MultiTalkSmallControlIconLayout cameraSwitcher2 = getCameraSwitcher();
            Context context3 = getContext();
            cameraSwitcher2.setContentDescription(context3 != null ? context3.getString(R.string.h11) : null);
        }
        getVirtualBackgroundSwitcher().setOnClickListener(new d(this));
    }
}

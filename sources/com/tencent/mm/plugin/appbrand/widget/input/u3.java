package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.ba;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public abstract class u3 extends p0 {
    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public boolean C(d4 d4Var, ge1.f fVar) {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var;
        if (d4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "updateInputPosition failed, EditText is null", null);
            return false;
        }
        int inputId = d4Var.getInputId();
        WeakReference weakReference = this.f86339o;
        if (weakReference == null || (p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "updateInputPosition(viewId : %s) failed, pageView is null", Integer.valueOf(inputId));
            return false;
        }
        ba baVar = p5Var.f81871J;
        if (baVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "updateInputPosition(viewId : %s) failed, CustomViewContainer is null", Integer.valueOf(inputId));
            return false;
        }
        Boolean bool = fVar.f237719t;
        boolean zW = baVar.w(inputId, new float[]{fVar.f237704e.intValue(), fVar.f237703d.intValue(), fVar.f237701b.intValue(), fVar.f237702c.intValue(), 0}, (bool == null || !bool.booleanValue()) ? 0 : 4, fVar.f237723x, Boolean.FALSE);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTextAreaInvokeHandler", "updateInputPosition(viewId : %s) success = %s", Integer.valueOf(inputId), Boolean.valueOf(zW));
        return zW;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public boolean k(d4 d4Var, ge1.f fVar) {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var;
        if (d4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "addInputImpl failed, EditText is null", null);
            return false;
        }
        int i16 = fVar.Q;
        WeakReference weakReference = this.f86339o;
        if (weakReference == null || (p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "addInputImpl(viewId : %s) failed, pageView is null", Integer.valueOf(i16));
            return false;
        }
        ba baVar = p5Var.f81871J;
        if (baVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "addInputImpl(viewId : %s) failed, CustomViewContainer is null", Integer.valueOf(i16));
            return false;
        }
        Boolean bool = fVar.f237719t;
        int i17 = (bool == null || !bool.booleanValue()) ? 0 : 4;
        int i18 = fVar.P;
        float[] fArr = {fVar.f237704e.intValue(), fVar.f237703d.intValue(), fVar.f237701b.intValue(), fVar.f237702c.intValue(), 0};
        Boolean bool2 = fVar.f237723x;
        boolean zE = baVar.e(d4Var, i16, i18, fArr, i17, bool2 != null && bool2.booleanValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTextAreaInvokeHandler", "addInputImpl(viewId : %s) success = %s, ", Integer.valueOf(i16), Boolean.valueOf(zE));
        return zE;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public synchronized u4 o() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void z(d4 d4Var) {
        if (d4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "removeInputImpl failed, EditText is null", null);
            return;
        }
        int inputId = d4Var.getInputId();
        View.OnFocusChangeListener onFocusChangeListener = this.f86334g;
        if (onFocusChangeListener != null) {
            ((t0.n) d4Var.f86140i).remove(onFocusChangeListener);
        }
        WeakReference weakReference = this.f86339o;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = weakReference != null ? (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get() : null;
        if (p5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "removeInputImpl(viewId : %s) failed, pageView is null", Integer.valueOf(inputId));
            return;
        }
        ba baVar = p5Var.f81871J;
        if (baVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTextAreaInvokeHandler", "removeInputImpl(viewId : %s) failed, CustomViewContainer is null", Integer.valueOf(inputId));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTextAreaInvokeHandler", "removeInputImpl(viewId : %s) success = %s", Integer.valueOf(inputId), Boolean.valueOf(baVar.r(inputId)));
        }
    }
}

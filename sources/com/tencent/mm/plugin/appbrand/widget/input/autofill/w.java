package com.tencent.mm.plugin.appbrand.widget.input.autofill;

/* loaded from: classes12.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AutoFillListPopupWindowBase f86096d;

    public w(AutoFillListPopupWindowBase autoFillListPopupWindowBase, t tVar) {
        this.f86096d = autoFillListPopupWindowBase;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f86096d.f86028d;
        if (vVar != null) {
            vVar.f86094d = true;
            vVar.requestLayout();
        }
    }
}

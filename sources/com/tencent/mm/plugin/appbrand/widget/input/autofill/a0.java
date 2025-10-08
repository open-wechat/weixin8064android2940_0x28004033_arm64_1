package com.tencent.mm.plugin.appbrand.widget.input.autofill;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AutoFillListPopupWindowBase f86046d;

    public a0(AutoFillListPopupWindowBase autoFillListPopupWindowBase, t tVar) {
        this.f86046d = autoFillListPopupWindowBase;
    }

    @Override // java.lang.Runnable
    public void run() {
        AutoFillListPopupWindowBase autoFillListPopupWindowBase = this.f86046d;
        v vVar = autoFillListPopupWindowBase.f86028d;
        if (vVar == null || vVar.getCount() <= autoFillListPopupWindowBase.f86028d.getChildCount() || autoFillListPopupWindowBase.f86028d.getChildCount() > autoFillListPopupWindowBase.f86035k) {
            return;
        }
        autoFillListPopupWindowBase.f86026b.setInputMethodMode(2);
        autoFillListPopupWindowBase.c();
    }
}

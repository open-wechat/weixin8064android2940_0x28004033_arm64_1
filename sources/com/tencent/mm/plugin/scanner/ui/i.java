package com.tencent.mm.plugin.scanner.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes13.dex */
public class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ k f150227d;

    public i(k kVar) {
        this.f150227d = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        k kVar = this.f150227d;
        kVar.M.getHeight();
        kVar.M.getLineHeight();
        if (kVar.M.getText() != null && kVar.M.getHeight() > 0 && kVar.M.getLineHeight() > 0 && kVar.R == null) {
            if (kVar.M.getHeight() / kVar.M.getLineHeight() > 5 && !kVar.Q && !kVar.P) {
                kVar.N.setVisibility(0);
                kVar.M.setMaxLines(5);
                kVar.Q = true;
                j jVar = kVar.W;
                if (jVar != null) {
                    String str = kVar.f186190q;
                    if (((str == null || str.length() <= 0) ? null : (Boolean) ((s0) jVar).f150283a.B.get(str)) == null) {
                        j jVar2 = kVar.W;
                        String str2 = kVar.f186190q;
                        Boolean bool = Boolean.FALSE;
                        s0 s0Var = (s0) jVar2;
                        s0Var.getClass();
                        if (str2 != null && str2.length() > 0) {
                            s0Var.f150283a.B.put(str2, bool);
                        }
                        com.tencent.mm.ui.base.preference.r rVar = ((s0) kVar.W).f150283a.f149964e;
                        if (rVar != null) {
                            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
                        }
                    }
                }
            }
            int height = kVar.M.getHeight() / kVar.M.getLineHeight();
        }
        kVar.M.getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }
}

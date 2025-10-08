package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;
import android.text.Selection;

/* loaded from: classes12.dex */
public class d extends r1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f86132d;

    public d(f fVar) {
        this.f86132d = fVar;
    }

    @Override // a45.e
    public void z0(String str) {
        f fVar = this.f86132d;
        if (fVar.n() != null) {
            Editable editableText = fVar.n().getEditableText();
            z4 z4Var = fVar.f86176d;
            if (z4Var != null) {
                ((s0) z4Var).a(editableText == null ? "" : editableText.toString(), Selection.getSelectionEnd(editableText), y4.CHANGED);
            }
        }
    }
}

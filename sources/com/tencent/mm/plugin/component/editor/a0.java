package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f91098d;

    public a0(b0 b0Var) {
        this.f91098d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorImageUI editorImageUI = this.f91098d.f91110g;
        com.tencent.mm.ui.widget.snackbar.j.b(editorImageUI.getString(R.string.yc), null, editorImageUI, null, null);
    }
}

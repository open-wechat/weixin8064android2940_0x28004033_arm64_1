package com.tencent.mm.plugin.component.editor;

import android.app.Dialog;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f91237d;

    public x(EditorFileUI editorFileUI, Dialog dialog) {
        this.f91237d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f91237d.dismiss();
    }
}

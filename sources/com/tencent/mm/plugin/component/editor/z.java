package com.tencent.mm.plugin.component.editor;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f91241d;

    public z(EditorImageUI editorImageUI, Dialog dialog) {
        this.f91241d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f91241d.dismiss();
    }
}

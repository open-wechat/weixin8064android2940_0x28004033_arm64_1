package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f91146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f91147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f91148f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditorFileUI f91149g;

    public i(EditorFileUI editorFileUI, int i16, long j16, long j17) {
        this.f91149g = editorFileUI;
        this.f91146d = i16;
        this.f91147e = j16;
        this.f91148f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorFileUI editorFileUI = this.f91149g;
        editorFileUI.f91043n.setProgress(this.f91146d);
        editorFileUI.f91044o.setText(editorFileUI.getString(R.string.f47134ca2, x8.S(this.f91147e), x8.S(this.f91148f)));
    }
}

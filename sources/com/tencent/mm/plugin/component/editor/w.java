package com.tencent.mm.plugin.component.editor;

import android.graphics.Bitmap;
import android.util.Base64;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class w implements r3 {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91220d;

    public w(EditorFileUI editorFileUI) {
        this.f91220d = editorFileUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        EditorFileUI editorFileUI = this.f91220d;
        editorFileUI.f91047r.stop();
        if (editorFileUI.f91051v) {
            return;
        }
        editorFileUI.f91051v = true;
        Bitmap bitmapF = t1.f(pp1.b.e(editorFileUI.f91049t), null);
        String f164603m = editorFileUI.f91047r.getF164603m();
        StringBuilder sb6 = new StringBuilder();
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        sb6.append(com.tencent.mm.plugin.sight.base.e.b());
        sb6.append("[RecordMsgFileUI] on play sight error, what=");
        sb6.append(i16);
        sb6.append(", extra=");
        sb6.append(i17);
        sb6.append(", path=");
        sb6.append(f164603m == null ? "" : f164603m);
        vs4.c.b(Base64.encodeToString(sb6.toString().getBytes(), 2), "FullScreenPlaySight");
        x3.h(new v(this, bitmapF, f164603m));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        eo.k.b();
        EditorFileUI editorFileUI = this.f91220d;
        editorFileUI.f91047r.setLoop(true);
        editorFileUI.f91047r.start();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}

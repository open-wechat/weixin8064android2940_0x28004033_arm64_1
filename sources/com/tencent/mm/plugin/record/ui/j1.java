package com.tencent.mm.plugin.record.ui;

import android.graphics.Bitmap;
import android.util.Base64;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
public class j1 implements r3 {

    /* renamed from: d */
    public final /* synthetic */ RecordMsgFileUI f146201d;

    public j1(RecordMsgFileUI recordMsgFileUI) {
        this.f146201d = recordMsgFileUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        RecordMsgFileUI recordMsgFileUI = this.f146201d;
        recordMsgFileUI.f146075r.stop();
        if (recordMsgFileUI.B) {
            return;
        }
        recordMsgFileUI.B = true;
        Bitmap bitmapI = recordMsgFileUI.A.i(recordMsgFileUI.f146080w, recordMsgFileUI.f146078u, recordMsgFileUI.f146077t);
        String f164603m = recordMsgFileUI.f146075r.getF164603m();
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
        x3.h(new i1(this, bitmapI, f164603m));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        eo.k.b();
        RecordMsgFileUI recordMsgFileUI = this.f146201d;
        recordMsgFileUI.f146075r.setLoop(true);
        recordMsgFileUI.f146075r.start();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}

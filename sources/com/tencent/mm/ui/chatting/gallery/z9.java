package com.tencent.mm.ui.chatting.gallery;

import android.util.Base64;
import android.view.View;

/* loaded from: classes3.dex */
public class z9 implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f189567d;

    public z9(ga gaVar) {
        this.f189567d = gaVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        ga gaVar = this.f189567d;
        gaVar.f188956f.start();
        gaVar.f188960j.post(new y9(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        ga gaVar = this.f189567d;
        gaVar.f188956f.stop();
        String str = (String) ((View) gaVar.f188956f).getTag();
        StringBuilder sb6 = new StringBuilder();
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        sb6.append(com.tencent.mm.plugin.sight.base.e.b());
        sb6.append("[ImageGallery] on play sight error, what=");
        sb6.append(i16);
        sb6.append(", extra=");
        sb6.append(i17);
        sb6.append(", path=");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(str == null ? "" : str);
        vs4.c.b(Base64.encodeToString(sb6.toString().getBytes(), 2), "FullScreenPlaySight");
        com.tencent.mm.sdk.platformtools.x3.h(new x9(this, str));
        gaVar.f188954d.put(str, Boolean.TRUE);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}

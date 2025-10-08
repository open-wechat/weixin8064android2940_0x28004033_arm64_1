package com.tencent.mm.ui.tools;

import java.util.HashSet;

/* loaded from: classes7.dex */
public final class wb {

    /* renamed from: a, reason: collision with root package name */
    public static final wb f197498a = new wb();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f197499b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f197500c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f197501d;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("com.tencent.mm.ui.chatting.gallery.ImageGalleryUI");
        hashSet.add("com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        hashSet.add("com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewToolUI");
        hashSet.add("com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI");
        hashSet.add("com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        hashSet.add("com.tencent.mm.compose_chatting.VoiceSeekUI");
        f197499b = hashSet;
        f197501d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_background_voice, 1) == 1;
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().a0(0, new vb());
    }

    public final void a(String toWhere) {
        kotlin.jvm.internal.o.g(toWhere, "toWhere");
        StringBuilder sb6 = new StringBuilder("jump to ");
        sb6.append(toWhere);
        sb6.append(", from:");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        sb6.append(" " + com.tencent.mm.sdk.platformtools.c4.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", sb6.toString(), null);
        if (f197499b.contains(toWhere)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "need stop set to false", null);
            b(false);
        }
    }

    public final void b(boolean z16) {
        if (f197501d) {
            f197500c = z16;
        }
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class so extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f104736d;

    /* renamed from: e */
    public final /* synthetic */ SelectLocalFileRouterUI f104737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so(String str, SelectLocalFileRouterUI selectLocalFileRouterUI) {
        super(0);
        this.f104736d = str;
        this.f104737e = selectLocalFileRouterUI;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f104736d;
        String str2 = com.tencent.mm.plugin.finder.assist.j9.f96809j + nt0.kc.c() + '_' + com.tencent.mm.sdk.platformtools.x8.X(8);
        try {
            com.tencent.mm.vfs.w6.c(str, str2);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderSelectLocalFileUI", th6, "uploadAudioTrack: copy error", new Object[0]);
        }
        String str3 = com.tencent.mm.vfs.w6.k(str2) ? str2 : str;
        dm.l lVar = new dm.l();
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104737e;
        lVar.f214949f = (go) ((oh5.n) selectLocalFileRouterUI.f103910n).getValue();
        String str4 = "upload_" + com.tencent.mm.sdk.platformtools.z2.a(str3);
        selectLocalFileRouterUI.f103911o = str4;
        lVar.field_mediaId = str4;
        lVar.field_fullpath = str3;
        lVar.field_needStorage = true;
        lVar.field_fileType = 20305;
        lVar.field_appType = 251;
        lVar.W = 8;
        lVar.field_bzScene = 2;
        lVar.A = 60;
        lVar.B = 600;
        lVar.field_priority = 2;
        if (!kotlin.jvm.internal.o.b(str2, str3)) {
            str2 = "";
        }
        selectLocalFileRouterUI.f103912p = str2;
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "uploadAudioTrack: start upload, curMediaId=" + selectLocalFileRouterUI.f103911o + ", uploadPath=" + str3 + ", originPath=" + str, null);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes13.dex */
public class PhotoEditProxy extends or4.b {
    public PhotoEditProxy(or4.k kVar) {
        super(kVar);
    }

    public int doFav(String str) {
        return ((Integer) REMOTE_CALL("doFavInMM", str)).intValue();
    }

    @or4.m
    public int doFavInMM(String str) {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
        com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 2, str);
        doFavoriteEvent.f51437g.f212569m = 44;
        doFavoriteEvent.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhotoEditProxy", "[doFavInMM] path:%s", str);
        return doFavoriteEvent.f51438h.f212683a;
    }

    public String getFullPath(String str) {
        return (String) REMOTE_CALL("getFullPathInMM", str);
    }

    @or4.m
    public String getFullPathInMM(String str) {
        return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ya(null, v55.w.f378981f, str);
    }

    public String getSelfUsername() {
        return (String) REMOTE_CALL("getSelfUsernameInMM", new Object[0]);
    }

    @or4.m
    public String getSelfUsernameInMM() {
        return nt0.w1.s();
    }

    public boolean isAutoSave() {
        return ((Boolean) REMOTE_CALL("isAutoSavePhotoInMM", new Object[0])).booleanValue();
    }

    @or4.m
    public boolean isAutoSavePhotoInMM() {
        return rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true);
    }

    public void recordImage(String str, String str2, long j16, String str3, String str4) {
        REMOTE_CALL("recordImageInMM", str, str2, Long.valueOf(j16), str3, str4);
    }

    @or4.m
    public void recordImageInMM(String str, String str2, long j16, String str3, String str4) {
    }

    public void recordVideo(String str, String str2, String str3, String str4) {
        REMOTE_CALL("recordVideoInMM", str, str2, str3, str4);
    }

    @or4.m
    public void recordVideoInMM(String str, String str2, String str3, String str4) {
    }

    public void sendImage(String str, String str2, String str3, String str4) {
        REMOTE_CALL("sendImageInMM", str, str2, str3, str4);
    }

    @or4.m
    public void sendImageInMM(String str, String str2, String str3, String str4) {
        d30.o0 o0Var = new d30.o0();
        o0Var.f207679a = 4;
        String strS = nt0.w1.s();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        k30.g gVar = new k30.g(str2, 0, strS == null ? "" : strS, str4 == null ? "" : str4, o0Var);
        gVar.f285961i = "photo_edit_send_img";
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
        ((b45.u5) p53.s1.a()).ma(str, str4);
    }
}

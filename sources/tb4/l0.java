package tb4;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f363172a = new l0();

    public final boolean a() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_video_3_4_ratio_enable, 0);
        int i16 = r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_VIDEO_RATIO_3_4_INT_SYNC", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderVideoCropLocalConfig", "init, isEnable43RatioVideo:" + iSa + ", localConfig:" + i16, null);
        return i16 != 0 ? i16 == 1 : iSa == 1;
    }
}

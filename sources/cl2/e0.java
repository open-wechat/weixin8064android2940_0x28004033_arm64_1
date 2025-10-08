package cl2;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.plugin.finder.storage.a20;
import wq4.vx0;

/* loaded from: classes2.dex */
public abstract class e0 {

    /* renamed from: a */
    public static final d0 f24667a = new d0(null);

    /* renamed from: b */
    public static final Integer[] f24668b;

    /* renamed from: c */
    public static final Integer[] f24669c;

    /* renamed from: d */
    public static final i0 f24670d;

    /* renamed from: e */
    public static i0 f24671e;

    static {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118981cb).getValue()).p()).intValue() == 1) {
            ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new b0());
        }
        f24668b = new Integer[]{3, 0, 1, 2, 4, 5, 6, 9, 7, 8, 10, 11, 12, 13, 14, 18, 20, 17, 18, 19, 21, 23, 29, 30, 31, 34, 35, 32, 36};
        f24669c = new Integer[]{0, 1, 2, 4, 5, 6, 9, 7, 8, 10, 17, 19, 23, 29, 31, 34, 35, 32};
        i0 i0Var = new i0(new a[]{new a(0, "main_v3", new vx0(), false, 8, null), new a(1, "profile_v3", new vx0(), false, 8, null), new a(2, "like_v3", new vx0(), false, 8, null), new a(3, "others_v3", new vx0(), false, 8, null), new a(4, "prefetch_v3", new vx0(), false, 8, null), new a(5, "friend_tab_v3", new vx0(), false, 8, null), new a(6, "lbs_tab_v3", new vx0(), false, 8, null), new a(7, "follow_v3", new vx0(), false, 8, null), new a(8, "machine_v3", new vx0(), false, 8, null), new a(9, "lbs_tab_section_v3", new vx0(), false, 8, null), new a(10, "fav_v3", new vx0(), false, 8, null), new a(11, "mega_video_like_v3", new vx0(), false, 8, null), new a(12, "mega_video_fav_v3", new vx0(), false, 8, null), new a(13, "mega_video_profile_v3", new vx0(), false, 8, null), new a(14, "profile_at_feed_v3", new vx0(), false, 8, null), new a(15, "nearby_live_v3", new vx0(), false, 8, null), new a(16, "nearby_live_more_v3", new vx0(), false, 8, null), new a(18, "manage_at_feed_v3", new vx0(), false, 8, null), new a(20, "profile_poi_v3", new vx0(), false, 8, null), new a(17, "music_v3", new vx0(), false, 8, null), new a(19, "qq_music_v3", new vx0(), false, 8, null), new a(18, "manage_at_feed_v3", new vx0(), false, 8, null), new a(21, "biz_profile_v3", new vx0(), false, 8, null), new a(23, "collection_v3", new vx0(), false, 8, null), new a(29, "profile_newlife_v3", new vx0(), false, 8, null), new a(30, "profile_member_card_v3", new vx0(), false, 8, null), new a(31, "all_tabv3", new vx0(), false, 8, null), new a(34, "fav_tab_videov3", new vx0(), false, 8, null), new a(35, "fav_tab_collectionv3", new vx0(), false, 8, null), new a(32, "self_historyv3", new vx0(), false, 8, null), new a(36, "timeline_lbs_fullscreen_stream_v3", new vx0(), false, 8, null)});
        f24670d = i0Var;
        f24671e = i0Var;
    }
}

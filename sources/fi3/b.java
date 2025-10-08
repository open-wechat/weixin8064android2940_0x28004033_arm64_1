package fi3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import ei3.u;
import iw1.d0;
import iw1.e0;
import oy1.e;

/* loaded from: classes10.dex */
public final class b extends u {

    /* renamed from: b */
    public static final b f229606b = new b();

    @Override // hm0.c
    public Object d() {
        return new a(0, false, 0, 0, 15, null);
    }

    @Override // hm0.c
    public void e() {
        ((a) b()).f229598b = c("StoryEditVideoBgmSwitch", 1) == 1;
        int iB = is4.a.b(a3.f181960a, 1) * 100;
        ((a) b()).f229599c = iB;
        ((a) b()).f229600d = iB;
        String str = z.f182616a;
        ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_favorite_enable, 0);
        ((a) b()).f229601e = true;
        ((a) b()).f229603g = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_image_2_video_enable, 1) == 1;
        ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_edit_tip_enable, 1);
        c("StoryFeaturedExpiredTime", 15552000);
        ((a) b()).f229605i = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_album_duration, 10);
        ((a) b()).f229602f = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_edit_lyrics_enable, 1) == 1;
        ((a) b()).f229604h = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_story_add_music_enable, 1) == 1;
    }
}

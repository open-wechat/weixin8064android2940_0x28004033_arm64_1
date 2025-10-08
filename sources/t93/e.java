package t93;

import android.content.Context;
import bv4.w;
import ca3.u;
import com.tencent.mm.plugin.music.model.player.WechatMusicLoadLibrary;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b(dependencies = {gw1.i.class})
/* loaded from: classes9.dex */
public class e extends w {
    @Override // bv4.w
    public void onCreate(Context context) {
        ka3.b.a(a3.f181960a);
        ka3.b.b(y93.c.class, new ea3.e());
        ka3.b.b(w93.i.class, new w93.h());
        ka3.b.b(ca3.f.class, new u());
        synchronized (v93.g.class) {
            if (v93.g.f380387a == null) {
                m2.j("MicroMsg.Audio.AudioPlayerCoreService", "create", null);
                v93.g.f380387a = new v93.g();
            }
        }
        com.tencent.mm.plugin.music.player.base.d.f141835a = new WechatMusicLoadLibrary();
        if (a3.q()) {
            m2.j("MicroMsg.Music.PluginMusic", "PluginMusic configure SubCoreMusic", null);
        }
    }
}

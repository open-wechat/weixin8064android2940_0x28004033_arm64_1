package com.tencent.mm.plugin.music.player.base;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import eo.b0;
import eo.d0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
class AudioPlayerUtils$DefaultMusicLoadLibrary implements j {
    private final HashMap<String, Boolean> soLoaded;

    private AudioPlayerUtils$DefaultMusicLoadLibrary() {
        this.soLoaded = new HashMap<>();
    }

    @Override // com.tencent.mm.plugin.music.player.base.j
    public boolean checkLoaded(String str) {
        return this.soLoaded.containsKey(str);
    }

    @Override // com.tencent.mm.plugin.music.player.base.j
    public String findLibPath(String str) {
        m2.j("MicroMsg.Audio.AudioPlayerUtils", "findLibPath %s", str);
        if (!((HashSet) d.f141838d).contains(str)) {
            return d0.g(str);
        }
        Set set = d0.f222277a;
        return d0.h(str, b0.f222274a);
    }

    @Override // com.tencent.mm.plugin.music.player.base.j
    public boolean load(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.Audio.AudioPlayerUtils", "LoadLibrary lib_name is null", null);
            return false;
        }
        if (this.soLoaded.containsKey(str) && this.soLoaded.get(str).booleanValue()) {
            m2.e("MicroMsg.Audio.AudioPlayerUtils", "LoadLibrary lib_name %s is loaded", str);
            return true;
        }
        if (((HashSet) d.f141838d).contains(str)) {
            d0.o(str);
        } else {
            d0.n(str);
        }
        this.soLoaded.put(str, Boolean.TRUE);
        return true;
    }

    public /* synthetic */ AudioPlayerUtils$DefaultMusicLoadLibrary(a aVar) {
        this();
    }
}

package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes.dex */
final class f implements k0 {
    private f() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc getRemovePlayingAudioPlayerGroupCount task", null);
            return new IPCInteger(((Integer) j1.u().d().m(y2.USERINFO_MUSIC_RREMOVE_PLAYING_AUDIO_PLAYER_GROUP_COUNT_INT_SYNC, Integer.valueOf(iPCInteger.f64404d))).intValue());
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc getRemovePlayingAudioPlayerGroupCount task", new Object[0]);
            return new IPCInteger(iPCInteger.f64404d);
        }
    }
}

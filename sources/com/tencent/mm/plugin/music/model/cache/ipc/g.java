package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes.dex */
final class g implements k0 {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc isSupportMixAudioByCP task", null);
            return new IPCBoolean(((Boolean) j1.u().d().m(y2.USERINFO_MUSIC_OPEN_MIX_AUDIO_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue());
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc isSupportMixAudioByCP task", new Object[0]);
            return new IPCBoolean(false);
        }
    }
}

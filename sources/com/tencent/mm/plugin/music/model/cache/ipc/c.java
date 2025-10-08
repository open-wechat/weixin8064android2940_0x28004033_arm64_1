package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes.dex */
final class c implements k0 {
    private c() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc getLastScanMusicPieceFileTime task", null);
            return new IPCLong(((Long) j1.u().d().m(y2.USERINFO_MUSIO_LAST_SCAN_MUSIC_PIECE_FILE_TIME_LONG, 0L)).longValue());
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc getLastScanMusicPieceFileTime task", new Object[0]);
            return new IPCLong(0L);
        }
    }
}

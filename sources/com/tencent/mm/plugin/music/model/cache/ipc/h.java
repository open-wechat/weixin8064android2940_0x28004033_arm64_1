package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes.dex */
final class h implements k0 {
    private h() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCLong iPCLong = (IPCLong) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc setLastScanMusicPieceFileTime task", null);
            j1.u().d().x(y2.USERINFO_MUSIO_LAST_SCAN_MUSIC_PIECE_FILE_TIME_LONG, Long.valueOf(iPCLong.f64405d));
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc setLastScanMusicPieceFileTime task", new Object[0]);
        }
        return new IPCVoid();
    }
}

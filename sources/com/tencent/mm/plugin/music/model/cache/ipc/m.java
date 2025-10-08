package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
final class m implements k0 {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCAudioParamRequest iPCAudioParamRequest = (IPCAudioParamRequest) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc updateMusicFileCacheComplete Task, musicId:%s, complete:%d", iPCAudioParamRequest.f141802d, Integer.valueOf(iPCAudioParamRequest.f141803e));
            o.d(iPCAudioParamRequest.f141802d, iPCAudioParamRequest.f141803e);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc updateMusicFileCacheComplete task", new Object[0]);
        }
        return new IPCVoid();
    }
}

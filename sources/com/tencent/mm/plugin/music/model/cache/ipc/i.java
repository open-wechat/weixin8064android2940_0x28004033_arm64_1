package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
final class i implements k0 {
    private i() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCAudioParamRequest iPCAudioParamRequest = (IPCAudioParamRequest) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc setMusicMIMETypeByMusicId Task, musicId:%s, mimeType:%s", iPCAudioParamRequest.f141802d, iPCAudioParamRequest.f141804f);
            o.c(iPCAudioParamRequest.f141802d, iPCAudioParamRequest.f141804f);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc setMusicMIMETypeByMusicId task", new Object[0]);
        }
        return new IPCVoid();
    }
}

package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
final class k implements k0 {
    private k() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCAudioParamRequest iPCAudioParamRequest = (IPCAudioParamRequest) obj;
        try {
            Object[] objArr = new Object[2];
            objArr[0] = iPCAudioParamRequest.f141802d;
            objArr[1] = Boolean.valueOf(iPCAudioParamRequest.f141805g != null);
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc updateMusicFileIndexBitCache Task, musicId:%s, bitset is valid:%b", objArr);
            o.e(iPCAudioParamRequest.f141802d, iPCAudioParamRequest.f141805g);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc updateMusicFileIndexBitCache task", new Object[0]);
        }
        return new IPCVoid();
    }
}

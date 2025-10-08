package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamResponse;
import com.tencent.mm.sdk.platformtools.m2;
import iv0.v;

/* loaded from: classes6.dex */
final class e implements k0 {
    private e() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        v vVarB;
        try {
            vVarB = o.b(((IPCString) obj).f64406d);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc getPieceMusicInfo task", new Object[0]);
        }
        if (vVarB != null) {
            return new IPCAudioParamResponse(vVarB);
        }
        m2.e("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "pmInfo is null", null);
        return new IPCAudioParamResponse();
    }
}

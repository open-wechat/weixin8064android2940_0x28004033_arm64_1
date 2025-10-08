package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
final class b implements k0 {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc getAccPath task", null);
            return new IPCString(j1.u().e());
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc getAccPath task", new Object[0]);
            return new IPCString("");
        }
    }
}

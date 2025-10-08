package com.tencent.mm.plugin.music.model.cache.ipc;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import da3.o2;

/* loaded from: classes6.dex */
final class a implements k0 {
    private a() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc deletePieceMusicInfo Task, musicId:%s", iPCString);
            String str = iPCString.f64406d;
            ia3.d dVarFa = o2.fa();
            m2.j("MicroMsg.Music.PieceMusicInfoStorage", "deletePieceMusicInfo raw=%d musicId=%s", Integer.valueOf(dVarFa.f268932e.delete("PieceMusicInfo", "musicId=?", new String[]{str})), str);
            ((on0.f) dVarFa.f268931d).remove(str);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc deletePieceMusicInfo task", new Object[0]);
        }
        return new IPCVoid();
    }
}

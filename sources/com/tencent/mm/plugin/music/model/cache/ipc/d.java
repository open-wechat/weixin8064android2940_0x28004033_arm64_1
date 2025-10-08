package com.tencent.mm.plugin.music.model.cache.ipc;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import da3.o2;

/* loaded from: classes6.dex */
final class d implements k0 {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        try {
            m2.j("MicroMsg.Audio.MusicDataSourceCrossProcessImp", "ipc getMusicMIMETypeByMusicId Task, musicId:%s", iPCString);
            ia3.c cVarX0 = o2.fa().x0(iPCString.f64406d);
            String str = null;
            if (cVarX0 == null) {
                m2.e("MicroMsg.Music.MusicDataSourceMainProcessImp", "getMusicMIMETypeByMusicId pMusic is null!'", null);
            } else {
                m2.j("MicroMsg.Music.MusicDataSourceMainProcessImp", "music field_pieceFileMIMEType:%s", cVarX0.field_pieceFileMIMEType);
                if (TextUtils.isEmpty(cVarX0.field_pieceFileMIMEType)) {
                    m2.e("MicroMsg.Music.MusicDataSourceMainProcessImp", "field_pieceFileMIMEType is null!'", null);
                } else {
                    str = cVarX0.field_pieceFileMIMEType;
                }
            }
            return new IPCString(str);
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.MusicDataSourceCrossProcessImp", e16, "ipc getMusicMIMETypeByMusicId task", new Object[0]);
            return new IPCString("");
        }
    }
}

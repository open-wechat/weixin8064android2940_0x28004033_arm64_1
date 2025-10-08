package com.tencent.mm.xwebutil;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes6.dex */
public class m implements eo.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f201476d;

    public m(String str) {
        this.f201476d = str;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0054 -> B:31:0x006e). Please report as a decompilation issue!!! */
    @Override // eo.c
    public void onChange(int i16) {
        m2.j("XFilesAudioPlayerLogic", "audioFocusHelper onChange %d", Integer.valueOf(i16));
        if (!q.b(this.f201476d)) {
            m2.e("XFilesAudioPlayerLogic", "audioFocusHelper onChange, sCurrentParams invalid", null);
            return;
        }
        ITPPlayer iTPPlayer = q.f201492a.f201502h;
        if (iTPPlayer == null) {
            m2.e("XFilesAudioPlayerLogic", "audioFocusHelper onChange, tpPlayer invalid", null);
            return;
        }
        try {
            if (i16 == -2 || i16 == -3 || i16 == -1) {
                m2.j("XFilesAudioPlayerLogic", "audioFocusHelper focus loss, try pause", null);
                if (iTPPlayer.getCurrentState() == 5) {
                    iTPPlayer.pause();
                }
            } else if (i16 != 1 && i16 != 2 && i16 != 3) {
            } else {
                m2.j("XFilesAudioPlayerLogic", "audioFocusHelper focus gain", null);
            }
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "audioFocusHelper pause error: " + th6.getMessage(), null);
            q.d("audioFocusHelper pause error ", th6);
        }
    }
}

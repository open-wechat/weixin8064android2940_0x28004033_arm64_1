package com.tencent.mm.plugin.sight.decode.model;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f152684a;

    public o(p pVar) {
        this.f152684a = pVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        m2.e("MicroMsg.SightPlayController", "on error: play %s ERROR!! %d %d", this.f152684a.f152688g.f152695c, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f152684a.f152688g.c();
        if (this.f152684a.f152688g.F == null) {
            return true;
        }
        this.f152684a.f152688g.F.a(this.f152684a.f152688g, -1);
        return true;
    }
}

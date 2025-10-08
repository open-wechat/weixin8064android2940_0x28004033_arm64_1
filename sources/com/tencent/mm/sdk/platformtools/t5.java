package com.tencent.mm.sdk.platformtools;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class t5 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f182504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f182505b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f182506c;

    public t5(String str, MediaPlayer mediaPlayer, int i16) {
        this.f182504a = str;
        this.f182505b = mediaPlayer;
        this.f182506c = i16;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(mediaPlayer == null ? -1 : mediaPlayer.hashCode());
        objArr[1] = this.f182504a;
        m2.j("MicroMsg.PlaySound", "play onPrepared mp:%d  path:%s", objArr);
        try {
            MediaPlayer mediaPlayer2 = this.f182505b;
            if (mediaPlayer2 != null) {
                mediaPlayer2.start();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.PlaySound", e16, "play failed pathId:%d", Integer.valueOf(this.f182506c));
        }
    }
}

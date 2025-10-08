package com.tencent.mm.sdk.platformtools;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class s5 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f182489a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f182490b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x5 f182491c;

    public s5(String str, MediaPlayer mediaPlayer, x5 x5Var) {
        this.f182489a = str;
        this.f182490b = mediaPlayer;
        this.f182491c = x5Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(mediaPlayer == null ? -1 : mediaPlayer.hashCode());
        objArr[1] = this.f182489a;
        m2.j("MicroMsg.PlaySound", "play completion mp:%d  path:%s", objArr);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = this.f182490b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        x5 x5Var = this.f182491c;
        if (x5Var != null) {
            x5Var.onCompletion();
        }
    }
}

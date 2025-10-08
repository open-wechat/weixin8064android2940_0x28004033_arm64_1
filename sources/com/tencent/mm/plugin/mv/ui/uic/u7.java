package com.tencent.mm.plugin.mv.ui.uic;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class u7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvSongInfoUIC f142666d;

    public u7(MusicMvSongInfoUIC musicMvSongInfoUIC) {
        this.f142666d = musicMvSongInfoUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f142666d.getActivity().finish();
    }
}

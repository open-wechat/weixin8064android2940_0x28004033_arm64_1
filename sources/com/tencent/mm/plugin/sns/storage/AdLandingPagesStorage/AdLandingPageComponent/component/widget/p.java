package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.media.MediaPlayer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f155924a;

    public p(q qVar) {
        this.f155924a = qVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob$1");
        q qVar = this.f155924a;
        m2.e("MicroMsg.SightPlayController", "on error: play %s ERROR!! %d %d", u.j(qVar.f155928g), Integer.valueOf(i16), Integer.valueOf(i17));
        qVar.f155928g.s();
        if (u.o(qVar.f155928g) != null) {
            ((x) u.o(qVar.f155928g)).a(qVar.f155928g, -1);
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob$1");
        return true;
    }
}

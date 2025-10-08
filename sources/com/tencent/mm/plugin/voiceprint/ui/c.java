package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class c implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseVoicePrintUI f166181d;

    public c(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166181d = baseVoicePrintUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        VoiceTipInfoView voiceTipInfoView = this.f166181d.f166110i;
        if (voiceTipInfoView.f166169f.getAnimation() == null) {
            TextView textView = voiceTipInfoView.f166169f;
            Context context = voiceTipInfoView.getContext();
            u0 u0Var = new u0(voiceTipInfoView);
            textView.getWidth();
            textView.getLocationInWindow(new int[2]);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34748ep);
            animationLoadAnimation.setDuration(200L);
            animationLoadAnimation.setStartOffset(0L);
            animationLoadAnimation.setRepeatCount(0);
            animationLoadAnimation.setFillAfter(true);
            animationLoadAnimation.setAnimationListener(new z0(u0Var));
            textView.startAnimation(animationLoadAnimation);
        }
        return false;
    }
}

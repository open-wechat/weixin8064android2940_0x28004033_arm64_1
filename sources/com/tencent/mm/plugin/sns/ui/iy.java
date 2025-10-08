package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class iy {

    /* renamed from: a */
    public final Context f159533a;

    /* renamed from: b */
    public final Animation f159534b;

    /* renamed from: c */
    public final Animation f159535c;

    public iy(Context context, com.tencent.mm.plugin.sns.ui.listener.i iVar, FrameLayout frameLayout, View view) {
        this.f159533a = context;
        new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 0.0f);
        this.f159534b = AnimationUtils.loadAnimation(context, R.anim.an);
        this.f159535c = new ScaleAnimation(1.0f, 1.0f, 1.0f, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f159535c = AnimationUtils.loadAnimation(context, R.anim.ao);
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("removeEmojiInfoView", "com.tencent.mm.plugin.sns.ui.TimelineEmojiInfoHelper");
        SnsMethodCalculate.markEndTimeMs("removeEmojiInfoView", "com.tencent.mm.plugin.sns.ui.TimelineEmojiInfoHelper");
        return false;
    }
}

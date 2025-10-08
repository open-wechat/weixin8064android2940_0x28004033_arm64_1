package com.tencent.mm.plugin.sns.cover.api;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import iw3.a;
import iw3.g;
import iw3.k;

/* loaded from: classes4.dex */
public abstract class AbsSnsBackPreview extends RelativeLayout implements IAbsSnsBackPreview {
    public AbsSnsBackPreview(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
    }

    public abstract int getLayoutId();

    public abstract int getType();

    public abstract void loadCover(g gVar);

    public abstract void onDestroy();

    public void onHitSnsSpring2024Action(a aVar) {
    }

    public abstract void onPause();

    public abstract void onResume();

    public void setCoverFoldStatusProvider(k kVar) {
    }
}

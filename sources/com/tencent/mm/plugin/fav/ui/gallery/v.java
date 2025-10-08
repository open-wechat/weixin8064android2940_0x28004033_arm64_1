package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f95454d;

    public v(w wVar) {
        this.f95454d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        w wVar = this.f95454d;
        wVar.f95457e.f95377d.startAnimation(AnimationUtils.loadAnimation(wVar.f95457e.f95385l, R.anim.bd));
        wVar.f95457e.f95377d.setVisibility(8);
    }
}

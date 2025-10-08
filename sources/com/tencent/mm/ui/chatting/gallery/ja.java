package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ja implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ka f189054d;

    public ja(ka kaVar) {
        this.f189054d = kaVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ka kaVar = this.f189054d;
        kaVar.f189081e.f188761h.startAnimation(AnimationUtils.loadAnimation(kaVar.f189081e.getContext(), R.anim.bd));
        kaVar.f189081e.f188761h.setVisibility(8);
    }
}

package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f130868d;

    public r(t tVar) {
        this.f130868d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f130868d;
        u uVar = tVar.f130891s;
        TextView textView = tVar.f130885m;
        String str = tVar.f130888p.username;
        uVar.getClass();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(textView.getWidth(), 0);
        valueAnimator.addUpdateListener(new p(uVar, textView));
        valueAnimator.setDuration(350L);
        valueAnimator.addListener(new q(uVar, textView, str));
        valueAnimator.start();
        if (tVar.f130885m.getTag() instanceof w) {
            w wVar = (w) tVar.f130885m.getTag();
            String str2 = wVar.f130920a;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals(tVar.f130888p.username)) {
                wVar.f130922c = valueAnimator;
                tVar.f130885m.setTag(wVar);
            }
        }
    }
}

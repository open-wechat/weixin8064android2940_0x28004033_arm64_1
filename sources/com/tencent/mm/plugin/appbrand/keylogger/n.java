package com.tencent.mm.plugin.appbrand.keylogger;

import android.content.Context;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.ui.ok;

/* loaded from: classes8.dex */
public class n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z81.a f79293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f79294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ KeyStepAnalyserDetailActivity f79295f;

    public n(KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity, z81.a aVar, Context context) {
        this.f79295f = keyStepAnalyserDetailActivity;
        this.f79293d = aVar;
        this.f79294e = context;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        z81.a aVar = this.f79293d;
        aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (aVar.getWidth() > 0) {
            float width = (ok.d(this.f79294e).x / 2) - (aVar.getWidth() / 2);
            KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity = this.f79295f;
            keyStepAnalyserDetailActivity.f79241i = width;
            keyStepAnalyserDetailActivity.f79242m = (((r1.y / 2) - (aVar.getHeight() / 2)) - keyStepAnalyserDetailActivity.findViewById(R.id.gxy).getHeight()) - keyStepAnalyserDetailActivity.findViewById(R.id.f39173ef).getHeight();
            keyStepAnalyserDetailActivity.f79243n = aVar.getWidth() / 2.0f;
            keyStepAnalyserDetailActivity.f79244o = aVar.getHeight() / 2.0f;
            float width2 = r1.x / aVar.getWidth();
            keyStepAnalyserDetailActivity.f79246q = width2;
            keyStepAnalyserDetailActivity.f79245p = width2;
            keyStepAnalyserDetailActivity.f79239g.setTranslationX(keyStepAnalyserDetailActivity.f79241i);
            keyStepAnalyserDetailActivity.f79239g.setTranslationY(keyStepAnalyserDetailActivity.f79242m);
            keyStepAnalyserDetailActivity.f79239g.setPivotX(keyStepAnalyserDetailActivity.f79243n);
            keyStepAnalyserDetailActivity.f79239g.setPivotY(keyStepAnalyserDetailActivity.f79244o);
            keyStepAnalyserDetailActivity.f79239g.setScaleX(keyStepAnalyserDetailActivity.f79245p);
            keyStepAnalyserDetailActivity.f79239g.setScaleY(keyStepAnalyserDetailActivity.f79245p);
            keyStepAnalyserDetailActivity.f79237e.requestLayout();
        }
    }
}

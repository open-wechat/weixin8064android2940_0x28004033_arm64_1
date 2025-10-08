package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f152531d;

    public j(k kVar) {
        this.f152531d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f152531d;
        View view = kVar.f152534d;
        if (view != null) {
            view.clearAnimation();
            ShakeEggAnimFrame shakeEggAnimFrame = kVar.f152536f;
            View view2 = kVar.f152534d;
            ((ArrayList) shakeEggAnimFrame.f152340d).remove(view2);
            shakeEggAnimFrame.removeView(view2);
        }
    }
}

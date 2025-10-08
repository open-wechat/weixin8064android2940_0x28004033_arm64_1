package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129742d;

    public f1(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129742d = fTSBaseVoiceSearchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f129742d.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129739d;

    public e1(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129739d = fTSBaseVoiceSearchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129739d;
        View view = fTSBaseVoiceSearchUI.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseVoiceSearchUI$7", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fTSBaseVoiceSearchUI.f129609o.setVisibility(0);
    }
}

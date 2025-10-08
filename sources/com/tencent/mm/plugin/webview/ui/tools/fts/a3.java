package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l3 f174316d;

    public a3(l3 l3Var) {
        this.f174316d = l3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f174316d.f174494x;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper$activeNewVoice2txtTrans$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper$activeNewVoice2txtTrans$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

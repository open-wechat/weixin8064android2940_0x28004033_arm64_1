package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class t3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u3 f174615d;

    public t3(u3 u3Var) {
        this.f174615d = u3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f174615d.f174623d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$17$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI$17$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}

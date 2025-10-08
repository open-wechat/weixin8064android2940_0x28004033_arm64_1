package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class j3 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f174445d;

    public j3(l3 l3Var) {
        this.f174445d = l3Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        l3 l3Var = this.f174445d;
        gw0.d dVar = l3Var.A;
        if (dVar != null) {
            dVar.stop(true);
        }
        l3Var.B.removeMessages(1);
        l3Var.B.sendMessageDelayed(l3Var.B.obtainMessage(1, 99, 0), 500);
        l3Var.c();
        l3Var.d();
        ViewGroup viewGroup = l3Var.f174487q;
        kotlin.jvm.internal.o.d(viewGroup);
        viewGroup.setVisibility(0);
        View view = l3Var.f174494x;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "resetNewVoice2SearchWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "resetNewVoice2SearchWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = l3Var.f174483m;
        kotlin.jvm.internal.o.d(view2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "resetNewVoice2SearchWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "resetNewVoice2SearchWindow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

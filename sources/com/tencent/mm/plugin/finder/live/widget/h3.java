package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h3 extends p50 {

    /* renamed from: d */
    public final /* synthetic */ o3 f111953d;

    public h3(o3 o3Var) {
        this.f111953d = o3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        View viewFindViewById = this.f111953d.f112672h.findViewById(R.id.oz4);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$genPlayerIfNeeded$2", "onVideoFirstFrameDraw", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterReplayWidget$genPlayerIfNeeded$2", "onVideoFirstFrameDraw", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

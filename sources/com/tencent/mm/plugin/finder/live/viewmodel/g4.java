package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f110662d;

    /* renamed from: e */
    public final /* synthetic */ h4 f110663e;

    public g4(View view, h4 h4Var) {
        this.f110662d = view;
        this.f110663e = h4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md2.k4 k4Var = md2.k4.f304092a;
        View view = this.f110662d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zZ1 = k4Var.Z1(context);
        h4 h4Var = this.f110663e;
        if (zZ1) {
            h4Var.B3(false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(h4Var.f110679d, "[show bubble]", null);
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.qrw);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            View viewFindViewById = view.findViewById(R.id.qrx);
            View viewFindViewById2 = view.findViewById(R.id.eqg);
            viewFindViewById2.post(new e4(h4Var, viewFindViewById2, viewInflate));
            viewFindViewById.setOnClickListener(new f4(h4Var, viewInflate));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC$initPostLayout$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC$initPostLayout$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

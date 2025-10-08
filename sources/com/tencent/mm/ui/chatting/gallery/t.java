package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a */
    public final View f189340a;

    /* renamed from: b */
    public View f189341b;

    /* renamed from: c */
    public TextView f189342c;

    /* renamed from: d */
    public ProgressBar f189343d;

    /* renamed from: e */
    public r f189344e;

    /* renamed from: f */
    public final oh5.g f189345f;

    public t(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f189340a = rootView;
        r rVar = r.f189288d;
        this.f189344e = rVar;
        this.f189345f = oh5.h.a(s.f189313d);
        View viewFindViewById = rootView.findViewById(R.id.t9m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f189341b = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(yi.s.field_download_process);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f189342c = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(yi.s.field_download_loading);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f189343d = (ProgressBar) viewFindViewById3;
        TextView textView = this.f189342c;
        if (textView == null) {
            kotlin.jvm.internal.o.o("progressText");
            throw null;
        }
        sj.b(textView);
        a(rVar);
    }

    public final void a(r state) {
        kotlin.jvm.internal.o.g(state, "state");
        if (!((Boolean) ((oh5.n) this.f189345f).getValue()).booleanValue() || this.f189344e == state) {
            return;
        }
        this.f189344e = state;
        int iOrdinal = state.ordinal();
        if (iOrdinal == 0) {
            View view = this.f189341b;
            if (view == null) {
                kotlin.jvm.internal.o.o("iconContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ProgressBar progressBar = this.f189343d;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("loadingProcess");
                throw null;
            }
            progressBar.setVisibility(8);
            TextView textView = this.f189342c;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("progressText");
                throw null;
            }
        }
        if (iOrdinal == 1) {
            View view2 = this.f189341b;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("iconContainer");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ProgressBar progressBar2 = this.f189343d;
            if (progressBar2 == null) {
                kotlin.jvm.internal.o.o("loadingProcess");
                throw null;
            }
            progressBar2.setVisibility(0);
            TextView textView2 = this.f189342c;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("progressText");
                throw null;
            }
        }
        if (iOrdinal != 2) {
            return;
        }
        View view3 = this.f189341b;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("iconContainer");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView", "setState", "(Lcom/tencent/mm/ui/chatting/gallery/DownloadProgressWrapperView$State;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ProgressBar progressBar3 = this.f189343d;
        if (progressBar3 == null) {
            kotlin.jvm.internal.o.o("loadingProcess");
            throw null;
        }
        progressBar3.setVisibility(8);
        TextView textView3 = this.f189342c;
        if (textView3 != null) {
            textView3.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("progressText");
            throw null;
        }
    }

    public final void b(int i16) {
        TextView textView = this.f189342c;
        if (textView == null) {
            kotlin.jvm.internal.o.o("progressText");
            throw null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('%');
        textView.setText(sb6.toString());
    }
}

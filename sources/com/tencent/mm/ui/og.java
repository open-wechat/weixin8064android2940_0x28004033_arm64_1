package com.tencent.mm.ui;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class og {

    /* renamed from: a */
    public final Context f196285a;

    /* renamed from: b */
    public final String f196286b;

    /* renamed from: c */
    public final String f196287c;

    /* renamed from: d */
    public final int f196288d;

    /* renamed from: e */
    public View f196289e;

    /* renamed from: f */
    public TextView f196290f;

    /* renamed from: g */
    public View f196291g;

    /* renamed from: h */
    public int f196292h;

    /* renamed from: i */
    public RelativeLayout f196293i;

    /* renamed from: j */
    public int f196294j;

    /* renamed from: k */
    public com.tencent.mm.ui.widget.dialog.c4 f196295k;

    /* renamed from: l */
    public com.tencent.mm.ui.widget.dialog.r3 f196296l;

    /* renamed from: m */
    public final androidx.lifecycle.k0 f196297m;

    public og(Context context, String filePath, String fileExt, int i16, di5.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 8) != 0 ? 3 : i16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        this.f196285a = context;
        this.f196286b = filePath;
        this.f196287c = fileExt;
        this.f196288d = i16;
        this.f196297m = new ng(this);
    }

    public final void a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View view = this.f196289e;
        if (view != null) {
        }
        View view2 = this.f196289e;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.mba) : null;
        this.f196290f = textView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        View view3 = this.f196289e;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.mbb) : null;
        this.f196291g = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "applyClickEvent", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "applyClickEvent", "(Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = this.f196289e;
        RelativeLayout relativeLayout = view4 != null ? (RelativeLayout) view4.findViewById(R.id.mbd) : null;
        this.f196293i = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(4);
        }
        RelativeLayout relativeLayout2 = this.f196293i;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new mg(this, context));
        }
    }

    public final void b() {
        RelativeLayout relativeLayout = this.f196293i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = this.f196289e;
        View viewFindViewById = view != null ? view.findViewById(R.id.mbb) : null;
        this.f196291g = viewFindViewById;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "refreshIndexLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "refreshIndexLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f196290f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f196290f;
        if (textView2 == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f196292h + 1);
        sb6.append('/');
        sb6.append(this.f196294j);
        textView2.setText(sb6.toString());
    }
}

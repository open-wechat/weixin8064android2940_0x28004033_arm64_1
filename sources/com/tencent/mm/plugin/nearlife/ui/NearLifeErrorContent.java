package com.tencent.mm.plugin.nearlife.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class NearLifeErrorContent extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f143460d;

    /* renamed from: e, reason: collision with root package name */
    public View f143461e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f143462f;

    /* renamed from: g, reason: collision with root package name */
    public View f143463g;

    /* renamed from: h, reason: collision with root package name */
    public ListView f143464h;

    public NearLifeErrorContent(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f143460d = context;
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(this.f143460d, R.layout.c5w, this);
        this.f143461e = viewInflate;
        this.f143462f = (TextView) viewInflate.findViewById(R.id.k5b);
        this.f143463g = this.f143461e.findViewById(R.id.f42451k61);
    }

    public void b(int i16) {
        if (i16 == 0) {
            this.f143462f.setVisibility(8);
            View view = this.f143463g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f143464h.setVisibility(0);
            return;
        }
        if (i16 == 1) {
            this.f143462f.setVisibility(0);
            View view2 = this.f143463g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f143464h.setVisibility(8);
            return;
        }
        if (i16 != 2) {
            return;
        }
        this.f143462f.setVisibility(8);
        View view3 = this.f143463g;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/nearlife/ui/NearLifeErrorContent", "processError", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f143464h.setVisibility(8);
    }

    public void setListView(ListView listView) {
        this.f143464h = listView;
    }

    public NearLifeErrorContent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f143460d = context;
        a();
    }
}

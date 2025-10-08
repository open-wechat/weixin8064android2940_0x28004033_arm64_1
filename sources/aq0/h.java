package aq0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class h extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f8689d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f8690e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f8691f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f8692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8689d = oh5.h.a(new d(this));
        this.f8690e = oh5.h.a(new e(this));
        this.f8691f = oh5.h.a(new f(this));
        this.f8692g = oh5.h.a(new g(this));
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        gp0.n data = (gp0.n) obj;
        kotlin.jvm.internal.o.g(data, "data");
        Object value = ((oh5.n) this.f8691f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText(String.valueOf(data.f255128c));
        oq0.p pVar = data.f255127b;
        if (pVar != null) {
            oh5.g gVar = this.f8690e;
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((ImageView) value2).setRotation(pVar.f321410b);
            Object value3 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            ((ImageView) value3).setImageBitmap(pVar.f321409a);
        }
        oh5.g gVar2 = this.f8689d;
        oh5.g gVar3 = this.f8692g;
        if (data.f255129d) {
            Object value4 = ((oh5.n) gVar3).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            View view = (View) value4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value5 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value5, "getValue(...)");
            View view2 = (View) value5;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value6 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        View view3 = (View) value6;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value7 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        View view4 = (View) value7;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/SegmentAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/SegmentData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

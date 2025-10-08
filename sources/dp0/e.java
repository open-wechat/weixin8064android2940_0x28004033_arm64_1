package dp0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.maas.base.MJID;
import cp0.v5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.n;
import oq0.p;
import pq0.a0;

/* loaded from: classes12.dex */
public final class e extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final g f215256d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f215257e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f215258f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f215259g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f215260h;

    /* renamed from: i, reason: collision with root package name */
    public MJID f215261i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, View itemView, g getCoverThumbnailCallback) {
        super(itemView);
        o.g(itemView, "itemView");
        o.g(getCoverThumbnailCallback, "getCoverThumbnailCallback");
        this.f215256d = getCoverThumbnailCallback;
        this.f215257e = oh5.h.a(new a(itemView));
        this.f215258f = oh5.h.a(new c(itemView));
        this.f215259g = oh5.h.a(new b(itemView));
        this.f215260h = oh5.h.a(new d(itemView));
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        h data = (h) obj;
        o.g(data, "data");
        MJID segmentID = data.f215263a;
        this.f215261i = segmentID;
        v5 v5Var = (v5) this.f215256d;
        v5Var.getClass();
        o.g(segmentID, "segmentID");
        a0 a0VarO4 = v5Var.f205079a.o4();
        p pVarM = a0VarO4 != null ? a0VarO4.m(segmentID) : null;
        if ((pVarM != null ? pVarM.f321409a : null) != null) {
            i().setRotation(pVarM.f321410b);
            i().setImageBitmap(pVarM.f321409a);
        }
        Object value = ((n) this.f215258f).getValue();
        o.f(value, "getValue(...)");
        String str = String.format("%.1fS", Arrays.copyOf(new Object[]{Float.valueOf(data.f215264b / 1000.0f)}, 1));
        o.f(str, "format(...)");
        ((TextView) value).setText(str);
        oh5.g gVar = this.f215260h;
        oh5.g gVar2 = this.f215259g;
        if (data.f215266d) {
            Object value2 = ((n) gVar2).getValue();
            o.f(value2, "getValue(...)");
            View view = (View) value2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value3 = ((n) gVar).getValue();
            o.f(value3, "getValue(...)");
            View view2 = (View) value3;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Object value4 = ((n) gVar2).getValue();
        o.f(value4, "getValue(...)");
        View view3 = (View) value4;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value5 = ((n) gVar).getValue();
        o.f(value5, "getValue(...)");
        View view4 = (View) value5;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/ClipStorylineSegmentsAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/adapter/SimpleSegmentInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final ImageView i() {
        Object value = ((n) this.f215257e).getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }
}

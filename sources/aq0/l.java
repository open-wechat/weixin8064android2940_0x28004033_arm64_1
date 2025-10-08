package aq0;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class l extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f8695d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f8696e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f8697f;

    /* renamed from: g, reason: collision with root package name */
    public final View f8698g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f8699h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8699h = mVar;
        this.f8695d = view;
        this.f8696e = (ImageView) view.findViewById(R.id.q7z);
        this.f8697f = (ProgressBar) view.findViewById(R.id.d3u);
        this.f8698g = view.findViewById(R.id.q4i);
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        dq0.d data = (dq0.d) obj;
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f8695d;
        view.setBackgroundResource(R.drawable.cmj);
        view.setSelected(data.f215430c);
        data.toString();
        int iOrdinal = data.f215429b.ordinal();
        ProgressBar progressBar = this.f8697f;
        if (iOrdinal == 1) {
            progressBar.setVisibility(0);
            View view2 = this.f8698g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (iOrdinal != 4) {
            progressBar.setVisibility(8);
            View view3 = this.f8698g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            progressBar.setVisibility(8);
            View view4 = this.f8698g;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fj0.a aVar = fj0.e.f229622b;
        String str = data.f215428a.f29677e;
        kotlin.jvm.internal.o.f(str, "getPreviewImageURL(...)");
        ImageView ivTextStyle = this.f8696e;
        kotlin.jvm.internal.o.f(ivTextStyle, "ivTextStyle");
        aVar.c(str, ivTextStyle, this.f8699h.f8700h);
    }
}

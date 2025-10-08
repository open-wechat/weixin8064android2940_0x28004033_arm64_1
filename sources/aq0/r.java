package aq0;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class r extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f8714d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f8715e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f8716f;

    /* renamed from: g, reason: collision with root package name */
    public final ProgressBar f8717g;

    /* renamed from: h, reason: collision with root package name */
    public final View f8718h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s f8719i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8719i = sVar;
        this.f8714d = view;
        this.f8715e = (ImageView) view.findViewById(R.id.q7x);
        this.f8716f = (ImageView) view.findViewById(R.id.q7y);
        this.f8717g = (ProgressBar) view.findViewById(R.id.d3u);
        this.f8718h = view.findViewById(R.id.q4i);
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        dq0.d data = (dq0.d) obj;
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f8714d;
        view.setBackgroundResource(R.drawable.cml);
        view.setSelected(data.f215430c);
        lo0.i iVar = lo0.i.f298885d;
        ImageView imageView = this.f8716f;
        lo0.i iVar2 = data.f215429b;
        if (iVar2 == iVar) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        lo0.i iVar3 = lo0.i.f298886e;
        ProgressBar progressBar = this.f8717g;
        if (iVar2 == iVar3) {
            progressBar.setVisibility(0);
            View view2 = this.f8718h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleFontAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleFontAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            progressBar.setVisibility(8);
            View view3 = this.f8718h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleFontAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleFontAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fj0.a aVar = fj0.e.f229622b;
        String str = data.f215428a.f29677e;
        kotlin.jvm.internal.o.f(str, "getPreviewImageURL(...)");
        ImageView ivTextFont = this.f8715e;
        kotlin.jvm.internal.o.f(ivTextFont, "ivTextFont");
        aVar.c(str, ivTextFont, this.f8719i.f8720h);
    }
}

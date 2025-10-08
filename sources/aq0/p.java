package aq0;

import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wk5.i0;

/* loaded from: classes6.dex */
public final class p extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f8710d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f8711e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f8712f;

    /* renamed from: g, reason: collision with root package name */
    public final View f8713g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f8710d = view;
        this.f8711e = (ImageView) view.findViewById(R.id.q7z);
        this.f8712f = (ProgressBar) view.findViewById(R.id.d3u);
        this.f8713g = view.findViewById(R.id.q4i);
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        dq0.d data = (dq0.d) obj;
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f8710d;
        view.setBackgroundResource(R.drawable.cmk);
        view.setSelected(data.f215430c);
        lo0.i iVar = lo0.i.f298886e;
        lo0.i iVar2 = data.f215429b;
        ProgressBar progressBar = this.f8712f;
        if (iVar2 == iVar) {
            progressBar.setVisibility(0);
            View view2 = this.f8713g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleColorAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleColorAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            progressBar.setVisibility(8);
            View view3 = this.f8713g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleColorAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/adapter/TextStyleColorAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/modes/TextMaterialInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String str = data.f215428a.f29677e;
        kotlin.jvm.internal.o.d(str);
        boolean zL = i0.l(str, ".svg", false);
        ImageView ivTextStyle = this.f8711e;
        if (!zL) {
            gj0.c cVarH = fj0.e.f229622b.h(str);
            kotlin.jvm.internal.o.f(ivTextStyle, "ivTextStyle");
            ((gj0.b) cVarH).c(ivTextStyle);
            return;
        }
        fj0.a aVar = mr0.p.f306313a;
        Uri uri = Uri.parse(str);
        kotlin.jvm.internal.o.f(uri, "parse(...)");
        String absolutePath = b4.b.a(uri).getAbsolutePath();
        kotlin.jvm.internal.o.f(absolutePath, "getAbsolutePath(...)");
        gj0.c cVarH2 = mr0.p.f306313a.h(absolutePath);
        kotlin.jvm.internal.o.f(ivTextStyle, "ivTextStyle");
        ((gj0.b) cVarH2).c(ivTextStyle);
    }
}

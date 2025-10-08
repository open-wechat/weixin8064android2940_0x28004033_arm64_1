package fp0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class c extends ro0.c {

    /* renamed from: d */
    public final TextView f232520d;

    /* renamed from: e */
    public final ImageView f232521e;

    /* renamed from: f */
    public final View f232522f;

    /* renamed from: g */
    public final View f232523g;

    /* renamed from: h */
    public final View f232524h;

    /* renamed from: i */
    public final /* synthetic */ f f232525i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f232525i = fVar;
        View viewFindViewById = itemView.findViewById(R.id.q8t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f232520d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.h5w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f232521e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.qa0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f232522f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.d3u);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f232523g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.q4i);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f232524h = viewFindViewById5;
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        gp0.k data = (gp0.k) obj;
        kotlin.jvm.internal.o.g(data, "data");
        gp0.k kVar = gp0.k.f255111f;
        boolean zB = kotlin.jvm.internal.o.b(data, kVar);
        TextView textView = this.f232520d;
        f fVar = this.f232525i;
        ImageView imageView = this.f232521e;
        if (zB) {
            textView.setVisibility(8);
            imageView.setImageResource(R.drawable.cnl);
            imageView.setAlpha(1.0f);
            View view = this.f232522f;
            int i17 = kotlin.jvm.internal.o.b(fVar.f232531i, kVar) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f232523g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f232524h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        fj0.e.f229622b.c(data.f255115c, imageView, fVar.f232530h);
        textView.setVisibility(0);
        textView.setText(data.f255114b);
        View view4 = this.f232522f;
        int i18 = kotlin.jvm.internal.o.b(fVar.f232531i, data) ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (data.f255117e == lo0.i.f298886e) {
            View view5 = this.f232523g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f232524h;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view7 = this.f232523g;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.f232524h;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterAdapter$FilterHolder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/models/FilterInfo;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

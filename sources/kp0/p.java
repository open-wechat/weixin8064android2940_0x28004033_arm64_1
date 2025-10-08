package kp0;

import android.view.View;
import android.widget.TextView;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MCRoundCornerAnimateView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class p extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f293433d;

    /* renamed from: e, reason: collision with root package name */
    public final MCRoundCornerAnimateView f293434e;

    /* renamed from: f, reason: collision with root package name */
    public final View f293435f;

    /* renamed from: g, reason: collision with root package name */
    public final View f293436g;

    /* renamed from: h, reason: collision with root package name */
    public final View f293437h;

    /* renamed from: i, reason: collision with root package name */
    public final View f293438i;

    /* renamed from: m, reason: collision with root package name */
    public final View f293439m;

    /* renamed from: n, reason: collision with root package name */
    public final View f293440n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.q8t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f293433d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.h5w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f293434e = (MCRoundCornerAnimateView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f43083qa0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f293435f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.d3u);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f293436g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.q4i);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f293437h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.hrm);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f293438i = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.qol);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f293439m = viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.qv5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f293440n = viewFindViewById8;
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        int i17;
        r data = (r) obj;
        kotlin.jvm.internal.o.g(data, "data");
        MJMaterialInfo mJMaterialInfo = r.f293441d.f293442a;
        MJMaterialInfo mJMaterialInfo2 = data.f293442a;
        boolean zB = kotlin.jvm.internal.o.b(mJMaterialInfo2, mJMaterialInfo);
        TextView textView = this.f293433d;
        MCRoundCornerAnimateView mCRoundCornerAnimateView = this.f293434e;
        boolean z16 = data.f293444c;
        if (zB) {
            mCRoundCornerAnimateView.setImageDrawable(js4.m.a(mCRoundCornerAnimateView.getContext()).getDrawable(R.drawable.f37758bu, null));
            View view = this.f293440n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(mJMaterialInfo2.f29676d);
            mCRoundCornerAnimateView.setVisibility(0);
            textView.setVisibility(0);
            View view2 = this.f293435f;
            i17 = z16 ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f293438i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f293439m;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f293437h;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f293436g;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindOriginTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view7 = this.f293440n;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        nr0.c cVar = mr0.n.f306312a;
        String str = mJMaterialInfo2.f29677e;
        kotlin.jvm.internal.o.f(str, "getPreviewImageURL(...)");
        new nr0.g(new sj0.a(str), mr0.n.f306312a).c(mCRoundCornerAnimateView);
        textView.setVisibility(0);
        textView.setText(mJMaterialInfo2.f29676d);
        lo0.i iVar = lo0.i.f298888g;
        lo0.i iVar2 = data.f293443b;
        if (iVar2 == iVar) {
            View view8 = this.f293438i;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = this.f293439m;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view10 = this.f293438i;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view11 = this.f293439m;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view12 = this.f293435f;
        i17 = z16 ? 0 : 8;
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(Integer.valueOf(i17));
        Collections.reverse(arrayList12);
        ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(view12, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (iVar2 == lo0.i.f298886e) {
            View view13 = this.f293436g;
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(0);
            Collections.reverse(arrayList13);
            ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view14 = this.f293437h;
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view15 = this.f293436g;
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(8);
        Collections.reverse(arrayList15);
        ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
        ie0.a.f(view15, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view16 = this.f293437h;
        ArrayList arrayList16 = new ArrayList();
        arrayList16.add(8);
        Collections.reverse(arrayList16);
        ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view16.setVisibility(((Integer) arrayList16.get(0)).intValue());
        ie0.a.f(view16, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionAdapter$TransitionHolder", "bindMaterialTransition", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

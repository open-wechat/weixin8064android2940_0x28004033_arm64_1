package np0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class w2 extends ro0.c {

    /* renamed from: d */
    public final TextView f313242d;

    /* renamed from: e */
    public final ImageView f313243e;

    /* renamed from: f */
    public final View f313244f;

    /* renamed from: g */
    public final View f313245g;

    /* renamed from: h */
    public final View f313246h;

    /* renamed from: i */
    public final View f313247i;

    /* renamed from: m */
    public final View f313248m;

    /* renamed from: n */
    public final /* synthetic */ z2 f313249n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(z2 z2Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f313249n = z2Var;
        View viewFindViewById = itemView.findViewById(R.id.q8t);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f313242d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.h5w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f313243e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.qa0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f313244f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.d3u);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f313245g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.q4i);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f313246h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.qhj);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f313247i = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.qol);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f313248m = viewFindViewById7;
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        op0.c data = (op0.c) obj;
        kotlin.jvm.internal.o.g(data, "data");
        MJMaterialInfo mJMaterialInfo = data.f321275a;
        String str = mJMaterialInfo.f29674b;
        lo0.i iVar = data.f321277c;
        Objects.toString(iVar);
        MJMaterialInfo mJMaterialInfo2 = op0.c.f321272e;
        com.tencent.maas.material.g gVar = mJMaterialInfo.f29673a;
        kotlin.jvm.internal.o.f(gVar, "getMaterialScene(...)");
        boolean zB = kotlin.jvm.internal.o.b(mJMaterialInfo, qo0.e.c(gVar) == qo0.d.f338336o ? op0.c.f321272e : op0.c.f321273f);
        String str2 = mJMaterialInfo.f29676d;
        TextView textView = this.f313242d;
        ImageView imageView = this.f313243e;
        boolean z16 = data.f321278d;
        if (zB) {
            imageView.setImageDrawable(js4.m.a(this.itemView.getContext()).getDrawable(R.drawable.cwo, null));
            textView.setBackground(js4.m.a(this.itemView.getContext()).getDrawable(R.color.acy, null));
            textView.setText(str2);
            imageView.setVisibility(0);
            textView.setVisibility(0);
            imageView.setPadding(0, 0, 0, 0);
            View view = this.f313244f;
            int i17 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setSelected(z16);
            View view2 = this.f313247i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f313248m;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f313246h;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f313245g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindOriginTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        fj0.a aVar = fj0.e.f229622b;
        String str3 = mJMaterialInfo.f29677e;
        kotlin.jvm.internal.o.f(str3, "getPreviewImageURL(...)");
        aVar.c(str3, imageView, this.f313249n.f313274h);
        textView.setVisibility(0);
        textView.setText(str2);
        textView.setBackground(js4.m.a(this.itemView.getContext()).getDrawable(R.color.acy, null));
        imageView.setPadding(0, 0, 0, 0);
        if (iVar == lo0.i.f298888g) {
            View view6 = this.f313247i;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = this.f313248m;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view8 = this.f313247i;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = this.f313248m;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view10 = this.f313244f;
        int i18 = z16 ? 0 : 8;
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(Integer.valueOf(i18));
        Collections.reverse(arrayList10);
        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setSelected(z16);
        if (iVar == lo0.i.f298886e) {
            View view11 = this.f313245g;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view12 = this.f313246h;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view13 = this.f313245g;
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(8);
        Collections.reverse(arrayList13);
        ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
        ie0.a.f(view13, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view14 = this.f313246h;
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(8);
        Collections.reverse(arrayList14);
        ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
        ie0.a.f(view14, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/TimbreAdapter$TimbreHolder", "bindMaterialTimbre", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/models/TimbreMaterialInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

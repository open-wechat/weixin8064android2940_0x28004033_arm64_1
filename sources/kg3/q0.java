package kg3;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class q0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f289326f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f289327g;

    /* renamed from: h, reason: collision with root package name */
    public final View f289328h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289326f = itemView.getContext();
        this.f289327g = (ImageView) itemView.findViewById(R.id.cbl);
        this.f289328h = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) {
        int i17;
        View viewFindViewById;
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        ig3.f fVar = ig3.f.f269927g;
        View view = this.f289328h;
        if (itemStatus == fVar) {
            bv3.y0.o(view, true);
        } else {
            bv3.y0.o(view, false);
        }
        t tVar = t.f289346a;
        Context context = this.f289326f;
        kotlin.jvm.internal.o.d(context);
        ig3.j jVar = this.f289164d;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.e(context, jVar, itemView, h5Var, d5Var, this.f289165e, i16, itemStatus, z16);
        View viewFindViewById2 = this.itemView.findViewById(R.id.dyf);
        View viewFindViewById3 = this.itemView.findViewById(R.id.dye);
        if (t1.b(d5Var.A)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            i17 = 8;
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById = viewFindViewById3.findViewById(R.id.cbj);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById3.findViewById(R.id.dyg);
            textView.setText(d5Var.f397101d);
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint2 = textView.getPaint();
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
        } else {
            i17 = 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = viewFindViewById2.findViewById(R.id.cbj);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2.findViewById(R.id.dyh);
            textView2.setText(d5Var.f397101d);
            TextPaint paint3 = textView2.getPaint();
            if (paint3 != null) {
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint4 = textView2.getPaint();
            if (paint4 != null) {
                paint4.setStrokeWidth(0.8f);
            }
            ((TextView) viewFindViewById2.findViewById(R.id.dyd)).setText(d5Var.A);
            viewFindViewById = viewFindViewById4;
        }
        if (d5Var.H > 0) {
            ((TextView) viewFindViewById).setVisibility(0);
            ((TextView) viewFindViewById).setText(String.valueOf(d5Var.H));
        } else {
            ((TextView) viewFindViewById).setVisibility(i17);
            ((TextView) viewFindViewById).setText("");
        }
        String str = t1.b(d5Var.L) ? d5Var.f397108m : d5Var.L;
        wu0.f fVar2 = new wu0.f();
        fVar2.f417296q = R.drawable.f37803hk;
        fVar2.f417282c = true;
        vu0.a aVarB = vu0.a.b();
        wu0.g gVarA = fVar2.a();
        ImageView imageView = this.f289327g;
        aVarB.h(str, imageView, gVarA);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(context);
        layoutParams.height = (int) ((eVar.e(context) - is4.a.b(context, 16)) * 0.5625d);
    }
}

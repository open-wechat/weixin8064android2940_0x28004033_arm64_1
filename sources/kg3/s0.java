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
public final class s0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f289343f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f289344g;

    /* renamed from: h, reason: collision with root package name */
    public final View f289345h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289343f = itemView.getContext();
        this.f289344g = (ImageView) itemView.findViewById(R.id.cbl);
        this.f289345h = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) {
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        t tVar = t.f289346a;
        Context context = this.f289343f;
        kotlin.jvm.internal.o.d(context);
        ig3.j jVar = this.f289164d;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.e(context, jVar, itemView, h5Var, d5Var, this.f289165e, i16, itemStatus, z16);
        View viewFindViewById = this.itemView.findViewById(R.id.f40925r65);
        View viewFindViewById2 = this.itemView.findViewById(R.id.f40924r64);
        if (t1.b(d5Var.A)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) viewFindViewById2.findViewById(R.id.r66);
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
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/PicArticleViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.r67);
            textView2.setText(d5Var.f397101d);
            TextPaint paint3 = textView2.getPaint();
            if (paint3 != null) {
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint4 = textView2.getPaint();
            if (paint4 != null) {
                paint4.setStrokeWidth(0.8f);
            }
            ((TextView) viewFindViewById.findViewById(R.id.f40923r63)).setText(d5Var.A);
        }
        String str = t1.b(d5Var.f397110o) ? d5Var.f397108m : d5Var.f397110o;
        wu0.f fVar = new wu0.f();
        fVar.f417296q = R.drawable.f37803hk;
        fVar.f417282c = true;
        vu0.a aVarB = vu0.a.b();
        wu0.g gVarA = fVar.a();
        ImageView imageView = this.f289344g;
        aVarB.h(str, imageView, gVarA);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(context);
        layoutParams.height = (int) ((eVar.e(context) - is4.a.b(context, 16)) * 0.428f);
    }
}

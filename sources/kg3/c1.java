package kg3;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import wq4.i5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class c1 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f289202f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f289203g;

    /* renamed from: h, reason: collision with root package name */
    public final View f289204h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f289205i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f289206m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f289207n;

    /* renamed from: o, reason: collision with root package name */
    public final View f289208o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289202f = "ThreePicViewHolder";
        this.f289203g = itemView.getContext();
        this.f289204h = itemView.findViewById(R.id.rgn);
        this.f289205i = (ImageView) itemView.findViewById(R.id.rgo);
        this.f289206m = (ImageView) itemView.findViewById(R.id.rgp);
        this.f289207n = (ImageView) itemView.findViewById(R.id.rgq);
        this.f289208o = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) {
        int i17;
        int i18;
        View viewFindViewById;
        int i19;
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        h5 h5Var = dataModel.f289197c;
        d5 d5Var = dataModel.f289196b;
        t tVar = t.f289346a;
        Context context = this.f289203g;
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
            i17 = 0;
            i18 = 8;
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById = this.itemView.findViewById(R.id.cbj);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) this.itemView.findViewById(R.id.dyg);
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
            i17 = 0;
            i18 = 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/ThreePicViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById = this.itemView.findViewById(R.id.cbj);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            TextView textView2 = (TextView) this.itemView.findViewById(R.id.dyh);
            textView2.setText(d5Var.f397101d);
            TextPaint paint3 = textView2.getPaint();
            if (paint3 != null) {
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint4 = textView2.getPaint();
            if (paint4 != null) {
                paint4.setStrokeWidth(0.8f);
            }
            ((TextView) this.itemView.findViewById(R.id.dyd)).setText(d5Var.A);
        }
        if (d5Var.H > 1) {
            ((TextView) viewFindViewById).setVisibility(i17);
            ((TextView) viewFindViewById).setText(String.valueOf(d5Var.H));
            i19 = i18;
        } else {
            i19 = i18;
            ((TextView) viewFindViewById).setVisibility(i19);
            ((TextView) viewFindViewById).setText("");
        }
        ViewGroup.LayoutParams layoutParams = this.f289204h.getLayoutParams();
        yi1.e eVar = yi1.e.f437041a;
        kotlin.jvm.internal.o.d(context);
        layoutParams.height = (int) (((((eVar.e(context) - is4.a.b(context, 16)) - is4.a.b(context, i19)) / 3.0f) / 3.0f) * 4.0f);
        if (d5Var.K.f412244d.size() < 3) {
            m2.e(this.f289202f, "PicInfoList size less 3", null);
            return;
        }
        String str = ((i5) d5Var.K.f412244d.get(i17)).f401338g;
        String str2 = ((i5) d5Var.K.f412244d.get(1)).f401338g;
        String str3 = ((i5) d5Var.K.f412244d.get(2)).f401338g;
        wu0.f fVar = new wu0.f();
        fVar.f417296q = R.drawable.f37803hk;
        fVar.f417282c = true;
        vu0.a.b().h(str, this.f289205i, fVar.a());
        wu0.f fVar2 = new wu0.f();
        fVar2.f417296q = R.drawable.f37803hk;
        fVar2.f417282c = true;
        vu0.a.b().h(str2, this.f289206m, fVar2.a());
        wu0.f fVar3 = new wu0.f();
        fVar3.f417296q = R.drawable.f37803hk;
        fVar3.f417282c = true;
        vu0.a.b().h(str3, this.f289207n, fVar3.a());
    }
}

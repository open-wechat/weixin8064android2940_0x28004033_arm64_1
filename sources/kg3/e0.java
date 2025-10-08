package kg3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b5;
import wq4.d5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f289225d;

    /* renamed from: e */
    public final /* synthetic */ h5 f289226e;

    /* renamed from: f */
    public final /* synthetic */ ig3.f f289227f;

    /* renamed from: g */
    public final /* synthetic */ boolean f289228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, h5 h5Var, ig3.f fVar, boolean z16) {
        super(1);
        this.f289225d = f0Var;
        this.f289226e = h5Var;
        this.f289227f = fVar;
        this.f289228g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ig3.f fVar = this.f289227f;
            boolean z16 = this.f289228g;
            f0 f0Var = this.f289225d;
            m2.j(f0Var.f289233e, "filling FeaturedMsgSinglePicViewHolder", null);
            View view = f0Var.f289235g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = f0Var.f289236h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ig3.f fVar2 = ig3.f.f269927g;
            View view3 = f0Var.f289243r;
            if (fVar == fVar2) {
                bv3.y0.o(view3, true);
            } else {
                bv3.y0.o(view3, false);
            }
            h5 h5Var = this.f289226e;
            d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
            b5 b5Var = h5Var.f400534i.f397929d;
            t tVar = t.f289346a;
            Context context = f0Var.f289234f;
            TextView textView = f0Var.f289237i;
            kotlin.jvm.internal.o.d(textView);
            ImageView imageView = f0Var.f289238m;
            kotlin.jvm.internal.o.d(imageView);
            tVar.d(context, textView, imageView, h5Var, fVar);
            Context context2 = f0Var.f289234f;
            ig3.j jVar = f0Var.f289232d;
            View itemView = f0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kotlin.jvm.internal.o.d(d5Var);
            kotlin.jvm.internal.o.d(b5Var);
            tVar.e(context2, jVar, itemView, h5Var, d5Var, b5Var, f0Var.getPosition(), fVar, z16);
            f0Var.f289240o.setText(d5Var.f397101d);
            boolean zK0 = x8.K0(d5Var.A);
            TextView textView2 = f0Var.f289239n;
            if (zK0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(d5Var.A);
            }
            int i16 = d5Var.H;
            TextView textView3 = f0Var.f289242q;
            if (i16 > 0) {
                textView3.setVisibility(0);
                textView3.setText(String.valueOf(d5Var.H));
            } else {
                textView3.setVisibility(8);
                textView3.setText("");
            }
            ImageView imageView2 = f0Var.f289241p;
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            yi1.e eVar = yi1.e.f437041a;
            Context context3 = f0Var.f289234f;
            layoutParams.height = (int) ((eVar.e(context3) - is4.a.b(context3, 16)) * 0.5625d);
            String str = x8.K0(d5Var.L) ? d5Var.f397108m : d5Var.L;
            wu0.f fVar3 = new wu0.f();
            fVar3.f417296q = R.drawable.hk;
            fVar3.f417282c = true;
            vu0.a.b().h(str, imageView2, fVar3.a());
        }
        return oh5.f0.f319900a;
    }
}

package ig3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b5;
import wq4.d5;
import wq4.h5;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g0 f269933d;

    /* renamed from: e */
    public final /* synthetic */ h5 f269934e;

    /* renamed from: f */
    public final /* synthetic */ f f269935f;

    /* renamed from: g */
    public final /* synthetic */ boolean f269936g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, h5 h5Var, f fVar, boolean z16) {
        super(1);
        this.f269933d = g0Var;
        this.f269934e = h5Var;
        this.f269935f = fVar;
        this.f269936g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            f fVar = this.f269935f;
            boolean z16 = this.f269936g;
            g0 g0Var = this.f269933d;
            m2.j(g0Var.f269949e, "filling FeaturedMsgSingleVideoViewHolder", null);
            View view = g0Var.f269953i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/FeaturedMsgSingleVideoViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/list/FeaturedMsgSingleVideoViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = g0Var.f269954m;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/FeaturedMsgSingleVideoViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/list/FeaturedMsgSingleVideoViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f fVar2 = f.f269927g;
            View view3 = g0Var.f269959r;
            if (fVar == fVar2) {
                y0.o(view3, true);
            } else {
                y0.o(view3, false);
            }
            h5 h5Var = this.f269934e;
            d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
            b5 b5Var = h5Var.f400534i.f397929d;
            kg3.t tVar = kg3.t.f289346a;
            Context context = g0Var.f269950f;
            TextView textView = g0Var.f269951g;
            kotlin.jvm.internal.o.d(textView);
            ImageView imageView = g0Var.f269952h;
            kotlin.jvm.internal.o.d(imageView);
            tVar.d(context, textView, imageView, h5Var, fVar);
            g0Var.f269955n.setText(d5Var.A);
            g0Var.f269957p.setText(d5Var.f397101d);
            g0Var.f269956o.setText(rn0.f0.d(d5Var.f397126z));
            ImageView imageView2 = g0Var.f269958q;
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            yi1.e eVar = yi1.e.f437041a;
            Context context2 = g0Var.f269950f;
            layoutParams.height = (int) ((eVar.e(context2) - is4.a.b(context2, 16)) * 0.5625d);
            String str = x8.K0(d5Var.L) ? d5Var.f397108m : d5Var.L;
            wu0.f fVar3 = new wu0.f();
            fVar3.f417296q = R.drawable.hk;
            fVar3.f417282c = true;
            vu0.a.b().h(str, imageView2, fVar3.a());
            Context context3 = g0Var.f269950f;
            j jVar = g0Var.f269948d;
            View itemView = g0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kotlin.jvm.internal.o.d(b5Var);
            tVar.e(context3, jVar, itemView, h5Var, d5Var, b5Var, g0Var.getPosition(), fVar, z16);
        }
        return oh5.f0.f319900a;
    }
}

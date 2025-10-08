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
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d0 f289198d;

    /* renamed from: e */
    public final /* synthetic */ h5 f289199e;

    /* renamed from: f */
    public final /* synthetic */ ig3.f f289200f;

    /* renamed from: g */
    public final /* synthetic */ boolean f289201g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, h5 h5Var, ig3.f fVar, boolean z16) {
        super(1);
        this.f289198d = d0Var;
        this.f289199e = h5Var;
        this.f289200f = fVar;
        this.f289201g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ig3.f fVar = this.f289200f;
            boolean z16 = this.f289201g;
            d0 d0Var = this.f289198d;
            m2.j(d0Var.f289212e, "filling FeaturedMsgSinglePicArticleViewHolder", null);
            View view = d0Var.f289214g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicArticleViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicArticleViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = d0Var.f289215h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicArticleViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSinglePicArticleViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ig3.f fVar2 = ig3.f.f269927g;
            View view3 = d0Var.f289221q;
            if (fVar == fVar2) {
                bv3.y0.o(view3, true);
            } else {
                bv3.y0.o(view3, false);
            }
            h5 h5Var = this.f289199e;
            d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
            b5 b5Var = h5Var.f400534i.f397929d;
            t tVar = t.f289346a;
            Context context = d0Var.f289213f;
            TextView textView = d0Var.f289216i;
            kotlin.jvm.internal.o.d(textView);
            ImageView imageView = d0Var.f289217m;
            kotlin.jvm.internal.o.d(imageView);
            tVar.d(context, textView, imageView, h5Var, fVar);
            Context context2 = d0Var.f289213f;
            ig3.j jVar = d0Var.f289211d;
            View itemView = d0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kotlin.jvm.internal.o.d(d5Var);
            kotlin.jvm.internal.o.d(b5Var);
            tVar.e(context2, jVar, itemView, h5Var, d5Var, b5Var, d0Var.getPosition(), fVar, z16);
            d0Var.f289219o.setText(d5Var.f397101d);
            boolean zK0 = x8.K0(d5Var.A);
            TextView textView2 = d0Var.f289218n;
            if (zK0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(d5Var.A);
            }
            ImageView imageView2 = d0Var.f289220p;
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            yi1.e eVar = yi1.e.f437041a;
            Context context3 = d0Var.f289213f;
            layoutParams.height = (int) ((eVar.e(context3) - is4.a.b(context3, 16)) * 0.428f);
            String str = x8.K0(d5Var.f397110o) ? d5Var.f397108m : d5Var.f397110o;
            wu0.f fVar3 = new wu0.f();
            fVar3.f417296q = R.drawable.hk;
            fVar3.f417282c = true;
            vu0.a.b().h(str, imageView2, fVar3.a());
        }
        return oh5.f0.f319900a;
    }
}

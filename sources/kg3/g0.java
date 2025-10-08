package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import yy0.t1;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f289245d;

    /* renamed from: e */
    public final /* synthetic */ h5 f289246e;

    /* renamed from: f */
    public final /* synthetic */ ig3.f f289247f;

    /* renamed from: g */
    public final /* synthetic */ boolean f289248g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, h5 h5Var, ig3.f fVar, boolean z16) {
        super(1);
        this.f289245d = h0Var;
        this.f289246e = h5Var;
        this.f289247f = fVar;
        this.f289248g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            h5 h5Var = this.f289246e;
            ig3.f fVar = this.f289247f;
            boolean z16 = this.f289248g;
            h0 h0Var = this.f289245d;
            String str = h0Var.f289251e;
            m2.j(str, "filling FeaturedMsgSingleTextViewHolder", null);
            View view = h0Var.f289257n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleTextViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleTextViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = h0Var.f289258o;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleTextViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleTextViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ig3.f fVar2 = ig3.f.f269927g;
            View view3 = h0Var.f289263t;
            if (fVar == fVar2) {
                bv3.y0.o(view3, true);
            } else {
                bv3.y0.o(view3, false);
            }
            t tVar = t.f289346a;
            Context context = h0Var.f289252f;
            TextView textView = h0Var.f289255i;
            kotlin.jvm.internal.o.d(textView);
            ImageView imageView = h0Var.f289256m;
            kotlin.jvm.internal.o.d(imageView);
            tVar.d(context, textView, imageView, h5Var, fVar);
            View view4 = h0Var.f289254h;
            view4.setPadding(is4.a.b(view4.getContext(), 12), is4.a.b(view4.getContext(), 16), 0, is4.a.b(view4.getContext(), 12));
            if (h5Var.f400529d.f405389e == 1) {
                m2.j(str, "filling old text", null);
                h0Var.h(h5Var.f400530e.f402895d.toString(), h5Var, null, fVar, z16);
            } else {
                d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
                b5 b5Var = h5Var.f400534i.f397929d;
                Context context2 = h0Var.f289252f;
                ig3.j jVar = h0Var.f289250d;
                View itemView = h0Var.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                kotlin.jvm.internal.o.d(d5Var);
                kotlin.jvm.internal.o.d(b5Var);
                tVar.e(context2, jVar, itemView, h5Var, d5Var, b5Var, h0Var.getPosition(), fVar, z16);
                boolean zB = t1.b(d5Var.A);
                TextView textView2 = h0Var.f289259p;
                if (zB) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(d5Var.A);
                }
                h0Var.h(d5Var.f397101d.toString(), h5Var, d5Var.Y, fVar, z16);
            }
        }
        return oh5.f0.f319900a;
    }
}

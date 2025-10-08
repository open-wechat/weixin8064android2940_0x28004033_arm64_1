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
import wq4.i5;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j0 f289269d;

    /* renamed from: e */
    public final /* synthetic */ h5 f289270e;

    /* renamed from: f */
    public final /* synthetic */ ig3.f f289271f;

    /* renamed from: g */
    public final /* synthetic */ boolean f289272g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, h5 h5Var, ig3.f fVar, boolean z16) {
        super(1);
        this.f289269d = j0Var;
        this.f289270e = h5Var;
        this.f289271f = fVar;
        this.f289272g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ig3.f fVar = this.f289271f;
            boolean z16 = this.f289272g;
            j0 j0Var = this.f289269d;
            String str = j0Var.f289275e;
            m2.j(str, "filling FeaturedMsgThreePicViewHolder", null);
            View view = j0Var.f289277g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgThreePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgThreePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = j0Var.f289278h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgThreePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgThreePicViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ig3.f fVar2 = ig3.f.f269927g;
            View view3 = j0Var.f289288u;
            if (fVar == fVar2) {
                bv3.y0.o(view3, true);
            } else {
                bv3.y0.o(view3, false);
            }
            h5 h5Var = this.f289270e;
            d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
            b5 b5Var = h5Var.f400534i.f397929d;
            t tVar = t.f289346a;
            Context context = j0Var.f289276f;
            TextView textView = j0Var.f289279i;
            kotlin.jvm.internal.o.d(textView);
            ImageView imageView = j0Var.f289280m;
            kotlin.jvm.internal.o.d(imageView);
            tVar.d(context, textView, imageView, h5Var, fVar);
            Context context2 = j0Var.f289276f;
            ig3.j jVar = j0Var.f289274d;
            View itemView = j0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kotlin.jvm.internal.o.d(d5Var);
            kotlin.jvm.internal.o.d(b5Var);
            tVar.e(context2, jVar, itemView, h5Var, d5Var, b5Var, j0Var.getPosition(), fVar, z16);
            j0Var.f289282o.setText(d5Var.f397101d);
            boolean zK0 = x8.K0(d5Var.A);
            TextView textView2 = j0Var.f289281n;
            if (zK0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(d5Var.A);
            }
            int i16 = d5Var.H;
            TextView textView3 = j0Var.f289287t;
            if (i16 > 0) {
                textView3.setVisibility(0);
                textView3.setText(String.valueOf(d5Var.H));
            } else {
                textView3.setVisibility(8);
                textView3.setText("");
            }
            ViewGroup.LayoutParams layoutParams = j0Var.f289283p.getLayoutParams();
            yi1.e eVar = yi1.e.f437041a;
            Context context3 = j0Var.f289276f;
            layoutParams.height = (int) (((((eVar.e(context3) - is4.a.b(context3, 16)) - is4.a.b(context3, 8)) / 3.0f) / 3.0f) * 4.0f);
            if (d5Var.K.f412244d.size() >= 3) {
                String str2 = ((i5) d5Var.K.f412244d.get(0)).f401338g;
                String str3 = ((i5) d5Var.K.f412244d.get(1)).f401338g;
                String str4 = ((i5) d5Var.K.f412244d.get(2)).f401338g;
                wu0.f fVar3 = new wu0.f();
                fVar3.f417296q = R.drawable.hk;
                fVar3.f417282c = true;
                vu0.a.b().h(str2, j0Var.f289284q, fVar3.a());
                wu0.f fVar4 = new wu0.f();
                fVar4.f417296q = R.drawable.hk;
                fVar4.f417282c = true;
                vu0.a.b().h(str3, j0Var.f289285r, fVar4.a());
                wu0.f fVar5 = new wu0.f();
                fVar5.f417296q = R.drawable.hk;
                fVar5.f417282c = true;
                vu0.a.b().h(str4, j0Var.f289286s, fVar5.a());
            } else {
                m2.e(str, "PicInfoList size less 3", null);
            }
        }
        return oh5.f0.f319900a;
    }
}

package kg3;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.chatting.viewitems.i3;
import com.tencent.mm.ui.chatting.viewitems.j3;
import java.util.ArrayList;
import wq4.d5;

/* loaded from: classes7.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageView f289172d;

    /* renamed from: e */
    public final /* synthetic */ String f289173e;

    /* renamed from: f */
    public final /* synthetic */ d5 f289174f;

    /* renamed from: g */
    public final /* synthetic */ b1 f289175g;

    public a1(ImageView imageView, String str, d5 d5Var, b1 b1Var) {
        this.f289172d = imageView;
        this.f289173e = str;
        this.f289174f = d5Var;
        this.f289175g = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/SmallVoiceViewHolder$initPlay$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageView imageView = this.f289172d;
        imageView.setImageResource(R.drawable.i4);
        Drawable drawable = imageView.getDrawable();
        kotlin.jvm.internal.o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
        ((AnimationDrawable) drawable).start();
        i3 i3Var = new i3();
        boolean z16 = true;
        i3Var.f191464l = true;
        i3Var.f191456d = this.f289173e;
        d5 d5Var = this.f289174f;
        i3Var.f191457e = d5Var.X == 1 ? 4 : 3;
        b1 b1Var = this.f289175g;
        String strH1 = b1Var.f289164d.f269966f.h1();
        if (strH1 == null) {
            strH1 = "";
        }
        i3Var.f191462j = strH1;
        String str = d5Var.U;
        if (str == null) {
            str = "";
        }
        i3Var.f191467o = str;
        i3Var.f191465m = 3;
        j3 j3Var = new j3();
        j3Var.f191548a = d5Var.f397105h;
        j3Var.f191549b = d5Var.f397101d;
        ig3.j jVar = b1Var.f289164d;
        String strK2 = jVar.f269966f.k2();
        if (strK2 == null) {
            strK2 = "";
        }
        j3Var.f191550c = strK2;
        j3Var.f191551d = d5Var.f397120v;
        String str2 = d5Var.f397108m;
        j3Var.f191552e = str2;
        j3Var.f191553f = d5Var.V;
        j3Var.f191554g = d5Var.W;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            String strH12 = jVar.f269966f.h1();
            j3Var.f191552e = x74.l.d(strH12 != null ? strH12 : "");
        }
        i3Var.f191453a = j3Var;
        view.setTag(i3Var);
        l5.u(view);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/SmallVoiceViewHolder$initPlay$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

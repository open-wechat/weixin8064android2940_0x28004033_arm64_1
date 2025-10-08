package bh3;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xg3.v0 f16057d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout f16058e;

    /* renamed from: f */
    public final /* synthetic */ s1 f16059f;

    public n1(s1 s1Var, xg3.v0 v0Var, LinearLayout linearLayout) {
        this.f16059f = s1Var;
        this.f16057d = v0Var;
        this.f16058e = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/FileUploadHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.e1.n(this.f16059f.f16105d, R.string.hjn, R.string.yv, new m1(this), null);
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

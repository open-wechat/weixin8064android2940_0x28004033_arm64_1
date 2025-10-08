package bh3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xg3.v0 f16044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f16045e;

    public l1(s1 s1Var, xg3.v0 v0Var) {
        this.f16045e = s1Var;
        this.f16044d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/FileUploadHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xg3.v0 v0Var = this.f16044d;
        v0Var.f423527h = this.f16045e.c(v0Var.f423523d);
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

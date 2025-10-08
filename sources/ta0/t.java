package ta0;

import android.graphics.Bitmap;
import android.view.View;
import wq4.th4;

/* loaded from: classes4.dex */
public final class t implements qa0.v {

    /* renamed from: a */
    public final /* synthetic */ w f362789a;

    /* renamed from: b */
    public final /* synthetic */ View f362790b;

    /* renamed from: c */
    public final /* synthetic */ th4 f362791c;

    public t(w wVar, View view, th4 th4Var) {
        this.f362789a = wVar;
        this.f362790b = view;
        this.f362791c = th4Var;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        th4 th4Var = this.f362791c;
        View view2 = this.f362790b;
        w wVar = this.f362789a;
        if (bitmap != null && !bitmap.isRecycled()) {
            wVar.da(th4Var, str, view2, bitmap);
        } else {
            wVar.getClass();
            ah0.v.V(new s(view2, th4Var, wVar));
        }
    }
}

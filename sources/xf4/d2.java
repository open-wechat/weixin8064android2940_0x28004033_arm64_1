package xf4;

import android.graphics.drawable.NinePatchDrawable;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NinePatchDrawable f423036d;

    /* renamed from: e */
    public final /* synthetic */ e2 f423037e;

    public d2(e2 e2Var, NinePatchDrawable ninePatchDrawable) {
        this.f423037e = e2Var;
        this.f423036d = ninePatchDrawable;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = this.f423037e;
        e2Var.f423047a.f170703i.setImageDrawable(this.f423036d);
        e2Var.f423047a.f170703i.setVisibility(0);
        e2Var.f423047a.f170703i.post(new c2(this));
    }
}

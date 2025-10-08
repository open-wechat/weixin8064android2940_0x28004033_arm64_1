package xj2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f424189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f424190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f424191f;

    public m0(ViewGroup viewGroup, p0 p0Var, int i16) {
        this.f424189d = viewGroup;
        this.f424190e = p0Var;
        this.f424191f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f424189d;
        int measuredHeight = viewGroup.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i16 = measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        bk2.b bVar = (bk2.b) this.f424190e.f424210a.getPlugin(bk2.b.class);
        if (bVar != null) {
            bVar.s1(this.f424191f + i16 + is4.a.b(viewGroup.getContext(), 12));
        }
    }
}

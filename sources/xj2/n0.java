package xj2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.wc;

/* loaded from: classes3.dex */
public final class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f424195d;

    /* renamed from: e */
    public final /* synthetic */ View f424196e;

    /* renamed from: f */
    public final /* synthetic */ p0 f424197f;

    public n0(ViewGroup viewGroup, View view, p0 p0Var) {
        this.f424195d = viewGroup;
        this.f424196e = view;
        this.f424197f = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.f424195d;
        int measuredHeight = viewGroup2.getMeasuredHeight() != 0 ? viewGroup2.getMeasuredHeight() : is4.a.b(viewGroup2.getContext(), 32);
        boolean z16 = false;
        View view = this.f424196e;
        int measuredHeight2 = (view != null ? view.getMeasuredHeight() : 0) + measuredHeight;
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i16 = measuredHeight2 + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        p0 p0Var = this.f424197f;
        wc wcVar = (wc) p0Var.f424210a.getPlugin(wc.class);
        if (wcVar != null && wcVar.u0() == 0) {
            z16 = true;
        }
        if (!z16) {
            bk2.b bVar = (bk2.b) p0Var.f424210a.getPlugin(bk2.b.class);
            if (bVar != null) {
                bVar.s1(i16 + is4.a.b(viewGroup2.getContext(), 12));
                return;
            }
            return;
        }
        wc wcVar2 = (wc) p0Var.f424210a.getPlugin(wc.class);
        if (wcVar2 == null || (viewGroup = wcVar2.f3734d) == null) {
            return;
        }
        viewGroup.post(new m0(viewGroup, p0Var, i16));
    }
}

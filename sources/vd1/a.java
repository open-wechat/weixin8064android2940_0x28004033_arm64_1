package vd1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;
import td1.z;

/* loaded from: classes3.dex */
public final class a extends m2 {

    /* renamed from: d */
    public final /* synthetic */ int f380957d;

    /* renamed from: e */
    public final /* synthetic */ int f380958e;

    /* renamed from: f */
    public final /* synthetic */ int f380959f;

    /* renamed from: g */
    public final /* synthetic */ float f380960g;

    /* renamed from: h */
    public final /* synthetic */ float f380961h;

    /* renamed from: i */
    public final /* synthetic */ float f380962i;

    /* renamed from: m */
    public final /* synthetic */ float f380963m;

    /* renamed from: n */
    public final /* synthetic */ float f380964n;

    /* renamed from: o */
    public final /* synthetic */ float f380965o;

    /* renamed from: p */
    public final /* synthetic */ float f380966p;

    /* renamed from: q */
    public final /* synthetic */ float f380967q;

    public a(int i16, int i17, int i18, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        this.f380957d = i16;
        this.f380958e = i17;
        this.f380959f = i18;
        this.f380960g = f16;
        this.f380961h = f17;
        this.f380962i = f18;
        this.f380963m = f19;
        this.f380964n = f26;
        this.f380965o = f27;
        this.f380966p = f28;
        this.f380967q = f29;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        h3 h3VarV0 = parent.v0(view);
        if (h3VarV0 instanceof z) {
            z zVar = (z) h3VarV0;
            if (zVar.getItemViewType() == 1 || zVar.getItemViewType() == 2) {
                if (iT0 == -1) {
                    iT0 = zVar.getOldPosition();
                }
                int i16 = iT0 - this.f380957d;
                if (i16 / 4 >= 1) {
                    outRect.top = this.f380958e;
                } else {
                    outRect.top = this.f380959f;
                }
                outRect.bottom = 0;
                int i17 = i16 % 4;
                if (i17 == 0) {
                    outRect.left = (int) this.f380960g;
                    outRect.right = (int) this.f380961h;
                    return;
                }
                if (i17 == 1) {
                    outRect.left = (int) this.f380962i;
                    outRect.right = (int) this.f380963m;
                    return;
                } else if (i17 == 2) {
                    outRect.left = (int) this.f380964n;
                    outRect.right = (int) this.f380965o;
                    return;
                } else {
                    if (i17 != 3) {
                        return;
                    }
                    outRect.left = (int) this.f380966p;
                    outRect.right = (int) this.f380967q;
                    return;
                }
            }
        }
        outRect.top = 0;
        outRect.left = 0;
        outRect.right = 0;
    }
}

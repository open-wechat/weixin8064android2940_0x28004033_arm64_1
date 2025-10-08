package ph1;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class h1 extends o9.i {

    /* renamed from: n, reason: collision with root package name */
    public final Context f327196n;

    /* renamed from: o, reason: collision with root package name */
    public final FrameLayout f327197o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f327198p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Context ctx) {
        super(ctx, 0);
        kotlin.jvm.internal.o.g(ctx, "ctx");
        this.f327196n = ctx;
        this.f327197o = new FrameLayout(ctx);
        this.f327198p = oh5.h.a(new e1(this));
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        x();
        FrameLayout frameLayout = this.f327197o;
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    public final void x() {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        FrameLayout frameLayout = this.f327197o;
        frameLayout.setBackgroundResource(R.drawable.b8p);
        super.setContentView(frameLayout, layoutParams);
        View viewFindViewById = findViewById(android.R.id.content);
        kotlin.jvm.internal.o.d(viewFindViewById);
        g1 g1Var = new g1(this);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.u(viewFindViewById, g1Var);
        Point pointB = nk.b(this.f327196n);
        ((BottomSheetBehavior) ((oh5.n) this.f327198p).getValue()).A((int) (Math.max(pointB.y, pointB.x) * 0.85d));
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        x();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f327196n);
        FrameLayout frameLayout = this.f327197o;
        View viewInflate = layoutInflaterFrom.inflate(i16, (ViewGroup) frameLayout, false);
        frameLayout.removeAllViews();
        frameLayout.addView(viewInflate);
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.o.g(view, "view");
        x();
        FrameLayout frameLayout = this.f327197o;
        frameLayout.removeAllViews();
        frameLayout.addView(view, layoutParams);
    }
}

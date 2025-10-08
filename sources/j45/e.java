package j45;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar$LayoutParams;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class e extends androidx.appcompat.app.b {

    /* renamed from: a, reason: collision with root package name */
    public final VASActivity f276808a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f276809b;

    /* renamed from: c, reason: collision with root package name */
    public View f276810c;

    public e(VASActivity vasActivity) {
        kotlin.jvm.internal.o.g(vasActivity, "vasActivity");
        this.f276808a = vasActivity;
        FrameLayout frameLayout = new FrameLayout(vasActivity.get_activity());
        this.f276809b = frameLayout;
        frameLayout.setId(R.id.hvf);
    }

    @Override // androidx.appcompat.app.b
    public void B(boolean z16) {
    }

    @Override // androidx.appcompat.app.b
    public void C(int i16) {
    }

    @Override // androidx.appcompat.app.b
    public void D(boolean z16) {
    }

    @Override // androidx.appcompat.app.b
    public void E(boolean z16) {
    }

    @Override // androidx.appcompat.app.b
    public void F(boolean z16) {
    }

    @Override // androidx.appcompat.app.b
    public void G(float f16) {
    }

    @Override // androidx.appcompat.app.b
    public void H(int i16) {
    }

    @Override // androidx.appcompat.app.b
    public void I(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.b
    public void L() {
        this.f276808a._showActionBar();
    }

    @Override // androidx.appcompat.app.b
    public View j() {
        return this.f276810c;
    }

    @Override // androidx.appcompat.app.b
    public int k() {
        return 0;
    }

    @Override // androidx.appcompat.app.b
    public int l() {
        return 0;
    }

    @Override // androidx.appcompat.app.b
    public CharSequence n() {
        return "";
    }

    @Override // androidx.appcompat.app.b
    public void o() {
        this.f276808a._hideActionBar();
    }

    @Override // androidx.appcompat.app.b
    public boolean q() {
        return this.f276809b.getVisibility() == 0;
    }

    @Override // androidx.appcompat.app.b
    public void w(Drawable drawable) {
        this.f276809b.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.app.b
    public void x(int i16) {
    }

    @Override // androidx.appcompat.app.b
    public void y(View view) {
        View view2 = this.f276810c;
        ViewGroup viewGroup = this.f276809b;
        if (view2 != null) {
            viewGroup.removeView(view2);
        }
        if (view != null) {
            viewGroup.addView(view);
        }
        this.f276810c = view;
    }

    @Override // androidx.appcompat.app.b
    public void z(View view, ActionBar$LayoutParams actionBar$LayoutParams) {
    }
}

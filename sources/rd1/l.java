package rd1;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class l extends s35.h implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: w, reason: collision with root package name */
    public int f344418w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f344419x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f344420y;

    /* renamed from: z, reason: collision with root package name */
    public Integer f344421z;

    public l(Context context) {
        super(context);
        this.f344418w = 0;
        this.f344419x = false;
        this.f344420y = true;
        this.f344421z = null;
    }

    private k0 getActionBar() {
        if (getChildCount() <= 0) {
            return null;
        }
        return (k0) getChildAt(0);
    }

    @Override // s35.h
    public void E(int i16, boolean z16) {
        this.f344418w = i16;
        this.f344419x = z16;
        if (this.f344420y) {
            F(i16, z16, true);
        } else {
            F(i16, z16, false);
        }
    }

    public void G(Context context) {
        if (getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
        if (this.f344421z != null) {
            h6(0);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        setActuallyVisible(false);
    }

    @Override // android.view.ViewGroup
    public boolean canAnimate() {
        return false;
    }

    @Override // s35.h, android.view.ViewGroup, android.view.View
    public void dispatchSystemUiVisibilityChanged(int i16) {
        super.dispatchSystemUiVisibilityChanged(i16);
        if (this.f344420y) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(this) && s35.h.f351698v && (getWindowSystemUiVisibility() & 4) == 0) {
                hashCode();
                hashCode();
                this.f351713u = null;
                E(this.f344418w, this.f344419x);
            }
        }
    }

    @Override // s35.h, s35.k
    public void h6(int i16) {
        m2.j("Luggage.WXA.AppBrandActionBarContainer", "onStatusBarHeightChange: newHeight = " + i16, null);
        Integer num = this.f344421z;
        if (num != null) {
            B(num.intValue());
        } else {
            if (this.f351707o) {
                return;
            }
            B(i16);
        }
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (!(view instanceof k0)) {
            throw new IllegalAccessError("Cant add non ActionBar instance here");
        }
        if (!(view.getBackground() instanceof ColorDrawable)) {
            view.setBackground(new k(this, 0));
            return;
        }
        k kVar = new k(this, ((ColorDrawable) view.getBackground()).getColor());
        view.setBackground(kVar);
        setStatusBarColor(kVar.getColor());
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((view instanceof k0) && (view.getBackground() instanceof k)) {
            view.setBackground(new ColorDrawable(((k) view.getBackground()).getColor()));
        }
    }

    public void setActuallyVisible(boolean z16) {
        boolean z17 = z16 != this.f344420y;
        this.f344420y = z16;
        if (z17 && z16) {
            setDeferStatusBarHeightChange(false);
            hashCode();
            this.f351713u = null;
            E(this.f344418w, this.f344419x);
            setWillNotDraw(false);
        }
        if (!z17 || z16) {
            return;
        }
        setDeferStatusBarHeightChange(true);
    }

    public void setDeferStatusBarHeightChange(boolean z16) {
        super.setLayoutFrozen(z16);
    }

    public void setForceTopInsetsHeight(int i16) {
        this.f344421z = Integer.valueOf(i16);
    }

    @Override // s35.h
    public void setStatusBarColor(int i16) {
        E(i16, this.f344419x);
    }

    public void setStatusBarForegroundStyle(boolean z16) {
        if (getActionBar() == null) {
            return;
        }
        E(getActionBar().getBackgroundColor(), z16);
    }
}

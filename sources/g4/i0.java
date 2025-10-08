package g4;

import android.view.View;
import android.view.ViewParent;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f235891a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f235892b;

    /* renamed from: c, reason: collision with root package name */
    public final View f235893c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f235894d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f235895e;

    public i0(View view) {
        this.f235893c = view;
    }

    public boolean a(float f16, float f17, boolean z16) {
        ViewParent viewParentG;
        if (!this.f235894d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return a2.a(viewParentG, this.f235893c, f16, f17, z16);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParentG);
            return false;
        }
    }

    public boolean b(float f16, float f17) {
        ViewParent viewParentG;
        if (!this.f235894d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return a2.b(viewParentG, this.f235893c, f16, f17);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParentG);
            return false;
        }
    }

    public boolean c(int i16, int i17, int[] iArr, int[] iArr2) {
        return d(i16, i17, iArr, iArr2, 0);
    }

    public boolean d(int i16, int i17, int[] iArr, int[] iArr2, int i18) {
        ViewParent viewParentG;
        int i19;
        int i26;
        int[] iArr3;
        if (!this.f235894d || (viewParentG = g(i18)) == null) {
            return false;
        }
        if (i16 == 0 && i17 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f235893c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i19 = iArr2[0];
            i26 = iArr2[1];
        } else {
            i19 = 0;
            i26 = 0;
        }
        if (iArr == null) {
            if (this.f235895e == null) {
                this.f235895e = new int[2];
            }
            iArr3 = this.f235895e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view2 = this.f235893c;
        if (viewParentG instanceof j0) {
            ((j0) viewParentG).s(view2, i16, i17, iArr3, i18);
        } else if (i18 == 0) {
            try {
                a2.c(viewParentG, view2, i16, i17, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentG);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i19;
            iArr2[1] = iArr2[1] - i26;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public boolean e(int i16, int i17, int i18, int i19, int[] iArr) {
        return f(i16, i17, i18, i19, iArr, 0, null);
    }

    public final boolean f(int i16, int i17, int i18, int i19, int[] iArr, int i26, int[] iArr2) {
        ViewParent viewParentG;
        int i27;
        int i28;
        int[] iArr3;
        if (!this.f235894d || (viewParentG = g(i26)) == null) {
            return false;
        }
        if (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f235893c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i27 = iArr[0];
            i28 = iArr[1];
        } else {
            i27 = 0;
            i28 = 0;
        }
        if (iArr2 == null) {
            if (this.f235895e == null) {
                this.f235895e = new int[2];
            }
            int[] iArr4 = this.f235895e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view2 = this.f235893c;
        if (viewParentG instanceof k0) {
            ((k0) viewParentG).A(view2, i16, i17, i18, i19, i26, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i18;
            iArr3[1] = iArr3[1] + i19;
            if (viewParentG instanceof j0) {
                ((j0) viewParentG).j(view2, i16, i17, i18, i19, i26);
            } else if (i26 == 0) {
                try {
                    a2.d(viewParentG, view2, i16, i17, i18, i19);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentG);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i27;
            iArr[1] = iArr[1] - i28;
        }
        return true;
    }

    public final ViewParent g(int i16) {
        if (i16 == 0) {
            return this.f235891a;
        }
        if (i16 != 1) {
            return null;
        }
        return this.f235892b;
    }

    public boolean h(int i16) {
        return g(i16) != null;
    }

    public void i(boolean z16) {
        if (this.f235894d) {
            WeakHashMap weakHashMap = o1.f235921a;
            d1.z(this.f235893c);
        }
        this.f235894d = z16;
    }

    public boolean j(int i16, int i17) {
        boolean zF;
        if (h(i17)) {
            return true;
        }
        if (this.f235894d) {
            View view = this.f235893c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z16 = parent instanceof j0;
                if (z16) {
                    zF = ((j0) parent).C(view2, view, i16, i17);
                } else if (i17 == 0) {
                    try {
                        zF = a2.f(parent, view2, view, i16);
                    } catch (AbstractMethodError unused) {
                        Objects.toString(parent);
                    }
                } else {
                    zF = false;
                }
                if (zF) {
                    if (i17 == 0) {
                        this.f235891a = parent;
                    } else if (i17 == 1) {
                        this.f235892b = parent;
                    }
                    if (z16) {
                        ((j0) parent).e(view2, view, i16, i17);
                    } else if (i17 == 0) {
                        try {
                            a2.e(parent, view2, view, i16);
                        } catch (AbstractMethodError unused2) {
                            Objects.toString(parent);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
        }
        return false;
    }

    public void k(int i16) {
        ViewParent viewParentG = g(i16);
        if (viewParentG != null) {
            boolean z16 = viewParentG instanceof j0;
            View view = this.f235893c;
            if (z16) {
                ((j0) viewParentG).g(view, i16);
            } else if (i16 == 0) {
                try {
                    a2.g(viewParentG, view);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentG);
                }
            }
            if (i16 == 0) {
                this.f235891a = null;
            } else {
                if (i16 != 1) {
                    return;
                }
                this.f235892b = null;
            }
        }
    }
}

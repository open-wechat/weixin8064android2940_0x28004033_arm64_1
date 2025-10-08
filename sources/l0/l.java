package l0;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.m1;
import com.tencent.mm.R;
import g4.o1;
import g4.y0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class l extends c0 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int A;
    public boolean C;
    public f0 D;
    public ViewTreeObserver E;
    public PopupWindow.OnDismissListener F;
    public boolean G;

    /* renamed from: e */
    public final Context f294891e;

    /* renamed from: f */
    public final int f294892f;

    /* renamed from: g */
    public final int f294893g;

    /* renamed from: h */
    public final int f294894h;

    /* renamed from: i */
    public final boolean f294895i;

    /* renamed from: m */
    public final Handler f294896m;

    /* renamed from: u */
    public View f294904u;

    /* renamed from: v */
    public View f294905v;

    /* renamed from: w */
    public int f294906w;

    /* renamed from: x */
    public boolean f294907x;

    /* renamed from: y */
    public boolean f294908y;

    /* renamed from: z */
    public int f294909z;

    /* renamed from: n */
    public final List f294897n = new ArrayList();

    /* renamed from: o */
    public final List f294898o = new ArrayList();

    /* renamed from: p */
    public final ViewTreeObserver.OnGlobalLayoutListener f294899p = new g(this);

    /* renamed from: q */
    public final View.OnAttachStateChangeListener f294900q = new h(this);

    /* renamed from: r */
    public final m1 f294901r = new j(this);

    /* renamed from: s */
    public int f294902s = 0;

    /* renamed from: t */
    public int f294903t = 0;
    public boolean B = false;

    public l(Context context, View view, int i16, int i17, boolean z16) {
        this.f294891e = context;
        this.f294904u = view;
        this.f294893g = i16;
        this.f294894h = i17;
        this.f294895i = z16;
        WeakHashMap weakHashMap = o1.f235921a;
        this.f294906w = y0.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f294892f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.kl));
        this.f294896m = new Handler();
    }

    @Override // l0.g0
    public void a(r rVar, boolean z16) {
        ArrayList arrayList = (ArrayList) this.f294898o;
        int size = arrayList.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                i16 = -1;
                break;
            } else if (rVar == ((k) arrayList.get(i16)).f294889b) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 < 0) {
            return;
        }
        int i17 = i16 + 1;
        if (i17 < arrayList.size()) {
            ((k) arrayList.get(i17)).f294889b.c(false);
        }
        k kVar = (k) arrayList.remove(i16);
        kVar.f294889b.r(this);
        boolean z17 = this.G;
        androidx.appcompat.widget.o1 o1Var = kVar.f294888a;
        if (z17) {
            o1Var.E.setExitTransition(null);
            o1Var.E.setAnimationStyle(0);
        }
        o1Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f294906w = ((k) arrayList.get(size2 - 1)).f294890c;
        } else {
            View view = this.f294904u;
            WeakHashMap weakHashMap = o1.f235921a;
            this.f294906w = y0.d(view) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z16) {
                ((k) arrayList.get(0)).f294889b.c(false);
                return;
            }
            return;
        }
        dismiss();
        f0 f0Var = this.D;
        if (f0Var != null) {
            f0Var.a(rVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.E;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.E.removeGlobalOnLayoutListener(this.f294899p);
            }
            this.E = null;
        }
        this.f294905v.removeOnAttachStateChangeListener(this.f294900q);
        this.F.onDismiss();
    }

    @Override // l0.g0
    public boolean c(o0 o0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator it = ((ArrayList) this.f294898o).iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (o0Var == kVar.f294889b) {
                kVar.f294888a.f5272f.requestFocus();
                return true;
            }
        }
        if (!o0Var.hasVisibleItems()) {
            return false;
        }
        k(o0Var);
        f0 f0Var = this.D;
        if (f0Var != null) {
            f0Var.d(o0Var);
        }
        return true;
    }

    @Override // l0.g0
    public Parcelable d() {
        return null;
    }

    @Override // l0.k0
    public void dismiss() {
        List list = this.f294898o;
        int size = ((ArrayList) list).size();
        if (size > 0) {
            k[] kVarArr = (k[]) ((ArrayList) list).toArray(new k[size]);
            for (int i16 = size - 1; i16 >= 0; i16--) {
                k kVar = kVarArr[i16];
                if (kVar.f294888a.isShowing()) {
                    kVar.f294888a.dismiss();
                }
            }
        }
    }

    @Override // l0.g0
    public void e(boolean z16) {
        Iterator it = ((ArrayList) this.f294898o).iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((k) it.next()).f294888a.f5272f.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((o) adapter).notifyDataSetChanged();
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public void g(f0 f0Var) {
        this.D = f0Var;
    }

    @Override // l0.k0
    public ListView getListView() {
        List list = this.f294898o;
        if (((ArrayList) list).isEmpty()) {
            return null;
        }
        return ((k) ((ArrayList) list).get(((ArrayList) list).size() - 1)).f294888a.f5272f;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
    }

    @Override // l0.k0
    public boolean isShowing() {
        List list = this.f294898o;
        return ((ArrayList) list).size() > 0 && ((k) ((ArrayList) list).get(0)).f294888a.isShowing();
    }

    @Override // l0.c0
    public void k(r rVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        rVar.b(this, this.f294891e);
        if (isShowing()) {
            u(rVar);
        } else {
            ((ArrayList) this.f294897n).add(rVar);
        }
    }

    @Override // l0.c0
    public void m(View view) {
        if (this.f294904u != view) {
            this.f294904u = view;
            int i16 = this.f294902s;
            WeakHashMap weakHashMap = o1.f235921a;
            this.f294903t = Gravity.getAbsoluteGravity(i16, y0.d(view));
        }
    }

    @Override // l0.c0
    public void n(boolean z16) {
        this.B = z16;
    }

    @Override // l0.c0
    public void o(int i16) {
        if (this.f294902s != i16) {
            this.f294902s = i16;
            View view = this.f294904u;
            WeakHashMap weakHashMap = o1.f235921a;
            this.f294903t = Gravity.getAbsoluteGravity(i16, y0.d(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        k kVar;
        List list = this.f294898o;
        int size = ((ArrayList) list).size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                kVar = null;
                break;
            }
            kVar = (k) ((ArrayList) list).get(i16);
            if (!kVar.f294888a.isShowing()) {
                break;
            } else {
                i16++;
            }
        }
        if (kVar != null) {
            kVar.f294889b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i16 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // l0.c0
    public void p(int i16) {
        this.f294907x = true;
        this.f294909z = i16;
    }

    @Override // l0.c0
    public void q(PopupWindow.OnDismissListener onDismissListener) {
        this.F = onDismissListener;
    }

    @Override // l0.c0
    public void r(boolean z16) {
        this.C = z16;
    }

    @Override // l0.c0
    public void s(int i16) {
        this.f294908y = true;
        this.A = i16;
    }

    @Override // l0.k0
    public void show() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (isShowing()) {
            return;
        }
        List list = this.f294897n;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            u((r) it.next());
        }
        ((ArrayList) list).clear();
        View view = this.f294904u;
        this.f294905v = view;
        if (view != null) {
            boolean z16 = this.E == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.E = viewTreeObserver;
            if (z16) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f294899p);
            }
            this.f294905v.addOnAttachStateChangeListener(this.f294900q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(l0.r r19) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.l.u(l0.r):void");
    }
}

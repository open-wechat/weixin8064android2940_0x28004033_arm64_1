package o55;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMListPopupWindow;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.d5;
import tw4.g4;
import tw4.h4;
import tw4.n4;
import tw4.q4;
import tw4.r4;
import tw4.t4;

/* loaded from: classes6.dex */
public class r implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener {

    /* renamed from: p0 */
    public static int f316729p0;

    /* renamed from: x0 */
    public static int f316730x0;

    /* renamed from: y0 */
    public static boolean f316731y0;
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public String f316732J;
    public boolean K;
    public PopupWindow.OnDismissListener L;
    public o M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public long W;
    public n X;
    public boolean Y;
    public boolean Z;

    /* renamed from: d */
    public final Context f316733d;

    /* renamed from: e */
    public final LayoutInflater f316734e;

    /* renamed from: f */
    public View f316735f;

    /* renamed from: g */
    public q f316736g;

    /* renamed from: h */
    public MMListPopupWindow f316737h;

    /* renamed from: i */
    public d5 f316738i;

    /* renamed from: m */
    public d5 f316739m;

    /* renamed from: n */
    public d5 f316740n;

    /* renamed from: o */
    public d5 f316741o;

    /* renamed from: p */
    public int f316742p;

    /* renamed from: q */
    public int f316743q;

    /* renamed from: r */
    public DisplayMetrics f316744r;

    /* renamed from: s */
    public boolean f316745s;

    /* renamed from: t */
    public View f316746t;

    /* renamed from: u */
    public View.OnCreateContextMenuListener f316747u;

    /* renamed from: v */
    public r4 f316748v;

    /* renamed from: w */
    public q4 f316749w;

    /* renamed from: x */
    public t4 f316750x;

    /* renamed from: y */
    public n4 f316751y;

    /* renamed from: z */
    public g4 f316752z;

    public r(Context context, View view) {
        this.f316733d = null;
        this.f316736g = null;
        this.f316745s = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = false;
        this.K = false;
        this.N = false;
        this.P = false;
        this.Q = true;
        this.R = true;
        this.S = 0;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 0L;
        this.Y = true;
        this.Z = false;
        this.f316733d = context;
        this.f316735f = view;
        this.f316734e = (LayoutInflater) context.getSystemService("layout_inflater");
        c();
        l();
    }

    public boolean a() {
        if (e()) {
            MMListPopupWindow mMListPopupWindow = this.f316737h;
            if (mMListPopupWindow != null) {
                mMListPopupWindow.a();
            }
            return true;
        }
        d5 d5Var = this.f316738i;
        if (d5Var != null && d5Var.isShowing()) {
            d5 d5Var2 = this.f316738i;
            if (d5Var2 != null) {
                d5Var2.dismiss();
            }
            return true;
        }
        if (d()) {
            d5 d5Var3 = this.f316739m;
            if (d5Var3 != null) {
                d5Var3.dismiss();
            }
            return true;
        }
        d5 d5Var4 = this.f316741o;
        if (!(d5Var4 != null && d5Var4.isShowing())) {
            return false;
        }
        d5 d5Var5 = this.f316741o;
        if (d5Var5 != null) {
            d5Var5.dismiss();
        }
        return true;
    }

    public int b() {
        d5 d5Var = this.f316739m;
        if (d5Var == null || d5Var.getContentView() == null) {
            return 0;
        }
        View contentView = this.f316739m.getContentView();
        contentView.measure(0, 0);
        return contentView.getMeasuredHeight();
    }

    public final void c() {
        a();
        Context context = this.f316733d;
        this.f316752z = new g4(context);
        this.f316736g = new q(this, null);
        this.f316744r = context.getResources().getDisplayMetrics();
    }

    public boolean d() {
        d5 d5Var = this.f316739m;
        return d5Var != null && d5Var.isShowing();
    }

    public boolean e() {
        MMListPopupWindow mMListPopupWindow = this.f316737h;
        return mMListPopupWindow != null && mMListPopupWindow.f185879g.isShowing();
    }

    public void f(View view, n4 n4Var, t4 t4Var, int i16, int i17) throws Resources.NotFoundException {
        this.f316750x = t4Var;
        this.f316735f = view;
        if (!(view instanceof TextView) && (i16 == 0 || i17 == 0)) {
            l();
        }
        this.f316752z.clear();
        n4Var.a(this.f316752z, view, null);
        if (i16 == 0 && i17 == 0) {
            m();
        } else {
            n(i16, i17);
        }
    }

    public void g(View view, int i16, long j16, View.OnCreateContextMenuListener onCreateContextMenuListener, t4 t4Var, int i17, int i18) throws Resources.NotFoundException {
        this.f316750x = t4Var;
        this.f316735f = view;
        l();
        this.f316752z.clear();
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = new AdapterView.AdapterContextMenuInfo(view, i16, j16);
        onCreateContextMenuListener.onCreateContextMenu(this.f316752z, view, adapterContextMenuInfo);
        Iterator it = ((ArrayList) this.f316752z.f367632d).iterator();
        while (it.hasNext()) {
            ((h4) ((MenuItem) it.next())).f367668x = adapterContextMenuInfo;
        }
        if (i17 == 0 && i18 == 0) {
            m();
        } else {
            n(i17, i18);
        }
    }

    public void h(View view, View.OnCreateContextMenuListener onCreateContextMenuListener, t4 t4Var, int i16, int i17) throws Resources.NotFoundException {
        this.f316750x = t4Var;
        this.f316735f = view;
        if (!(view instanceof TextView) && (i16 == 0 || i17 == 0)) {
            l();
        }
        this.f316752z.clear();
        onCreateContextMenuListener.onCreateContextMenu(this.f316752z, view, null);
        if (i16 == 0 && i17 == 0) {
            m();
        } else {
            n(i16, i17);
        }
    }

    public void i(View view, n4 n4Var, t4 t4Var) {
        this.f316735f = view;
        l();
        this.f316750x = t4Var;
        if (view instanceof AbsListView) {
            kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu AbsListView", new Object[0]);
            ((AbsListView) view).setOnItemLongClickListener(new g(this, n4Var));
        } else {
            kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view", new Object[0]);
            view.setOnLongClickListener(new h(this, n4Var, view));
        }
    }

    public void j(View view, View.OnCreateContextMenuListener onCreateContextMenuListener, t4 t4Var) {
        this.f316735f = view;
        l();
        this.f316750x = t4Var;
        if (view instanceof AbsListView) {
            kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu AbsListView", new Object[0]);
            ((AbsListView) view).setOnItemLongClickListener(new e(this, onCreateContextMenuListener));
        } else {
            kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view", new Object[0]);
            view.setOnLongClickListener(new f(this, onCreateContextMenuListener));
        }
    }

    public void k(int i16) {
        d5 d5Var;
        boolean z16 = this.V;
        Context context = this.f316733d;
        if (z16 && (d5Var = this.f316741o) != null) {
            d5Var.setBackgroundDrawable(context.getResources().getDrawable(i16));
            return;
        }
        MMListPopupWindow mMListPopupWindow = this.f316737h;
        if (mMListPopupWindow != null) {
            mMListPopupWindow.f185879g.setBackgroundDrawable(context.getResources().getDrawable(i16));
        }
    }

    public final void l() {
        this.f316735f.setOnTouchListener(new d(this));
    }

    public boolean m() {
        return n(0, 0);
    }

    public boolean n(int i16, int i17) throws Resources.NotFoundException {
        int width;
        int height;
        int width2;
        int dimensionPixelSize;
        View view = this.f316735f;
        if (((view != null && !view.equals(this.A)) || !f316731y0) && (i16 != 0 || i17 != 0)) {
            f316729p0 = i16;
            f316730x0 = i17;
        }
        this.A = null;
        boolean z16 = false;
        if (this.R) {
            width = f316729p0;
            height = f316730x0;
        } else {
            width = 0;
            height = 0;
        }
        f316731y0 = false;
        DisplayMetrics displayMetrics = this.f316744r;
        Context context = this.f316733d;
        if (displayMetrics == null) {
            this.f316744r = context.getResources().getDisplayMetrics();
        }
        View view2 = this.f316735f;
        if (view2 != null) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            if (width == 0 || width > this.f316744r.widthPixels || this.F) {
                width = iArr[0] + (this.f316735f.getWidth() / 2);
            }
            if (this.F && !this.V) {
                if (this.G) {
                    width2 = iArr[0];
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dv);
                } else {
                    width2 = iArr[0] + this.f316735f.getWidth();
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dv);
                }
                width = width2 - dimensionPixelSize;
            }
            int i18 = iArr[1];
            int height2 = this.f316735f.getHeight() + i18;
            if (i18 < 0) {
                i18 = 0;
            }
            int i19 = this.f316744r.heightPixels;
            if (height2 > i19) {
                height2 = i19;
            }
            if (height == 0 || this.F) {
                height = ((i18 + height2) / 2) - (this.V ? this.f316735f.getHeight() / 2 : 0);
            }
        }
        kk.c("MicroMsg.MMPopupMenu", "show popMenu , xDown:%s, yDown:%s, showPointX:%s, showPointY:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(width), Integer.valueOf(height));
        if (e()) {
            d5 d5Var = this.f316738i;
            if (d5Var != null && d5Var.isShowing()) {
                z16 = true;
            }
            if (z16 && d()) {
                return a() & o(width, height);
            }
        }
        return o(width, height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:388:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0a94  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0b05  */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v67 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(int r28, int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o55.r.o(int, int):boolean");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        if (!this.f316745s) {
            View view = this.f316746t;
            if (view != null) {
                view.setSelected(false);
            } else {
                this.f316735f.setSelected(false);
            }
        }
        PopupWindow.OnDismissListener onDismissListener = this.L;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/widget/menu/MMPopupMenu", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/menu/MMPopupMenu", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }

    public r(Context context) {
        this.f316733d = null;
        this.f316735f = null;
        this.f316736g = null;
        this.f316745s = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = false;
        this.K = false;
        this.N = false;
        this.P = false;
        this.Q = true;
        this.R = true;
        this.S = 0;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 0L;
        this.Y = true;
        this.Z = false;
        this.f316733d = context;
        this.f316734e = (LayoutInflater) context.getSystemService("layout_inflater");
        c();
    }
}

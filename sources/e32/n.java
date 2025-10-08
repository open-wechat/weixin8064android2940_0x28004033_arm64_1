package e32;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import org.json.JSONException;
import pp2.f5;
import sf2.r1;
import tw4.t4;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class n implements t4 {

    /* renamed from: d */
    public final /* synthetic */ View f218220d;

    /* renamed from: e */
    public final /* synthetic */ r1 f218221e;

    /* renamed from: f */
    public final /* synthetic */ sm f218222f;

    /* renamed from: g */
    public final /* synthetic */ PopupWindow.OnDismissListener f218223g;

    /* renamed from: h */
    public final /* synthetic */ MMFragmentActivity f218224h;

    /* renamed from: i */
    public final /* synthetic */ c75.s0 f218225i;

    /* renamed from: m */
    public final /* synthetic */ al2 f218226m;

    /* renamed from: n */
    public final /* synthetic */ l0 f218227n;

    /* renamed from: o */
    public final /* synthetic */ boolean f218228o;

    /* renamed from: p */
    public final /* synthetic */ boolean f218229p;

    /* renamed from: q */
    public final /* synthetic */ di5.a f218230q;

    /* renamed from: r */
    public final /* synthetic */ int f218231r;

    public n(View view, r1 r1Var, sm smVar, PopupWindow.OnDismissListener onDismissListener, MMFragmentActivity mMFragmentActivity, c75.s0 s0Var, al2 al2Var, l0 l0Var, boolean z16, boolean z17, di5.a aVar, int i16) {
        this.f218220d = view;
        this.f218221e = r1Var;
        this.f218222f = smVar;
        this.f218223g = onDismissListener;
        this.f218224h = mMFragmentActivity;
        this.f218225i = s0Var;
        this.f218226m = al2Var;
        this.f218227n = l0Var;
        this.f218228o = z16;
        this.f218229p = z17;
        this.f218230q = aVar;
        this.f218231r = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        View view = this.f218220d;
        int i17 = 0;
        if (itemId != 1) {
            sm smVar = this.f218222f;
            r1 r1Var = this.f218221e;
            PopupWindow.OnDismissListener onDismissListener = this.f218223g;
            if (itemId == 2) {
                x.f218291c = false;
                c52.b bVar = c52.b.f19625a;
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                bVar.e(context, r1Var.getItemId(), smVar.getLong(0));
                onDismissListener.onDismiss();
                i17 = 6;
            } else if (itemId == 3) {
                x.f218291c = true;
                i1 i1Var = new i1(view.getContext(), 1, true);
                View viewInflate = ad.b(view.getContext()).inflate(R.layout.ag3, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.ob5)).setText(view.getContext().getResources().getString(R.string.cmh));
                i1Var.r(viewInflate, false);
                i1Var.f198461i = new j(view);
                sm smVar2 = this.f218222f;
                r1 r1Var2 = this.f218221e;
                PopupWindow.OnDismissListener onDismissListener2 = this.f218223g;
                i1Var.f198469q = new l(smVar2, r1Var2, onDismissListener2, this.f218224h, this.f218226m, this.f218228o);
                i1Var.f198453d = new m(onDismissListener2);
                i1Var.u();
                i17 = 7;
            } else if (itemId != 4) {
                MMFragmentActivity activity = this.f218224h;
                if (itemId == 12) {
                    kotlin.jvm.internal.o.g(activity, "activity");
                    androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderBulletUIC.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    FinderBulletUIC.D3((FinderBulletUIC) c1VarA, this.f218225i, false, false, false, 8, null);
                    onDismissListener.onDismiss();
                    i17 = 8;
                } else if (itemId == 13) {
                    String string = smVar.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    if (!x8.K0(string)) {
                        com.tencent.mm.sdk.platformtools.b0.e(string);
                        tw4.e1.S(activity, activity.getString(R.string.st));
                    }
                    onDismissListener.onDismiss();
                    i17 = 5;
                }
            } else {
                x.f218291c = false;
                ((f5) bv4.n0.c(f5.class)).getClass();
                k32.w.f286066e.s(smVar.getLong(0), r1Var.getFeedObject().getId(), r1Var.getFeedObject().getObjectNonceId(), false, new i(this.f218224h, this.f218226m, this.f218228o, this.f218222f, this.f218221e));
                onDismissListener.onDismiss();
            }
        } else {
            x.f218291c = true;
            i1 i1Var2 = new i1(view.getContext(), 1, true);
            i1Var2.r(ad.b(view.getContext()).inflate(R.layout.ag3, (ViewGroup) null), false);
            View view2 = this.f218220d;
            i1Var2.f198461i = new e(view2);
            al2 al2Var = this.f218226m;
            r1 r1Var3 = this.f218221e;
            sm smVar3 = this.f218222f;
            MMFragmentActivity mMFragmentActivity = this.f218224h;
            PopupWindow.OnDismissListener onDismissListener3 = this.f218223g;
            i1Var2.f198469q = new g(al2Var, r1Var3, smVar3, mMFragmentActivity, onDismissListener3, view2, this.f218230q, this.f218228o, this.f218231r);
            i1Var2.f198453d = new h(onDismissListener3);
            i1Var2.u();
        }
        x.a(x.f218289a, "finder_barrage_comments_options_menu", this.f218226m, this.f218222f, this.f218221e, "view_clk", i17 != 0 ? String.valueOf(i17) : "", this.f218227n, this.f218228o, this.f218229p);
    }
}

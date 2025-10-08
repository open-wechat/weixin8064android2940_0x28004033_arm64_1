package b93;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.animation.swipeahead.FloatMultiTaskIndicatorView;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.m0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.Iterator;
import java.util.regex.Pattern;
import nt0.kc;
import rd5.t0;
import wq4.cg4;
import wq4.dg4;
import wq4.eg4;
import wq4.r30;
import wq4.xf4;
import wq4.yf4;
import wq4.zf4;

/* loaded from: classes9.dex */
public abstract class v extends b implements c93.e {

    /* renamed from: d */
    public final s83.c f13431d;

    /* renamed from: e */
    public c93.d f13432e;

    /* renamed from: f */
    public c93.d f13433f;

    /* renamed from: g */
    public c93.g f13434g;

    /* renamed from: h */
    public v83.f f13435h;

    /* renamed from: i */
    public w83.a f13436i;

    /* renamed from: j */
    public c93.d f13437j;

    /* renamed from: k */
    public d f13438k;

    /* renamed from: l */
    public String f13439l;

    /* renamed from: m */
    public String f13440m;

    /* renamed from: n */
    public boolean f13441n;

    /* renamed from: p */
    public Bitmap f13443p;

    /* renamed from: q */
    public boolean f13444q;

    /* renamed from: r */
    public f f13445r;

    /* renamed from: s */
    public boolean f13446s;

    /* renamed from: t */
    public boolean f13447t;

    /* renamed from: v */
    public m0 f13449v;

    /* renamed from: w */
    public int f13450w;

    /* renamed from: o */
    public int f13442o = -1;

    /* renamed from: u */
    public boolean f13448u = true;

    public v(s83.c cVar) {
        this.f13431d = cVar;
    }

    public static final void M(v vVar) {
        Bitmap bitmap;
        s83.c cVar = vVar.f13431d;
        if ((cVar != null ? ((s83.i) cVar).f353841m : null) != null) {
            if (cVar != null && (bitmap = ((s83.i) cVar).f353841m) != null) {
                bitmap.recycle();
            }
            if (cVar == null) {
                return;
            }
            ((s83.i) cVar).f353841m = null;
        }
    }

    public static final void N(v vVar, int i16) {
        if (vVar.T()) {
            switch (i16) {
                case 7:
                    vVar.f13450w = 1;
                    break;
                case 8:
                    vVar.f13450w = 2;
                    break;
                case 9:
                    vVar.f13450w = 3;
                    break;
                case 10:
                    vVar.f13450w = 4;
                    break;
                default:
                    vVar.f13450w = 0;
                    break;
            }
            m0 m0Var = vVar.f13449v;
            if (m0Var != null) {
                m0Var.e(vVar.f13450w);
            }
        }
    }

    @Override // b93.b
    public void C(boolean z16, int i16) {
        W(z16, i16, c.f13400d);
    }

    public void O(g gVar) {
        if (gVar != null) {
            gVar.a();
        }
    }

    public final Bitmap P(Bitmap bitmap, boolean z16) {
        eg4 eg4VarE0;
        l0 l0Var = (l0) n0.c(l0.class);
        s83.c cVar = this.f13431d;
        Activity activity = cVar != null ? cVar.getActivity() : null;
        ((p1) l0Var).getClass();
        if (activity == null ? false : ((w50.j) ((w50.i) n0.c(w50.i.class))).ga(activity)) {
            return null;
        }
        if (!v()) {
            MultiTaskInfo multiTaskInfo = this.f13397a;
            eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
            if (eg4VarE0 != null) {
                eg4VarE0.set(9, 0);
            }
            return bitmap;
        }
        if (bitmap != null) {
            if (z16) {
                MultiTaskInfo multiTaskInfo2 = this.f13397a;
                eg4 eg4VarE02 = multiTaskInfo2 != null ? multiTaskInfo2.E0() : null;
                if (eg4VarE02 != null) {
                    eg4VarE02.set(9, 90);
                }
                if (cVar == null || s93.a.f354095a.a(((s83.i) cVar).f353842n)) {
                    return null;
                }
                try {
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    float f16 = 2;
                    matrix.setRotate(90, width / f16, height / f16);
                    je0.a aVar = new je0.a();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    aVar.c(Boolean.TRUE);
                    aVar.c(matrix);
                    aVar.c(Integer.valueOf((int) height));
                    aVar.c(Integer.valueOf((int) width));
                    aVar.c(0);
                    aVar.c(0);
                    aVar.c(bitmap);
                    Object obj = new Object();
                    ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/multitask/adapter/MultiTaskPageAdapter", "getBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitask/adapter/MultiTaskPageAdapter", "getBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                    return bitmapCreateBitmap;
                } catch (Throwable th6) {
                    m2.e("MicroMsg.MultiTaskPageAdapter", "get rotate bitmap failed", th6);
                    return null;
                }
            }
            MultiTaskInfo multiTaskInfo3 = this.f13397a;
            eg4VarE0 = multiTaskInfo3 != null ? multiTaskInfo3.E0() : null;
            if (eg4VarE0 != null) {
                eg4VarE0.set(9, 0);
            }
        }
        return bitmap;
    }

    public void Q(boolean z16) {
        this.f13432e = new j(this, z16);
    }

    public final void R() throws Resources.NotFoundException {
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView;
        ImageView imageView;
        String strC;
        boolean zA = a();
        s83.c cVar = this.f13431d;
        if (zA && s()) {
            if (x() || c(0)) {
                if ((cVar != null ? cVar.getActivity() : null) instanceof MMActivity) {
                    if (this.f13436i == null) {
                        ((p1) ((l0) n0.c(l0.class))).getClass();
                        x83.o oVar = new x83.o();
                        this.f13436i = oVar;
                        if (cVar != null) {
                            oVar.e(cVar, this, this.f13433f);
                        }
                    }
                    this.f13446s = x();
                    return;
                }
                if ((cVar != null ? cVar.getActivity() : null) instanceof MMFragmentActivity) {
                    if (this.f13436i == null) {
                        ((p1) ((l0) n0.c(l0.class))).getClass();
                        y83.m mVar = new y83.m();
                        this.f13436i = mVar;
                        if (cVar != null) {
                            mVar.d(cVar, this, this.f13433f);
                        }
                    }
                    this.f13446s = x();
                    return;
                }
                return;
            }
            return;
        }
        if (x() && this.f13435h == null) {
            if (cVar != null) {
                l0 l0Var = (l0) n0.c(l0.class);
                c93.g gVar = this.f13434g;
                ((p1) l0Var).getClass();
                this.f13435h = new v83.e(this, cVar, gVar);
            }
            v83.f fVar = this.f13435h;
            if (fVar != null) {
                ((v83.e) fVar).c();
            }
            v83.f fVar2 = this.f13435h;
            if (fVar2 == null || (floatMultiTaskIndicatorView = ((v83.e) fVar2).f380227d) == null) {
                return;
            }
            m2.j("MicroMsg.FloatMultiTaskIndicatorView", "onFloatBallInfoCountChanged", null);
            TextView textView = floatMultiTaskIndicatorView.indicatorTextView;
            if (textView != null) {
                Context context = floatMultiTaskIndicatorView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (((p1) ((l0) n0.c(l0.class))).da()) {
                    strC = u3.j.c(context, R.string.c0x);
                    kotlin.jvm.internal.o.d(strC);
                } else {
                    strC = u3.j.c(context, R.string.h0u);
                    kotlin.jvm.internal.o.d(strC);
                }
                textView.setText(strC);
            }
            TextView textView2 = floatMultiTaskIndicatorView.indicatorTextView;
            if (textView2 != null) {
                Context context2 = floatMultiTaskIndicatorView.getContext();
                int i16 = floatMultiTaskIndicatorView.a() ? R.color.adh : R.color.qs;
                Object obj = u3.j.f369215a;
                textView2.setTextColor(u3.f.a(context2, i16));
            }
            ImageView imageView2 = floatMultiTaskIndicatorView.f141603d;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.en);
            }
            ImageView imageView3 = floatMultiTaskIndicatorView.indicatorImageView;
            if (imageView3 != null) {
                imageView3.setImageDrawable(fv4.a.e(floatMultiTaskIndicatorView.getResources(), ((p1) ((l0) n0.c(l0.class))).da() ? R.raw.icons_multi_task_star_line_regular : R.raw.multitask_indicator_icon, 0.0f));
            }
            if (!floatMultiTaskIndicatorView.a() || (imageView = floatMultiTaskIndicatorView.indicatorImageView) == null) {
                return;
            }
            Context context3 = floatMultiTaskIndicatorView.getContext();
            Object obj2 = u3.j.f369215a;
            imageView.setColorFilter(new PorterDuffColorFilter(u3.f.a(context3, R.color.adh), PorterDuff.Mode.SRC_IN));
        }
    }

    public final void S(boolean z16) {
        m2.j("MicroMsg.PageMultiTaskHelper", "finishPage", null);
        if (T() && !z16) {
            m2.j("MicroMsg.PageMultiTaskHelper", "is not need to finish page", null);
            return;
        }
        s83.c cVar = this.f13431d;
        if ((cVar != null ? cVar.getActivity() : null) instanceof MMActivity) {
            x3.i(new p(this), 200L);
        }
        if (cVar != null) {
            cVar.k(false, this);
        }
    }

    public final boolean T() {
        return ((p1) ((l0) n0.c(l0.class))).da();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U(int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b93.v.U(int, boolean):boolean");
    }

    public void V(boolean z16, int i16, c animType) {
        kotlin.jvm.internal.o.g(animType, "animType");
        m2.j("MicroMsg.PageMultiTaskHelper", "animType: %s", animType.toString());
        W(z16, i16, animType);
    }

    public final void W(boolean z16, int i16, c cVar) {
        dg4 dg4Var = this.f13399c;
        xf4 xf4Var = dg4Var != null ? (xf4) dg4Var.getCustom(6) : null;
        if (xf4Var != null) {
            xf4Var.set(0, Long.valueOf(i16));
        }
        if (!a() || !s()) {
            if (z16) {
                m2.j("MicroMsg.PageMultiTaskHelper", "onMenuMultiTaskSelected, enter multiTask, type: %d", Integer.valueOf(i16));
                O(new r(this, cVar, i16));
                return;
            } else {
                m2.j("MicroMsg.PageMultiTaskHelper", "onMenuMultiTaskSelected, do nothing", null);
                a0();
                return;
            }
        }
        m2.j("MicroMsg.PageMultiTaskHelper", "onMenuMultiTaskSelected, has info, type: %d", Integer.valueOf(i16));
        dg4 dg4Var2 = this.f13399c;
        xf4 xf4Var2 = dg4Var2 != null ? (xf4) dg4Var2.getCustom(6) : null;
        if (xf4Var2 != null) {
            xf4Var2.set(1, 1L);
        }
        if (!z16) {
            a0();
        }
        U(4, false);
    }

    public final void X(Bitmap bitmap, boolean z16, boolean z17, boolean z18, boolean z19) {
        m2.j("MicroMsg.PageMultiTaskHelper", "onMultiTaskAnimDone, forceUpdate:" + z16 + ", needUpdateInfo:" + z17 + ", needShowTip:" + z18, null);
        if (z17) {
            l(bitmap, z16);
        }
        if (!z18) {
            S(z19);
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        s sVar = new s(this, z19);
        ((p1) l0Var).getClass();
        s83.c cVar = this.f13431d;
        if (cVar != null) {
            cVar.getActivity();
        }
        boolean z26 = r4.H("multitask_tips_config").getBoolean(((i1) n0.c(i1.class)).ga() ? "multitask_new_tips_show" : "multitask_tips_show", false);
        m2.j("MicroMsg.MultiTaskTipsHelper", "showTips, flag: " + z26, null);
        if (z26) {
            S(z19);
            return;
        }
        g93.a aVar = new g93.a(sVar);
        Pattern pattern = ah0.v.f3296a;
        x3.i(aVar, 0L);
    }

    public void Y(int i16, MultiTaskInfo multiTaskInfo) {
    }

    public boolean Z() {
        return true;
    }

    @Override // b93.b, b93.e
    public boolean a() {
        yf4 yf4Var;
        if (x8.K0(this.f13439l)) {
            r30 r30Var = this.f13398b;
            if (x8.K0((r30Var == null || (yf4Var = (yf4) r30Var.getCustom(0)) == null) ? null : yf4Var.getString(0)) && x8.K0(this.f13440m)) {
                return false;
            }
        }
        return true;
    }

    public final void a0() {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo != null) {
            if (((p1) ((l0) n0.c(l0.class))).da() ? ((p1) ((l0) n0.c(l0.class))).sa(multiTaskInfo) : false) {
                bv4.m mVarC = n0.c(l0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                l0 l0Var = (l0) mVarC;
                MultiTaskInfo multiTaskInfo2 = this.f13397a;
                kotlin.jvm.internal.o.d(multiTaskInfo2);
                String str = multiTaskInfo2.field_id;
                MultiTaskInfo multiTaskInfo3 = this.f13397a;
                kotlin.jvm.internal.o.d(multiTaskInfo3);
                l0.T6(l0Var, str, multiTaskInfo3.field_type, false, 4, null);
                s83.c cVar = this.f13431d;
                if ((cVar != null ? cVar.getActivity() : null) != null) {
                    Activity activity = cVar != null ? cVar.getActivity() : null;
                    int i16 = c4.f198366n;
                    b4 b4Var = new b4(activity);
                    b4Var.d(R.string.o0z);
                    b4Var.c();
                }
                l0 l0Var2 = (l0) n0.c(l0.class);
                MultiTaskInfo multiTaskInfo4 = this.f13397a;
                ((p1) l0Var2).getClass();
                ((i1) ((j0) n0.c(j0.class))).getClass();
                Iterator it = i1.f141635x.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a(0, multiTaskInfo4);
                }
            }
        }
    }

    @Override // b93.b, b93.e
    public Bitmap b() throws Throwable {
        Bitmap bitmapA;
        yf4 yf4Var;
        l0 l0Var = (l0) n0.c(l0.class);
        r30 r30Var = this.f13398b;
        ((p1) l0Var).getClass();
        if (a3.q()) {
            bitmapA = s93.b.f354099a.a(u0.f141695a.b("Home"), null);
        } else {
            bitmapA = s93.b.f354099a.a((r30Var == null || (yf4Var = (yf4) r30Var.getCustom(0)) == null) ? null : yf4Var.getString(3), null);
        }
        ((t0) t0.f344539d).p(new q(this));
        return bitmapA;
    }

    public void b0(r30 r30Var) {
        dg4 dg4Var;
        yf4 yf4Var;
        yf4 yf4Var2;
        yf4 yf4Var3;
        yf4 yf4Var4;
        yf4 yf4Var5;
        this.f13439l = (r30Var == null || (yf4Var5 = (yf4) r30Var.getCustom(0)) == null) ? null : yf4Var5.getString(1);
        this.f13440m = (r30Var == null || (yf4Var4 = (yf4) r30Var.getCustom(0)) == null) ? null : yf4Var4.getString(4);
        if (r30Var != null && (yf4Var3 = (yf4) r30Var.getCustom(0)) != null) {
            yf4Var3.getBoolean(5);
        }
        if (r30Var != null && (yf4Var2 = (yf4) r30Var.getCustom(0)) != null) {
            yf4Var2.getBoolean(6);
        }
        this.f13442o = (r30Var == null || (yf4Var = (yf4) r30Var.getCustom(0)) == null) ? -1 : yf4Var.getInteger(7);
        this.f13441n = r30Var != null && r30Var.getBoolean(2);
        this.f13398b = r30Var;
        m2.j("MicroMsg.PageMultiTaskHelper", "commoninfo position: " + this.f13439l + ",ori_position: " + this.f13440m + ", itemPos:" + this.f13442o + ", fromTaskBar:" + Boolean.valueOf(this.f13441n).booleanValue(), null);
        if (a()) {
            ah0.v.T(n(), new t(this, r30Var));
            if (v()) {
                s83.c cVar = this.f13431d;
                Activity activity = cVar != null ? cVar.getActivity() : null;
                if (activity != null) {
                    activity.setRequestedOrientation(-1);
                }
            }
        }
        if (r30Var == null && (dg4Var = this.f13399c) != null) {
            dg4Var.set(0, "");
        }
        if (r30Var != null) {
            if (!x8.K0(r30Var.getString(1))) {
                dg4 dg4Var2 = this.f13399c;
                if (dg4Var2 != null) {
                    dg4Var2.set(0, r30Var.getString(1));
                }
                MultiTaskInfo multiTaskInfo = this.f13397a;
                if (multiTaskInfo != null) {
                    dg4 dg4Var3 = this.f13399c;
                    if (dg4Var3 != null) {
                        dg4Var3.set(3, Integer.valueOf(multiTaskInfo.field_type));
                    }
                    dg4 dg4Var4 = this.f13399c;
                    if (dg4Var4 != null) {
                        dg4Var4.set(2, multiTaskInfo.field_id);
                    }
                }
                dg4 dg4Var5 = this.f13399c;
                zf4 zf4Var = dg4Var5 != null ? (zf4) dg4Var5.getCustom(5) : null;
                if (zf4Var != null) {
                    ((p1) ((l0) n0.c(l0.class))).getClass();
                    zf4Var.set(0, Long.valueOf(kc.c()));
                }
                m2.j("MicroMsg.PageMultiTaskHelper", "secdata multitask scene enter contextId: %s", r30Var.getString(1));
            }
            yf4 yf4Var6 = (yf4) r30Var.getCustom(0);
            if (yf4Var6 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < yf4Var6.getLong(8) || yf4Var6.getLong(8) == 0) {
                    return;
                }
                dg4 dg4Var6 = this.f13399c;
                cg4 cg4Var = dg4Var6 != null ? (cg4) dg4Var6.getCustom(8) : null;
                if (cg4Var != null) {
                    cg4Var.set(0, Long.valueOf(jCurrentTimeMillis - yf4Var6.getLong(8)));
                }
                yf4Var6.set(8, 0L);
            }
        }
    }

    @Override // b93.b, b93.e
    public boolean d() {
        l0 l0Var = (l0) n0.c(l0.class);
        s83.c cVar = this.f13431d;
        Activity activity = cVar != null ? cVar.getActivity() : null;
        ((p1) l0Var).getClass();
        if ((activity == null ? false : ((w50.j) ((w50.i) n0.c(w50.i.class))).ga(activity)) || T()) {
            return false;
        }
        return this.f13446s;
    }

    @Override // b93.b, b93.e
    public String e() {
        return this.f13440m;
    }

    @Override // b93.b, b93.e
    public boolean f() {
        Activity activity;
        Resources resources;
        Configuration configuration;
        s83.c cVar = this.f13431d;
        return (cVar == null || (activity = cVar.getActivity()) == null || (resources = activity.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true;
    }

    @Override // b93.b, b93.e
    public String getPosition() {
        return this.f13439l;
    }

    @Override // b93.b, b93.e
    public Bitmap h(Bitmap bitmap) {
        return P(bitmap, f());
    }

    @Override // b93.b, b93.e
    public void k() {
        m2.j("MicroMsg.PageMultiTaskHelper", "showHome", null);
        bv4.m mVarC = n0.c(l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        l0.ec((l0) mVarC, 1, null, 0, null, 14, null);
        ah0.v.T(50L, new u(this));
    }

    @Override // c93.e
    public void onOrientationChange(int i16) {
    }

    @Override // b93.b
    public int p() {
        return this.f13442o;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0093  */
    @Override // b93.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(int r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b93.v.y(int, java.lang.String):void");
    }
}

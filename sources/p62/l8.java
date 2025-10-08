package p62;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ey1;
import wq4.r12;
import wq4.rv1;
import wq4.uv1;
import wq4.xv4;
import wq4.yv4;
import wq4.z35;

/* loaded from: classes3.dex */
public class l8 extends UIComponent implements com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public int A1;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f324917J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final oh5.g N;
    public final oh5.g P;
    public final oh5.g Q;
    public final oh5.g R;
    public final oh5.g S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public final oh5.g W;
    public boolean X;
    public uv1 Y;
    public boolean Z;

    /* renamed from: d */
    public final oh5.g f324918d;

    /* renamed from: e */
    public final oh5.g f324919e;

    /* renamed from: f */
    public final oh5.g f324920f;

    /* renamed from: g */
    public final oh5.g f324921g;

    /* renamed from: h */
    public final oh5.g f324922h;

    /* renamed from: i */
    public final oh5.g f324923i;

    /* renamed from: l1 */
    public rv1 f324924l1;

    /* renamed from: m */
    public final oh5.g f324925m;

    /* renamed from: n */
    public final oh5.g f324926n;

    /* renamed from: o */
    public final oh5.g f324927o;

    /* renamed from: p */
    public final oh5.g f324928p;

    /* renamed from: p0 */
    public int f324929p0;

    /* renamed from: p1 */
    public yv4 f324930p1;

    /* renamed from: q */
    public final oh5.g f324931q;

    /* renamed from: q1 */
    public String f324932q1;

    /* renamed from: r */
    public final oh5.g f324933r;

    /* renamed from: r1 */
    public b32.s1 f324934r1;

    /* renamed from: s */
    public final oh5.g f324935s;

    /* renamed from: s1 */
    public final ob f324936s1;

    /* renamed from: t */
    public final oh5.g f324937t;

    /* renamed from: t1 */
    public String f324938t1;

    /* renamed from: u */
    public final oh5.g f324939u;

    /* renamed from: u1 */
    public boolean f324940u1;

    /* renamed from: v */
    public final oh5.g f324941v;

    /* renamed from: v1 */
    public com.tencent.mm.ui.widget.dialog.r3 f324942v1;

    /* renamed from: w */
    public final oh5.g f324943w;

    /* renamed from: w1 */
    public int f324944w1;

    /* renamed from: x */
    public final oh5.g f324945x;

    /* renamed from: x0 */
    public int f324946x0;

    /* renamed from: x1 */
    public di5.a f324947x1;

    /* renamed from: y */
    public final oh5.g f324948y;

    /* renamed from: y0 */
    public String f324949y0;

    /* renamed from: y1 */
    public di5.p f324950y1;

    /* renamed from: z */
    public final oh5.g f324951z;

    /* renamed from: z1 */
    public com.tencent.mm.plugin.finder.assist.y1 f324952z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324918d = oh5.h.a(new o7(activity));
        this.f324919e = oh5.h.a(new j8(activity));
        this.f324920f = oh5.h.a(new k8(activity));
        this.f324921g = oh5.h.a(new f4(activity));
        this.f324922h = oh5.h.a(new k7(activity));
        this.f324923i = oh5.h.a(new u6(activity));
        this.f324925m = oh5.h.a(new d7(activity));
        this.f324926n = oh5.h.a(new y6(activity));
        this.f324927o = oh5.h.a(new f7(activity));
        this.f324928p = oh5.h.a(new h7(activity));
        this.f324931q = oh5.h.a(new y7(activity));
        this.f324933r = oh5.h.a(new t6(activity));
        this.f324935s = oh5.h.a(new c7(activity));
        this.f324937t = oh5.h.a(new b7(activity));
        this.f324939u = oh5.h.a(new l7(activity));
        this.f324941v = oh5.h.a(new j7(activity));
        this.f324943w = oh5.h.a(new i7(activity));
        this.f324945x = oh5.h.a(new a7(activity));
        this.f324948y = oh5.h.a(new v6(activity));
        this.f324951z = oh5.h.a(new w6(activity));
        this.A = oh5.h.a(new g7(activity));
        this.B = oh5.h.a(new m7(activity));
        this.C = oh5.h.a(new n7(activity));
        this.D = oh5.h.a(new z6(activity));
        this.E = oh5.h.a(new e8(activity));
        this.F = oh5.h.a(new e7(activity));
        this.G = oh5.h.a(new j4(activity));
        this.H = oh5.h.a(new f8(activity));
        this.I = oh5.h.a(new h5(activity));
        this.f324917J = oh5.h.a(new g4(activity));
        this.K = oh5.h.a(new e5(activity));
        this.L = oh5.h.a(new h4(activity));
        this.M = oh5.h.a(new f5(activity));
        this.N = oh5.h.a(new g5(activity));
        this.P = oh5.h.a(new i8(activity));
        this.Q = oh5.h.a(new h8(activity));
        this.R = oh5.h.a(new u7(activity));
        this.S = oh5.h.a(new a8(activity));
        this.T = oh5.h.a(new d5(activity));
        this.U = oh5.h.a(new z7(activity));
        this.V = oh5.h.a(new x6(activity));
        this.W = oh5.h.a(new b8(this));
        this.f324936s1 = new ob();
        this.f324938t1 = "";
        this.f324944w1 = this instanceof o8 ? 3 : 2;
        this.A1 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(p62.l8 r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.l8.B3(p62.l8, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(p62.l8 r4, kotlin.coroutines.Continuation r5) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof p62.j5
            if (r0 == 0) goto L16
            r0 = r5
            p62.j5 r0 = (p62.j5) r0
            int r1 = r0.f324861g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f324861g = r1
            goto L1b
        L16:
            p62.j5 r0 = new p62.j5
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f324859e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f324861g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f324858d
            p62.l8 r4 = (p62.l8) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L50
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.T3()
            if (r5 == 0) goto L43
            r2 = 0
            r5.setRadius(r2)
        L43:
            r0.f324858d = r4
            r0.f324861g = r3
            r2 = 100
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r2, r0)
            if (r5 != r1) goto L50
            goto L6f
        L50:
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.T3()
            android.graphics.Bitmap r1 = com.tencent.mm.sdk.platformtools.x.W(r5)
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.T3()
            if (r5 == 0) goto L6c
            android.app.Activity r4 = r4.getContext()
            r0 = 20
            int r4 = com.tencent.mm.plugin.appbrand.ui.t5.a(r4, r0)
            float r4 = (float) r4
            r5.setRadius(r4)
        L6c:
            kotlin.jvm.internal.o.d(r1)
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.l8.C3(p62.l8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(l8 l8Var) {
        if (!l8Var.X && l8Var.f324944w1 == 1) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) l8Var.getContext(), 1, false);
            i1Var.f198461i = new p7(l8Var);
            i1Var.f198469q = new q7(l8Var, i1Var);
            i1Var.f198453d = new r7(l8Var);
            i1Var.u();
        }
    }

    public static /* synthetic */ Object G3(l8 l8Var, int i16, Continuation continuation, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiSaveChange");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        return l8Var.F3(i16, continuation);
    }

    public static /* synthetic */ void L3(l8 l8Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doScene");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        l8Var.K3(z16);
    }

    public static /* synthetic */ void b4(l8 l8Var, int i16, int i17, int i18, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21106");
        }
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        l8Var.a4(i16, i17);
    }

    public static /* synthetic */ void g4(l8 l8Var, boolean z16, int i16, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAnchorBottomWithState");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        l8Var.f4(z16);
    }

    public static /* synthetic */ void l4(l8 l8Var, boolean z16, DialogInterface.OnCancelListener onCancelListener, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOrDimissLoading");
        }
        if ((i16 & 2) != 0) {
            onCancelListener = null;
        }
        l8Var.k4(z16, onCancelListener);
    }

    public final void E3() {
        rv1 rv1Var;
        xv4 xv4Var;
        String string;
        String string2;
        rv1 rv1Var2;
        xv4 xv4Var2;
        if (this.f324944w1 == 1) {
            return;
        }
        uv1 uv1Var = this.Y;
        oh5.f0 f0Var = null;
        if (uv1Var != null && (rv1Var = (rv1) uv1Var.getCustom(1)) != null && (xv4Var = (xv4) rv1Var.getCustom(16)) != null && (string = xv4Var.getString(3)) != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                R3().setVisibility(0);
                TextView textViewR3 = R3();
                uv1 uv1Var2 = this.Y;
                if (uv1Var2 == null || (rv1Var2 = (rv1) uv1Var2.getCustom(1)) == null || (xv4Var2 = (xv4) rv1Var2.getCustom(16)) == null || (string2 = xv4Var2.getString(2)) == null) {
                    string2 = "";
                }
                textViewR3.setText(string2);
                R3().setOnClickListener(new i4(string, this));
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            R3().setVisibility(8);
        }
    }

    public final Object F3(int i16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        d05.e.launchUI$default(this, null, null, new a5(this, nVar, i16, null), 3, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void I3(boolean z16, int i16) throws Resources.NotFoundException {
        View view;
        View view2;
        View view3;
        ImageView imageView;
        ImageView imageView2;
        int i17 = R.dimen.cz;
        int iF = is4.a.f(getContext(), z16 ? R.dimen.cz : R.dimen.cs);
        if (z16) {
            i17 = R.dimen.d7;
        }
        int iF2 = is4.a.f(getContext(), i17);
        c4 c4Var = (c4) W3().o0(i16);
        ViewGroup.LayoutParams layoutParams = null;
        ViewGroup.LayoutParams layoutParams2 = (c4Var == null || (imageView2 = c4Var.f324672e) == null) ? null : imageView2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = iF;
        }
        ViewGroup.LayoutParams layoutParams3 = (c4Var == null || (imageView = c4Var.f324672e) == null) ? null : imageView.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = iF;
        }
        ViewGroup.LayoutParams layoutParams4 = (c4Var == null || (view3 = c4Var.f324671d) == null) ? null : view3.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.width = iF2;
        }
        if (c4Var != null && (view2 = c4Var.f324671d) != null) {
            layoutParams = view2.getLayoutParams();
        }
        if (layoutParams != null) {
            layoutParams.height = iF2;
        }
        if (c4Var == null || (view = c4Var.itemView) == null) {
            return;
        }
        view.requestLayout();
    }

    public final void J3(rv1 rv1Var, String str) {
        String strE = np2.c.e(getContext());
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(getActivity());
        rg0.j1.d().g(new g32.t4(strE, rv1Var, 1, k9VarWc != null ? ((jz) k9VarWc).J3() : null, null, null, str, Integer.valueOf(rv1Var.getInteger(14)), null, 0L, 816, null));
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.t2 t2Var = yc2.t2.f434537i;
        String string = rv1Var.getString(3);
        if (string == null) {
            string = "";
        }
        h0Var.mc(t2Var, "", string, "");
        l4(this, true, null, 2, null);
    }

    public final void K3(boolean z16) {
        String string;
        ob obVar = this.f324936s1;
        if (obVar.f325027a || (this instanceof o8)) {
            return;
        }
        if (z16) {
            k4(true, new c5(this));
        }
        b32.s1 s1Var = this.f324934r1;
        String str = "";
        String strO0 = s1Var != null ? s1Var.O0() : "";
        rv1 rv1Var = obVar.f325028b;
        if (rv1Var != null && (string = rv1Var.getString(4)) != null) {
            str = string;
        }
        rg0.j1.d().g(new g32.u6(strO0, str));
    }

    public final void M3() throws Resources.NotFoundException {
        d4();
        if (!kotlin.jvm.internal.o.b(this.f324932q1, this.f324949y0)) {
            h4(this.f324949y0);
        }
        int i16 = this.f324929p0;
        int i17 = this.f324946x0;
        if (i16 != i17) {
            this.f324929p0 = i17;
            pb pbVar = pb.f325059a;
            int iA = pbVar.a(i17);
            int i18 = this.A1;
            if (i18 != iA) {
                I3(false, i18);
            }
            I3(true, iA);
            this.A1 = iA;
            ey1 ey1VarB = pbVar.b(this.f324929p0);
            if (ey1VarB != null) {
                j4(ey1VarB);
            }
            i4();
        }
    }

    public final void N3() {
        String string;
        if (this.f324940u1) {
            Intent intent = new Intent();
            rv1 rv1Var = this.f324936s1.f325028b;
            if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
                string = "";
            }
            intent.putExtra("ACTIVITY_RESULT_EDIT_NOTICE_KEY", string);
            getActivity().setResult(1001, intent);
        }
    }

    public final Bitmap O3(String str) {
        if (str == null) {
            return null;
        }
        return ((v80.w1) ((w80.b2) bv4.n0.c(w80.b2.class))).fa(getActivity(), str, 12, 0);
    }

    public final ImageView P3() {
        return (ImageView) ((oh5.n) this.f324951z).getValue();
    }

    public final TextView Q3() {
        return (TextView) ((oh5.n) this.f324935s).getValue();
    }

    public final TextView R3() {
        return (TextView) ((oh5.n) this.F).getValue();
    }

    public final View S3() {
        return (View) ((oh5.n) this.A).getValue();
    }

    public final RoundCornerRelativeLayout T3() {
        return (RoundCornerRelativeLayout) ((oh5.n) this.f324943w).getValue();
    }

    public final WeImageView U3() {
        return (WeImageView) ((oh5.n) this.R).getValue();
    }

    public final WeImageView V3() {
        return (WeImageView) ((oh5.n) this.Q).getValue();
    }

    public final RecyclerView W3() {
        return (RecyclerView) ((oh5.n) this.P).getValue();
    }

    public final void X3() throws Resources.NotFoundException {
        g4(this, false, 1, null);
        ((View) ((oh5.n) this.H).getValue()).setOnClickListener(new k5(this));
        ((View) ((oh5.n) this.I).getValue()).setOnClickListener(new l5(this));
        ((View) ((oh5.n) this.K).getValue()).setOnClickListener(new m5(this));
        ((View) ((oh5.n) this.M).getValue()).setOnClickListener(new r5(this));
        V3().setOnClickListener(new s5(this));
        U3().setOnClickListener(new t5(this));
        ((View) ((oh5.n) this.S).getValue()).setOnClickListener(new u5(this));
        RecyclerView recyclerViewW3 = W3();
        if (recyclerViewW3 != null) {
            recyclerViewW3.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerViewW32 = W3();
        if (recyclerViewW32 != null) {
            recyclerViewW32.setAdapter(new e4(this, getContext()));
        }
        oh5.g gVar = this.U;
        ((TextView) ((oh5.n) gVar).getValue()).setText(e4());
        ((TextView) ((oh5.n) gVar).getValue()).setOnClickListener(new v5(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.l8.Y3():void");
    }

    public final void a4(int i16, int i17) throws JSONException {
        String string;
        String string2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "#report21106 type=" + i16 + " result=" + i17, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        ob obVar = this.f324936s1;
        rv1 rv1Var = obVar.f325028b;
        if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
            string = "";
        }
        jSONObject.put("notice_id", string);
        if (i17 != -1) {
            jSONObject.put("result", i17);
        }
        rv1 rv1Var2 = obVar.f325028b;
        jSONObject.put("notice_send_type", rv1Var2 != null ? Integer.valueOf(rv1Var2.getInteger(18)) : "");
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.t2 t2Var = yc2.t2.f434544s;
        String string3 = jSONObject.toString();
        rv1 rv1Var3 = obVar.f325028b;
        pp2.qa.fb(qaVar, t2Var, string3, (rv1Var3 == null || (string2 = rv1Var3.getString(3)) == null) ? "" : string2, null, 8, null);
    }

    public final void c4(int i16) {
        String string = new JSONObject().put("type", i16).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434025v1, string, null, 4, null);
    }

    public final void d4() {
        U3().setIconColor(getContext().getResources().getColor(R.color.aby));
        V3().setIconColor(getContext().getResources().getColor(R.color.aby));
        W3().setVisibility(4);
    }

    public String e4() {
        String string = getContext().getString(R.string.dau);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void f4(boolean z16) throws Resources.NotFoundException {
        int i16 = this.f324944w1;
        oh5.g gVar = this.f324948y;
        oh5.g gVar2 = this.N;
        oh5.g gVar3 = this.T;
        oh5.g gVar4 = this.G;
        oh5.g gVar5 = this.f324921g;
        oh5.g gVar6 = this.f324920f;
        oh5.g gVar7 = this.f324918d;
        if (i16 == 2) {
            ((View) ((oh5.n) gVar7).getValue()).setBackgroundColor(-1);
            View view = (View) ((oh5.n) gVar6).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = (View) ((oh5.n) gVar5).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            P3().setVisibility(0);
            View view3 = (View) ((oh5.n) gVar4).getValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            E3();
            P3().setImageDrawable(getContext().getResources().getDrawable(R.raw.icons_outlined_back));
            ((LinearLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new c8(this));
            View viewS3 = S3();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewS3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewS3, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z16) {
                M3();
            }
        } else if (i16 == 1) {
            ((View) ((oh5.n) gVar7).getValue()).setBackgroundColor(-16777216);
            View view6 = (View) ((oh5.n) gVar6).getValue();
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = (View) ((oh5.n) gVar5).getValue();
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view7, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            P3().setVisibility(8);
            View view8 = (View) ((oh5.n) gVar4).getValue();
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view8, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view9 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view9, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view10, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            R3().setVisibility(8);
            ((LinearLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new d8(this));
            P3().setImageDrawable(getContext().getResources().getDrawable(R.raw.icons_outlined_back));
            View viewS32 = S3();
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(viewS32, arrayList12.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS32.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewS32, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (i16 == 3) {
            ((View) ((oh5.n) gVar7).getValue()).setBackgroundColor(-1);
            View view11 = (View) ((oh5.n) gVar6).getValue();
            ArrayList arrayList13 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(view11, arrayList13.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view12 = (View) ((oh5.n) gVar5).getValue();
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(view12, arrayList14.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            P3().setVisibility(0);
            P3().setImageDrawable(getContext().getResources().getDrawable(R.raw.icons_outlined_back));
            View view13 = (View) ((oh5.n) gVar4).getValue();
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(8);
            Collections.reverse(arrayList15);
            ie0.a.d(view13, arrayList15.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view14 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(0);
            Collections.reverse(arrayList16);
            ie0.a.d(view14, arrayList16.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view15 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(view15, arrayList17.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            R3().setVisibility(8);
            View viewS33 = S3();
            ArrayList arrayList18 = new ArrayList();
            arrayList18.add(8);
            Collections.reverse(arrayList18);
            ie0.a.d(viewS33, arrayList18.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS33.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(viewS33, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z16) {
                M3();
            }
        }
        if (this.f324936s1.f325027a) {
            View viewS34 = S3();
            ArrayList arrayList19 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList19.add(8);
            Collections.reverse(arrayList19);
            ie0.a.d(viewS34, arrayList19.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS34.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(viewS34, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setAnchorBottomWithState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aw5;
    }

    public final void h4(String str) {
        this.f324932q1 = str;
        boolean z16 = str == null || str.length() == 0;
        oh5.g gVar = this.f324927o;
        oh5.g gVar2 = this.f324945x;
        if (z16) {
            ImageView imageView = (ImageView) ((oh5.n) gVar2).getValue();
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ((LinearLayout) ((oh5.n) gVar).getValue()).setPadding(com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 80), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40));
            ViewGroup.LayoutParams layoutParams = Q3().getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
                ((LinearLayout.LayoutParams) layoutParams).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 48);
                Q3().setLayoutParams(layoutParams);
            }
        } else {
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            fVar.f270467a = false;
            a20 a20Var = a20.f118939a;
            fVar.f270472f = a20Var.M0();
            fVar.f270471e = a20Var.N0();
            ij0.i iVarA = fVar.a();
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
            oe2.z3 z3Var = new oe2.z3(this.f324932q1, f40.f119622f);
            ImageView imageView2 = (ImageView) ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(imageView2, "<get-mCoverImageView>(...)");
            m1Var.c(z3Var, imageView2, iVarA);
            ImageView imageView3 = (ImageView) ((oh5.n) gVar2).getValue();
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ((LinearLayout) ((oh5.n) gVar).getValue()).setPadding(com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40));
            ViewGroup.LayoutParams layoutParams2 = Q3().getLayoutParams();
            if (layoutParams2 != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
                ((LinearLayout.LayoutParams) layoutParams2).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40);
                Q3().setLayoutParams(layoutParams2);
            }
        }
        Q3().setVisibility(4);
        d05.e.launchUI$default(this, null, null, new i5(this, null), 3, null);
    }

    public final void i4() {
        Bitmap bitmapO3;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.protobuf.g byteString2;
        LinkedList<z35> list;
        String string;
        LinkedList<z35> list2;
        ob obVar = this.f324936s1;
        oh5.f0 f0Var = null;
        if (obVar.f325027a) {
            r12 r12Var = obVar.f325029c;
            if (r12Var == null || (list2 = r12Var.getList(8)) == null) {
                bitmapO3 = null;
            } else {
                bitmapO3 = null;
                for (z35 z35Var : list2) {
                    if (z35Var.getList(1).contains(Integer.valueOf(this.f324929p0))) {
                        com.tencent.mm.protobuf.g byteString3 = z35Var.getByteString(0);
                        bitmapO3 = com.tencent.mm.sdk.platformtools.x.C(byteString3 != null ? byteString3.f181696a : null);
                    }
                }
            }
            if (bitmapO3 == null) {
                r12 r12Var2 = obVar.f325029c;
                if (!((r12Var2 == null || (string = r12Var2.getString(0)) == null || string.length() != 0) ? false : true)) {
                    r12 r12Var3 = obVar.f325029c;
                    bitmapO3 = com.tencent.mm.sdk.platformtools.x.C(Base64.decode(r12Var3 != null ? r12Var3.getString(0) : null, 0));
                }
            }
            if (bitmapO3 == null) {
                if (obVar.d().length() > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "living qrCode: ".concat(obVar.d()), null);
                    bitmapO3 = O3(obVar.d());
                }
            }
        } else {
            uv1 uv1Var = this.Y;
            if (uv1Var == null || (list = uv1Var.getList(6)) == null) {
                bitmapO3 = null;
            } else {
                bitmapO3 = null;
                for (z35 z35Var2 : list) {
                    if (z35Var2.getList(1).contains(Integer.valueOf(this.f324929p0))) {
                        com.tencent.mm.protobuf.g byteString4 = z35Var2.getByteString(0);
                        bitmapO3 = com.tencent.mm.sdk.platformtools.x.C(byteString4 != null ? byteString4.f181696a : null);
                    }
                }
            }
            if (bitmapO3 == null) {
                uv1 uv1Var2 = this.Y;
                if (!((uv1Var2 == null || (byteString2 = uv1Var2.getByteString(2)) == null || byteString2.f181696a.length != 0) ? false : true)) {
                    uv1 uv1Var3 = this.Y;
                    bitmapO3 = com.tencent.mm.sdk.platformtools.x.C((uv1Var3 == null || (byteString = uv1Var3.getByteString(2)) == null) ? null : byteString.g());
                }
            }
            if (bitmapO3 == null) {
                uv1 uv1Var4 = this.Y;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(uv1Var4 != null ? uv1Var4.getString(3) : null)) {
                    StringBuilder sb6 = new StringBuilder("notice qrCode: ");
                    uv1 uv1Var5 = this.Y;
                    sb6.append(uv1Var5 != null ? uv1Var5.getString(3) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", sb6.toString(), null);
                    uv1 uv1Var6 = this.Y;
                    bitmapO3 = O3(uv1Var6 != null ? uv1Var6.getString(3) : null);
                }
            }
        }
        if (this instanceof o8) {
            bitmapO3 = O3("wx://live/sg?CAsQAQ");
        }
        if (bitmapO3 != null) {
            ((ImageView) ((oh5.n) this.f324941v).getValue()).setImageBitmap(bitmapO3);
            View view = (View) ((oh5.n) this.E).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            tw4.u7.i(getActivity(), getActivity().getResources().getString(R.string.e1g), R.raw.icons_filled_close);
        }
        View view2 = (View) ((oh5.n) this.f324917J).getValue();
        uv1 uv1Var7 = this.Y;
        int i16 = uv1Var7 != null && uv1Var7.getInteger(10) == 1 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = (View) ((oh5.n) this.K).getValue();
        uv1 uv1Var8 = this.Y;
        int i17 = uv1Var8 != null && uv1Var8.getInteger(10) == 1 ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = (View) ((oh5.n) this.L).getValue();
        rv1 rv1Var = obVar.f325028b;
        int i18 = !(rv1Var != null && rv1Var.getInteger(20) == 1) && !obVar.f325027a ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = (View) ((oh5.n) this.M).getValue();
        rv1 rv1Var2 = obVar.f325028b;
        int i19 = ((rv1Var2 != null && rv1Var2.getInteger(20) == 1) || obVar.f325027a) ? false : true ? 0 : 8;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(i19));
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void j4(ey1 style) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(style, "style");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "#setStyleToUI bg_type=" + style.getInteger(1) + " bg_sub_type=" + style.getString(2) + " fg_color=" + style.getString(3) + " finder_logo_color=" + style.getString(4) + " auth_icon_url=" + style.getString(5), null);
        this.f324929p0 = style.getInteger(0);
        int iA = pb.f325059a.a(style.getInteger(0));
        int i16 = this.A1;
        if (i16 != iA) {
            I3(false, i16);
        }
        I3(true, iA);
        this.A1 = iA;
        int integer = style.getInteger(1);
        oe2.p1 p1Var = oe2.p1.f319052a;
        oh5.g gVar = this.f324926n;
        if (integer == 0) {
            String string2 = style.getString(2);
            if (string2 != null) {
                if (!(string2.length() > 0)) {
                    string2 = null;
                }
                if (string2 != null) {
                    try {
                        ((ImageView) ((oh5.n) gVar).getValue()).setImageBitmap(null);
                        ((ImageView) ((oh5.n) gVar).getValue()).setBackgroundColor(Color.parseColor(string2));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e16.toString(), null);
                    }
                }
            }
        } else if (integer == 1) {
            b32.s1 s1Var = this.f324934r1;
            if (s1Var != null) {
                if (!(s1Var.O0().length() > 0)) {
                    s1Var = null;
                }
                if (s1Var != null) {
                    bv4.m mVarC = bv4.n0.c(v52.d5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    v52.d5.U7((v52.d5) mVarC, s1Var.getAvatarUrl(), (ImageView) ((oh5.n) gVar).getValue(), null, 4, null);
                }
            }
        } else if (integer == 2 && (string = style.getString(2)) != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                fj0.d dVarE = p1Var.e();
                oe2.z3 z3Var = new oe2.z3(string, f40.f119622f);
                ImageView imageView = (ImageView) ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(imageView, "<get-mContentStyleBg>(...)");
                dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319037s));
            }
        }
        String string3 = style.getString(3);
        if (string3 != null) {
            if (!(string3.length() > 0)) {
                string3 = null;
            }
            if (string3 != null) {
                try {
                    int color = Color.parseColor(string3);
                    ((TextView) ((oh5.n) this.f324928p).getValue()).setTextColor(color);
                    ((TextView) ((oh5.n) this.f324931q).getValue()).setTextColor(color);
                    Q3().setTextColor(color);
                    ((TextView) ((oh5.n) this.f324937t).getValue()).setTextColor(color);
                    ((TextView) ((oh5.n) this.f324939u).getValue()).setTextColor(color);
                    ((TextView) ((oh5.n) this.B).getValue()).setTextColor(color);
                    ((TextView) ((oh5.n) this.C).getValue()).setTextColor(color);
                    ((TextView) ((oh5.n) this.D).getValue()).setTextColor(color);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e17.toString(), null);
                }
            }
        }
        String string4 = style.getString(4);
        if (string4 != null) {
            if (!(string4.length() > 0)) {
                string4 = null;
            }
            if (string4 != null) {
                try {
                    ((WeImageView) ((oh5.n) this.f324925m).getValue()).setIconColor(Color.parseColor(string4));
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e18.toString(), null);
                }
            }
        }
        String string5 = style.getString(5);
        if (string5 != null) {
            String str = string5.length() > 0 ? string5 : null;
            if (str != null) {
                fj0.d dVarE2 = p1Var.e();
                oe2.z3 z3Var2 = new oe2.z3(str, f40.f119622f);
                ImageView imageView2 = (ImageView) ((oh5.n) this.f324933r).getValue();
                kotlin.jvm.internal.o.f(imageView2, "<get-mAuthView>(...)");
                dVarE2.c(z3Var2, imageView2, p1Var.h(oe2.o1.f319037s));
            }
        }
    }

    public final void k4(boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        ah0.v.V(new g8(z16, this, onCancelListener));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1000) {
            if (i16 == 100113 && i17 == -1) {
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = intent != null ? (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO") : null;
                String str = captureDataManager$CaptureVideoNormalModel != null ? captureDataManager$CaptureVideoNormalModel.f146448f : null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "REQUEST_CODE_EDIT_AND_CROP_IMAGE filePath: " + str, null);
                if (str == null || !com.tencent.mm.vfs.w6.k(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", "REQUEST_CODE_EDIT_AND_CROP_IMAGE ERROR! filePath=" + str, null);
                    return;
                }
                h4(str);
            }
        } else if (intent != null && i17 == -1) {
            Uri data = intent.getData();
            String path = data != null ? data.getPath() : null;
            if (com.tencent.mm.sdk.platformtools.x8.K0(path)) {
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                AppCompatActivity activity = getActivity();
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                String str2 = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                ((i70.e) oVar).getClass();
                path = com.tencent.mm.pluginsdk.ui.tools.g7.b(activity, intent, str2);
            }
            String str3 = path;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "REQUEST_CODE_SELECT_IMAGE filePath[" + str3 + "] " + intent, null);
            if (str3 == null) {
                return;
            }
            com.tencent.mm.plugin.finder.assist.y1 y1Var = new com.tencent.mm.plugin.finder.assist.y1(getActivity(), 100113);
            this.f324952z1 = y1Var;
            com.tencent.mm.plugin.finder.assist.y1.a(y1Var, str3, com.tencent.mm.plugin.finder.assist.y1.f97190h.a(), 1.7777778f, getActivity().getResources().getColor(R.color.a3c), false, false, 16, null);
        }
        com.tencent.mm.plugin.finder.assist.y1 y1Var2 = this.f324952z1;
        if (y1Var2 != null) {
            y1Var2.b(i17);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        if (this.f324944w1 != 1) {
            N3();
            return super.onBackPressed();
        }
        this.f324944w1 = 2;
        g4(this, false, 1, null);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) throws JSONException {
        super.onBeforeFinish(intent);
        boolean z16 = false;
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_PROFILE", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_QR_NEED_BACK_MEMBER", false);
        ob obVar = this.f324936s1;
        rv1 rv1Var = obVar.f325028b;
        if (rv1Var != null && rv1Var.getInteger(14) == 1) {
            z16 = true;
        }
        if (booleanExtra || booleanExtra2) {
            if (z16) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                Activity context = getContext();
                Intent intent2 = getIntent();
                b32.s1 s1Var = this.f324934r1;
                String strO0 = s1Var != null ? s1Var.O0() : "";
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(intent2, "intent");
                ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).gf(context, intent2, strO0);
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("finder_username", np2.c.e(getContext()));
            intent3.putExtra("KEY_FINDER_SELF_FLAG", true);
            rv1 rv1Var2 = obVar.f325028b;
            intent3.putExtra("KEY_FINDER_LIVE_NOTICE_INFO", rv1Var2 != null ? rv1Var2.toByteArray() : null);
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa.t5((dz0.pa) mVarC, getActivity(), intent3, 0L, null, 0, 0, false, 124, null);
            ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).pe(getActivity(), intent3);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String stringExtra = getActivity().getIntent().getStringExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT");
        if (stringExtra != null) {
            this.f324934r1 = b32.h.f11556a.b(stringExtra);
        }
        byte[] byteArrayExtra = getActivity().getIntent().getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO");
        ob obVar = this.f324936s1;
        if (byteArrayExtra != null) {
            rv1 rv1Var = new rv1();
            rv1Var.parseFrom(byteArrayExtra);
            obVar.f325028b = rv1Var;
            this.f324924l1 = rv1Var;
            obVar.f325027a = false;
        }
        byte[] byteArrayExtra2 = getActivity().getIntent().getByteArrayExtra("KEY_FINDER_LIVE_LIVING_QR_INFO");
        if (byteArrayExtra2 != null) {
            r12 r12Var = new r12();
            r12Var.parseFrom(byteArrayExtra2);
            obVar.f325029c = r12Var;
            obVar.f325027a = true;
        }
        this.Z = getActivity().getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", false);
        Y3();
        X3();
        rg0.j1.d().a(4214, this);
        rg0.j1.d().a(6653, this);
        if (!obVar.f325027a) {
            getRootView().post(new s7(this));
            return;
        }
        this.X = getIntent().getBooleanExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_MOD_PIC_DISABLE", false);
        h4(obVar.a());
        this.f324949y0 = obVar.a();
        ((TextView) ((oh5.n) this.B).getValue()).setText(getContext().getResources().getString(R.string.e1e));
        ((TextView) ((oh5.n) this.C).getValue()).setText(getContext().getResources().getString(R.string.e1n));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "qrcode living url ".concat(obVar.d()), null);
        pb pbVar = pb.f325059a;
        r12 r12Var2 = obVar.f325029c;
        ey1 ey1VarB = pbVar.b(r12Var2 != null ? r12Var2.getInteger(7) : 0);
        if (ey1VarB != null) {
            j4(ey1VarB);
            this.f324946x0 = ey1VarB.getInteger(0);
        }
        yc2.v2[] v2VarArr = yc2.v2.f434639d;
        c4(3);
        i4();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(4214, this);
        rg0.j1.d().s(6653, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f324944w1 == 2) {
            L3(this, false, 1, null);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        l4(this, false, null, 2, null);
        boolean z16 = n1Var instanceof g32.u6;
        String str2 = "";
        ob obVar = this.f324936s1;
        if (!z16) {
            if (n1Var instanceof g32.t4) {
                if (i16 != 0 || i17 != 0) {
                    if (i17 == -200211) {
                        String string4 = str == null || str.length() == 0 ? getActivity().getResources().getString(R.string.e04) : str;
                        kotlin.jvm.internal.o.d(string4);
                        tw4.u7.g(getContext(), string4);
                        return;
                    } else {
                        if (((g32.t4) n1Var).f235726g == 1) {
                            tw4.u7.g(getContext(), getActivity().getResources().getString(R.string.e05));
                            return;
                        }
                        return;
                    }
                }
                if (((g32.t4) n1Var).f235726g == 1) {
                    dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
                    rv1 rv1Var = obVar.f325028b;
                    if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
                        string = "";
                    }
                    ((f12.a1) qaVar).cb(string);
                    Intent intent = new Intent();
                    rv1 rv1Var2 = obVar.f325028b;
                    if (rv1Var2 != null && (string2 = rv1Var2.getString(4)) != null) {
                        str2 = string2;
                    }
                    intent.putExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY", str2);
                    getActivity().setResult(1000, intent);
                    getActivity().finish();
                    tw4.u7.h(getContext(), getActivity().getResources().getString(R.string.e06));
                    return;
                }
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            pb pbVar = pb.f325059a;
            int size = ((ArrayList) pb.f325061c).size();
            oh5.g gVar = this.V;
            if (size > 0) {
                ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
            }
            uv1 uv1VarO = ((g32.u6) n1Var).O();
            this.Y = uv1VarO;
            this.f324930p1 = (yv4) uv1VarO.getCustom(9);
            uv1 uv1Var = this.Y;
            obVar.f325028b = uv1Var != null ? (rv1) uv1Var.getCustom(1) : null;
            uv1 uv1Var2 = this.Y;
            String string5 = uv1Var2 != null ? uv1Var2.getString(3) : null;
            if (string5 == null) {
                string5 = "";
            }
            this.f324938t1 = string5;
            E3();
            uv1 uv1Var3 = this.Y;
            this.X = uv1Var3 != null && uv1Var3.getInteger(5) == 1;
            String str3 = this.f324932q1;
            uv1 uv1Var4 = this.Y;
            if (!kotlin.jvm.internal.o.b(str3, uv1Var4 != null ? uv1Var4.getString(4) : null)) {
                uv1 uv1Var5 = this.Y;
                h4(uv1Var5 != null ? uv1Var5.getString(4) : null);
            }
            uv1 uv1Var6 = this.Y;
            this.f324949y0 = uv1Var6 != null ? uv1Var6.getString(4) : null;
            StringBuilder sb6 = new StringBuilder("qrcode url ");
            uv1 uv1Var7 = this.Y;
            sb6.append(uv1Var7 != null ? uv1Var7.getString(3) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", sb6.toString(), null);
            uv1 uv1Var8 = this.Y;
            ey1 ey1VarB = pbVar.b(uv1Var8 != null ? uv1Var8.getInteger(8) : 0);
            if (ey1VarB != null) {
                j4(ey1VarB);
                this.f324946x0 = ey1VarB.getInteger(0);
            }
            i4();
            ((TextView) ((oh5.n) gVar).getValue()).setOnClickListener(new t7(this));
        } else {
            tw4.u7.i(getActivity(), getActivity().getResources().getString(R.string.e1g), R.raw.icons_filled_close);
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar2 = (pp2.qa) mVarC;
        yc2.t2 t2Var = yc2.t2.f434543r;
        rv1 rv1Var3 = obVar.f325028b;
        pp2.qa.fb(qaVar2, t2Var, "", (rv1Var3 == null || (string3 = rv1Var3.getString(3)) == null) ? "" : string3, null, 8, null);
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.ic2;
import wq4.kr2;
import wq4.lk2;
import wq4.mj6;
import wq4.ms0;
import wq4.mw4;
import wq4.tz4;
import wq4.yd6;
import wq4.yw3;

/* loaded from: classes2.dex */
public final class t40 extends UIComponent implements b32.o1, pp2.q9 {

    /* renamed from: p1 */
    public static FinderJumpInfo f127835p1;

    /* renamed from: q1 */
    public static int f127836q1;

    /* renamed from: r1 */
    public static int f127837r1;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: J */
    public String f127838J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;
    public final boolean X;
    public final oh5.g Y;
    public boolean Z;

    /* renamed from: d */
    public String f127839d;

    /* renamed from: e */
    public ic2 f127840e;

    /* renamed from: f */
    public ProgressBar f127841f;

    /* renamed from: g */
    public View f127842g;

    /* renamed from: h */
    public TextView f127843h;

    /* renamed from: i */
    public TextView f127844i;

    /* renamed from: k6 */
    public FinderJumpInfo f127845k6;

    /* renamed from: l1 */
    public mj6 f127846l1;

    /* renamed from: m */
    public TextView f127847m;

    /* renamed from: n */
    public final HashMap f127848n;

    /* renamed from: o */
    public View f127849o;

    /* renamed from: p */
    public ImageView f127850p;

    /* renamed from: p0 */
    public String f127851p0;

    /* renamed from: q */
    public TextView f127852q;

    /* renamed from: r */
    public View f127853r;

    /* renamed from: s */
    public View f127854s;

    /* renamed from: t */
    public View f127855t;

    /* renamed from: u */
    public View f127856u;

    /* renamed from: v */
    public final oh5.g f127857v;

    /* renamed from: w */
    public final oh5.g f127858w;

    /* renamed from: x */
    public final oh5.g f127859x;

    /* renamed from: x0 */
    public final androidx.lifecycle.k0 f127860x0;

    /* renamed from: y */
    public final oh5.g f127861y;

    /* renamed from: y0 */
    public final androidx.lifecycle.k0 f127862y0;

    /* renamed from: z */
    public final oh5.g f127863z;

    static {
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, bVar.m0(), false, 2, null);
        f127837r1 = bVarT != null ? bVarT.D0().getInteger(6) : 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t40(AppCompatActivity activity) {
        FinderJumpInfo finderJumpInfoM311constructorimpl;
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127839d = "";
        this.f127848n = new HashMap();
        this.f127857v = oh5.h.a(new j40(this));
        this.f127858w = oh5.h.a(new i40(this));
        this.f127859x = oh5.h.a(new k40(this));
        this.f127861y = oh5.h.a(new r40(this));
        this.f127863z = oh5.h.a(new s40(this));
        this.A = oh5.h.a(new d20(this));
        this.B = oh5.h.a(new e20(this));
        this.C = oh5.h.a(new f20(this));
        this.I = "";
        this.f127838J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.sdk.platformtools.r4 r4Var = ((ap.i) mVarC).f8372f.f17276b;
        String strS = r4Var != null ? r4Var.s("kFinderSelfCreatorCenterUrlKey") : null;
        this.V = strS == null ? "" : strS;
        bv4.m mVarC2 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = ((ap.i) mVarC2).f8372f.f17276b;
        byte[] bArrJ = r4Var2 != null ? r4Var2.j("kFinderSelfCreatorCenterJumpInfoKey") : null;
        if (bArrJ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMMKVManager", "getSelfCreatorCenterJumpInfo: bytes is null", null);
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                FinderJumpInfo finderJumpInfoCreate = FinderJumpInfo.create();
                finderJumpInfoCreate.fromProtobuf(bArrJ);
                finderJumpInfoM311constructorimpl = Result.m311constructorimpl(finderJumpInfoCreate);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                finderJumpInfoM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(finderJumpInfoM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMMKVManager", "getSelfCreatorCenterJumpInfo: " + thM314exceptionOrNullimpl.getMessage(), null);
            }
            finderJumpInfo = Result.m317isFailureimpl(finderJumpInfoM311constructorimpl) ? null : finderJumpInfoM311constructorimpl;
        }
        this.f127845k6 = finderJumpInfo;
        this.X = ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.v().p()).intValue() > 0;
        this.Y = oh5.h.a(new s30(activity));
        this.f127851p0 = "";
        this.f127860x0 = new u30(this);
        this.f127862y0 = new v30(this);
    }

    public static final void B3(t40 t40Var) {
        t40Var.I3();
        ic2 ic2Var = t40Var.f127840e;
        mw4 mw4Var = ic2Var != null ? (mw4) ic2Var.getCustom(34) : null;
        Intent intent = new Intent();
        boolean z16 = false;
        if (mw4Var != null && mw4Var.getInteger(0) == 1) {
            z16 = true;
        }
        if (z16) {
            intent.putExtra("intent_can_show_histroy_switch", true);
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.assist.j0.Qd((com.tencent.mm.plugin.finder.assist.j0) mVarC, t40Var.getActivity(), null, null, 6, null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((fk2.f3) mVarC2).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 13L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
    }

    public static final void C3(t40 t40Var, boolean z16, com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var) throws JSONException {
        TextView textView;
        kr2 kr2Var;
        t40Var.getClass();
        StringBuilder sb6 = new StringBuilder("[SHOW NEW] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        Integer numValueOf = (j9Var == null || (kr2Var = j9Var.f99558b) == null) ? null : Integer.valueOf(kr2Var.f403372d);
        if (numValueOf != null && numValueOf.intValue() == 6) {
            textView = t40Var.f127844i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("finderCanPostNoContact");
                throw null;
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            textView = t40Var.f127847m;
            if (textView == null) {
                kotlin.jvm.internal.o.o("finderPostRedDot");
                throw null;
            }
        } else {
            textView = null;
        }
        if (z16) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLCamera");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLCamera");
            if (kr2VarG0 == null || raVarI0 == null) {
                return;
            }
            fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 1, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
            return;
        }
        TextView textView2 = t40Var.f127844i;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("finderCanPostNoContact");
            throw null;
        }
        textView2.setVisibility(8);
        TextView textView3 = t40Var.f127847m;
        if (textView3 != null) {
            textView3.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("finderPostRedDot");
            throw null;
        }
    }

    public final void D3() throws JSONException {
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreatorCenter");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("CreatorCenter");
        if (raVarI0 != null && kr2VarG0 != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context = getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(getContext(), this.F, this.D, 2L, 8L, (384 & 32) != 0 ? false : kr2VarG0 != null, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : np2.c.e(getContext()));
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("FinderPosterEntrance");
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("CreatorCenter");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E3(android.view.View r26, android.view.View r27) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.E3(android.view.View, android.view.View):void");
    }

    public final boolean F3() {
        com.tencent.mm.plugin.finder.storage.a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
        a30VarJc.getClass();
        List listI = ph5.c0.i(100, 200);
        lt4.i0 i0Var = gl.v3.B;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        lt4.i iVarD = gl.v3.H.i(1).d(gl.v3.G.r(listI));
        lt4.d0 d0VarG = gl.v3.B.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        ArrayList arrayList = (ArrayList) d0VarG.a().k(a30VarJc.f119331d, t32.t.class);
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            t32.t tVar = (t32.t) next;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "getConvCountByScene, index: " + i16 + ", nickname: " + tVar.f360518y1 + ", type: " + tVar.field_type, null);
            i16 = i17;
        }
        int size = arrayList.size();
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_TIME_INT_SYNC, 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "canShowWxPrivateMsgLayout, count: " + size, null);
        return size > 0 || iR > 0;
    }

    public final void G3() {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            View viewFindViewById = findViewById(R.id.g20);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = findViewById(R.id.imd);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = findViewById(R.id.hpq);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = findViewById(R.id.hpo);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "checkTeenMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void I3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.account.component.l lVar = (com.tencent.mm.plugin.finder.account.component.l) ((pp2.s4) d05.z.f207384a.a(activity).c(pp2.s4.class));
        k12.b.f285577e.l0("", "needResetClear");
        lVar.f96011q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.J3():void");
    }

    public final int K3() {
        if (w12.c.f388324a.a(null, 5)) {
            return 9;
        }
        if (this.T) {
            return 4;
        }
        return this.U ? 15 : 3;
    }

    public final String L3(kr2 kr2Var) throws JSONException {
        String str;
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.f127839d, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_systemMsgCount : 0;
        JSONObject jSONObject = new JSONObject();
        int i17 = kr2Var != null ? kr2Var.f403373e : 0 - i16;
        if (i17 < 0) {
            i17 = 0;
        }
        jSONObject.put("personalCnt", i17);
        jSONObject.put("finderteamCnt", i16);
        jSONObject.put("totalCnt", kr2Var != null ? kr2Var.f403373e : 0);
        String str2 = kr2Var != null ? kr2Var.f403374f : null;
        if (!(str2 == null || str2.length() == 0)) {
            if (kr2Var == null || (str = kr2Var.f403374f) == null) {
                str = "";
            }
            jSONObject.put("reddot_title", str);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }

    public final View M3() {
        return (View) this.B.getValue();
    }

    public final View N3() {
        return (View) this.C.getValue();
    }

    public final pp2.n7 O3() {
        return (pp2.n7) ((oh5.n) this.Y).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int P3() {
        /*
            r6 = this;
            wq4.ic2 r0 = r6.f127840e
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L43
            r3 = 20
            java.util.LinkedList r0 = r0.getList(r3)
            if (r0 == 0) goto L43
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r0.next()
            r4 = r3
            wq4.tz4 r4 = (wq4.tz4) r4
            r5 = 1
            com.tencent.mm.protobuf.f r4 = r4.getCustom(r5)
            com.tencent.mm.protocal.protobuf.FinderContact r4 = (com.tencent.mm.protocal.protobuf.FinderContact) r4
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getUsername()
            goto L2e
        L2d:
            r4 = r1
        L2e:
            java.lang.String r5 = r6.f127839d
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L12
            goto L38
        L37:
            r3 = r1
        L38:
            wq4.tz4 r3 = (wq4.tz4) r3
            if (r3 == 0) goto L43
            r0 = 35
            int r0 = r3.getInteger(r0)
            goto L44
        L43:
            r0 = r2
        L44:
            if (r0 != r2) goto L5e
            k12.b r0 = k12.b.f285577e
            java.lang.String r3 = r6.f127839d
            r4 = 0
            r5 = 2
            q12.b r0 = k12.a.T(r0, r3, r4, r5, r1)
            if (r0 == 0) goto L5d
            wq4.r14 r0 = r0.D0()
            r1 = 34
            int r0 = r0.getInteger(r1)
            goto L5e
        L5d:
            r0 = r2
        L5e:
            com.tencent.mm.plugin.finder.storage.a20 r1 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r3 = r1.K0()
            java.lang.Object r3 = r3.p()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 == r2) goto L7e
            o32.g r0 = r1.K0()
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.P3():int");
    }

    public final View Q3() {
        return (View) ((oh5.n) this.f127857v).getValue();
    }

    public final long R3() {
        if (((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("finder_wx_private_msg_entrance") != null) {
            return r0.f403373e;
        }
        return 0L;
    }

    public final View S3() {
        return (View) ((oh5.n) this.f127861y).getValue();
    }

    public final View T3() {
        return (View) ((oh5.n) this.f127863z).getValue();
    }

    public final void U3() {
        String wording;
        k12.b bVar = k12.b.f285577e;
        boolean z16 = false;
        q12.b bVarT = k12.a.T(bVar, this.f127839d, false, 2, null);
        FinderJumpInfo finderJumpInfo = bVarT != null ? (FinderJumpInfo) bVarT.D0().getCustom(46) : null;
        boolean zY = ah0.v.y(f127837r1, 1);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(getContext()));
        long j16 = s1VarB != null ? s1VarB.field_liveSwitchFlag : 0L;
        ((f12.a1) qaVar).getClass();
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zY2 = ah0.v.y((int) j16, 1);
        View viewFindViewById = findViewById(R.id.i_u);
        boolean zIe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie();
        bv4.m mVarC = bv4.n0.c(l00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int iW4 = l00.e.W4((l00.e) mVarC, getContext(), null, 2, null);
        q12.b bVarT2 = k12.a.T(bVar, this.f127839d, false, 2, null);
        boolean zF0 = bVarT2 != null ? bVarT2.F0() : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "initLiveIncomeCell FinderLive.entrance,xLab enable live:" + x52.nl.f420402a.d() + ", hasAccount:" + zIe + ", server flag:" + f127837r1 + ", server enable live:" + zY + " rewardGainEnable:" + zY2 + "\uff0c accountState:" + iW4, null);
        if (zIsTeenMode || zF0 || (zIe && (iW4 == 3 || iW4 == 6))) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initLiveRewardGainCell", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initLiveRewardGainCell", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initLiveRewardGainCell", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initLiveRewardGainCell", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (finderJumpInfo != null && (wording = finderJumpInfo.getWording()) != null) {
            if (wording.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            ((TextView) viewFindViewById.findViewById(R.id.i_w)).setText(finderJumpInfo.getWording());
        }
        viewFindViewById.setOnClickListener(new j20(this, finderJumpInfo));
        ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.M, getActivity(), new k20(this));
    }

    public final void V3(boolean z16) {
        boolean zO;
        mw4 mw4Var;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.D6).getValue()).p()).intValue() == 0) {
            return;
        }
        View viewQ3 = Q3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewQ3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z17 = false;
        viewQ3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewQ3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = (View) ((oh5.n) this.f127859x).getValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.g gVar = this.f127858w;
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initMergeView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, false);
        } else {
            ic2 ic2Var = this.f127840e;
            if (ic2Var != null && (mw4Var = (mw4) ic2Var.getCustom(34)) != null && mw4Var.getInteger(0) == 1) {
                z17 = true;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.valueOf(z17));
            zO = z17;
        }
        ((TextView) findViewById(R.id.t36)).setText(zO ? getContext().getResources().getString(R.string.ns3) : getContext().getResources().getString(R.string.lw1));
        View view3 = (View) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(view3, "<get-selfAggregationLayout>(...)");
        j42.o0.e(view3, "like_collect_recently_browse", 0, 29309, false, true, null, null, 106, null);
        ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new l20(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3() {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.W3():void");
    }

    public final void X3() {
        tz4 tz4Var;
        Object objM311constructorimpl;
        boolean z16;
        String string;
        boolean z17;
        yw3 lite_app_info;
        FinderJumpInfo finderJumpInfoCreate;
        byte[] protobuf;
        Object objM311constructorimpl2;
        LinkedList list;
        Object next;
        View viewFindViewById = findViewById(R.id.fwm);
        if (this.S) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "initPosterEntrance isUserLimit=true hide view", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ic2 ic2Var = this.f127840e;
        if (ic2Var == null || (list = ic2Var.getList(20)) == null) {
            tz4Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                FinderContact finderContact = (FinderContact) ((tz4) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, this.f127839d)) {
                    break;
                }
            }
            tz4Var = (tz4) next;
        }
        if (this.f127840e != null) {
            FinderJumpInfo finderJumpInfo = tz4Var != null ? (FinderJumpInfo) tz4Var.getCustom(56) : null;
            if (!(finderJumpInfo != null && finderJumpInfo.compareContent(this.f127845k6))) {
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                com.tencent.mm.sdk.platformtools.r4 r4Var = ((ap.i) mVarC).f8372f.f17276b;
                if (finderJumpInfo != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM311constructorimpl2 = Result.m311constructorimpl(finderJumpInfo.toProtobuf());
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
                    if (thM314exceptionOrNullimpl != null) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMMKVManager", "saveSelfCreatorCenterJumpInfo: " + thM314exceptionOrNullimpl.getMessage(), null);
                    }
                    if (Result.m317isFailureimpl(objM311constructorimpl2)) {
                        objM311constructorimpl2 = null;
                    }
                    byte[] bArr = (byte[]) objM311constructorimpl2;
                    if (bArr == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMMKVManager", "saveSelfCreatorCenterJumpInfo: bytes is null", null);
                    } else if (r4Var != null) {
                        r4Var.D("kFinderSelfCreatorCenterJumpInfoKey", bArr);
                    }
                } else if (r4Var != null) {
                    r4Var.R("kFinderSelfCreatorCenterJumpInfoKey");
                }
                this.f127845k6 = finderJumpInfo;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            FinderJumpInfo finderJumpInfo2 = this.f127845k6;
            if (finderJumpInfo2 == null || (protobuf = finderJumpInfo2.toProtobuf()) == null) {
                finderJumpInfoCreate = null;
            } else {
                finderJumpInfoCreate = FinderJumpInfo.create();
                finderJumpInfoCreate.fromProtobuf(protobuf);
            }
            objM311constructorimpl = Result.m311constructorimpl(finderJumpInfoCreate);
        } catch (Throwable th7) {
            Result.Companion companion4 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl2 != null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.SelfUIC", "copy creatorCenterJumpInfo error:" + thM314exceptionOrNullimpl2.getMessage(), null);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        FinderJumpInfo finderJumpInfo3 = (FinderJumpInfo) objM311constructorimpl;
        String string2 = (finderJumpInfo3 == null || (lite_app_info = finderJumpInfo3.getLite_app_info()) == null) ? null : lite_app_info.getString(0);
        if (string2 == null || string2.length() == 0) {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            oh5.g gVar = com.tencent.mm.plugin.finder.storage.a20.f119152o3;
            if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 2) {
                string = "https://channels.weixin.qq.com/mobile/creator_center.html";
                z16 = true;
            } else {
                z16 = true;
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1) {
                    string = "https://channels.weixin.qq.com/mobile-support/pages/creator/center";
                } else {
                    if (tz4Var == null || (string = tz4Var.getString(8)) == null) {
                        string = this.V;
                    }
                    kotlin.jvm.internal.o.d(string);
                }
            }
            if (string.length() > 0 ? z16 : false) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "initPosterEntrance use h5", null);
                if (!kotlin.jvm.internal.o.b(this.V, string)) {
                    bv4.m mVarC2 = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    bp.a aVar = ((ap.i) mVarC2).f8372f;
                    aVar.getClass();
                    boolean zK = wk5.n0.K(string);
                    com.tencent.mm.sdk.platformtools.r4 r4Var2 = aVar.f17276b;
                    if (zK) {
                        if (r4Var2 != null) {
                            r4Var2.R("kFinderSelfCreatorCenterUrlKey");
                        }
                    } else if (r4Var2 != null) {
                        r4Var2.A("kFinderSelfCreatorCenterUrlKey", string);
                    }
                    this.V = string;
                }
                viewFindViewById.setOnClickListener(new s20(this, string));
                z17 = z16;
            } else {
                z17 = false;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "initPosterEntrance use liteApp", null);
            viewFindViewById.setOnClickListener(new r20(finderJumpInfo3, this));
            z17 = true;
        }
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.SelfUIC", "initPosterEntrance view gone", null);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        fk2.x1 x1Var = fk2.x1.f230685a;
        kotlin.jvm.internal.o.d(viewFindViewById);
        fk2.x1.l(x1Var, viewFindViewById, "creator_center", 0, 0, null, null, 60, null);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initPosterEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c4();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0a46  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Y3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.Y3():boolean");
    }

    public final String a(String str) {
        return j42.q0.d(str, 1, findViewById(R.id.cmi).getVisibility() == 0, ((TextView) findViewById(R.id.cmm)).getText().toString());
    }

    public final void a4(boolean z16) throws JSONException {
        boolean zO;
        mw4 mw4Var;
        Integer num;
        boolean zY3;
        int i16;
        Integer num2;
        String string;
        LinkedList list;
        LinkedList list2;
        mw4 mw4Var2;
        String strE = np2.c.e(getContext());
        this.f127839d = strE;
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, strE, false, 2, null);
        this.S = bVarT != null ? bVarT.E0() : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "myFinderUser " + this.f127839d, null);
        W3();
        U3();
        X3();
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).addTextOptionMenu(0, getContext().getResources().getString(R.string.mat), new l40(this));
        TextView textView = (TextView) findViewById(R.id.rax);
        if (textView != null) {
            textView.setText(getContext().getResources().getString(R.string.ed8));
        }
        View viewFindViewById = findViewById(R.id.hpq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setSettingStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setSettingStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, false);
        } else {
            ic2 ic2Var = this.f127840e;
            zO = (ic2Var == null || (mw4Var = (mw4) ic2Var.getCustom(34)) == null || mw4Var.getInteger(0) != 1) ? false : true;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.valueOf(zO));
        }
        if (zO) {
            View viewQ3 = Q3();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewQ3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initHistoryView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewQ3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewQ3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initHistoryView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewQ32 = Q3();
            kotlin.jvm.internal.o.f(viewQ32, "<get-selfHistoryLayout>(...)");
            j42.o0.e(viewQ32, "recently_browse", 0, 29309, false, true, null, null, 106, null);
            Q3().setOnClickListener(new i20(this));
        } else {
            View viewQ33 = Q3();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewQ33, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initHistoryView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewQ33.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewQ33, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "initHistoryView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        V3(z16);
        h4();
        j4();
        i4();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.account.component.c cVar = (com.tencent.mm.plugin.finder.account.component.c) ((pp2.r4) zVar.a(activity).c(pp2.r4.class));
        q12.b bVarT2 = k12.a.T(bVar, np2.c.e(cVar.getContext()), false, 2, null);
        boolean zE0 = bVarT2 != null ? bVarT2.E0() : false;
        View viewFindViewById2 = cVar.findViewById(R.id.e7o);
        if (viewFindViewById2 != null) {
            int i17 = zE0 ? 0 : 8;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(i17));
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/account/component/FinderAccCompleteTipsUIC", "initAccCompleteTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/account/component/FinderAccCompleteTipsUIC", "initAccCompleteTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new com.tencent.mm.plugin.finder.account.component.a(cVar));
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        c00 c00Var = (c00) zVar.a(activity2).a(c00.class);
        ic2 ic2Var2 = this.f127840e;
        int integer = (ic2Var2 == null || (mw4Var2 = (mw4) ic2Var2.getCustom(34)) == null) ? 0 : mw4Var2.getInteger(1);
        c00Var.getClass();
        vc5.g.c(d05.o.TAG, "fromResume " + z16 + " svrSwitch " + integer);
        if (z16) {
            integer = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_CONTINUE_WATCH_INT_SYNC, 0);
        } else {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_CONTINUE_WATCH_INT_SYNC, Integer.valueOf(integer));
        }
        c00Var.f125922o = integer;
        if (integer == 0) {
            ArrayList arrayList5 = c00Var.f125917g;
            if (!arrayList5.isEmpty()) {
                arrayList5.clear();
                WxRecyclerAdapter wxRecyclerAdapter = c00Var.f125918h;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("continueWatchAdapter");
                    throw null;
                }
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        if (c00Var.f125922o == 1 && (!c00Var.f125923p || z16)) {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.C6).getValue()).p()).booleanValue() && !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                c00Var.f125923p = true;
                Activity context2 = c00Var.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ma5.g gVarJ = new g32.j0(((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3().getInteger(5), null).j();
                gVarJ.I(c00Var.getActivity());
                ah0.v.S(gVarJ, new wz(c00Var));
            }
        }
        c00Var.B3();
        View viewFindViewById3 = findViewById(R.id.gx2);
        View viewFindViewById4 = findViewById(R.id.kc1);
        ic2 ic2Var3 = this.f127840e;
        if ((ic2Var3 == null || (list2 = ic2Var3.getList(23)) == null || !(list2.isEmpty() ^ true)) ? false : true) {
            kotlin.jvm.internal.o.d(viewFindViewById3);
            kotlin.jvm.internal.o.d(viewFindViewById4);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = (ImageView) findViewById(R.id.e_f);
            TextView textView2 = (TextView) findViewById(R.id.fuu);
            TextView textView3 = (TextView) findViewById(R.id.g29);
            View viewM3 = M3();
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewM3, arrayList8.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewM3.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewM3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view = this.f127842g;
            if (view == null) {
                kotlin.jvm.internal.o.o("finderPosBtn");
                throw null;
            }
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view, arrayList9.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            e4(false);
            View viewFindViewById5 = findViewById(R.id.fwm);
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            num = 0;
            ie0.a.d(viewFindViewById5, arrayList10.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN3 = N3();
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(viewN3, arrayList11.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById6 = findViewById(R.id.e7x);
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(viewFindViewById6, arrayList12.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById7 = findViewById(R.id.l05);
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(viewFindViewById7, arrayList13.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById8 = findViewById(R.id.i_u);
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(viewFindViewById8, arrayList14.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((com.tencent.mm.plugin.finder.extension.reddot.b1) ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().U()).d(np2.c.e(getActivity()), pp2.y7.f329635q);
            ic2 ic2Var4 = this.f127840e;
            yd6 yd6Var = (ic2Var4 == null || (list = ic2Var4.getList(23)) == null) ? null : (yd6) ph5.n0.X(list);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            if (yd6Var == null || (string = yd6Var.getString(1)) == null) {
                string = "";
            }
            oe2.w wVar = new oe2.w(string, com.tencent.mm.plugin.finder.storage.f40.V);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity activity3 = getActivity();
            String string2 = yd6Var != null ? yd6Var.getString(0) : null;
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity3, string2));
            com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
            textView3.setVisibility(0);
            textView3.setText(getResources().getString(R.string.f3j));
            int integer2 = yd6Var != null ? yd6Var.getInteger(2) : 0;
            if (integer2 > 0) {
                TextView textView4 = (TextView) findViewById(R.id.egm);
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    textView4.setText(getActivity().getResources().getString(R.string.cue, String.valueOf(integer2)));
                }
            } else {
                View viewFindViewById9 = findViewById(R.id.egm);
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(viewFindViewById9, arrayList15.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById9.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "needCompleteAccountUi", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById10 = findViewById(R.id.e7m);
            viewFindViewById10.setOnClickListener(new t30(yd6Var, this));
            fk2.x1.l(fk2.x1.f230685a, viewFindViewById10, "open_complete_function", 0, 0, null, null, 60, null);
            zY3 = false;
        } else {
            num = 0;
            zY3 = Y3();
        }
        com.tencent.mm.plugin.finder.storage.a20 a20Var2 = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        oh5.g gVar = com.tencent.mm.plugin.finder.storage.a20.H9;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        if (((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue()) {
            com.tencent.mm.plugin.finder.assist.p8 p8Var = com.tencent.mm.plugin.finder.assist.p8.f96987a;
            Activity context3 = getContext();
            e40 e40Var = new e40(this);
            kotlin.jvm.internal.o.g(context3, "context");
            String strE2 = np2.c.e(context3);
            ma5.g gVarJ2 = new g32.q3(strE2, 13).j();
            gVarJ2.m((MMActivity) context3);
            gVarJ2.K(new com.tencent.mm.plugin.finder.assist.l8(strE2, e40Var, null));
            mj6 mj6VarA = p8Var.a(strE2);
            this.f127846l1 = mj6VarA;
            if (mj6VarA != null) {
                l4(mj6VarA);
            }
        }
        ic2 ic2Var5 = this.f127840e;
        if (ic2Var5 != null) {
            View viewFindViewById11 = findViewById(R.id.hpk);
            View viewFindViewById12 = findViewById(R.id.hpi);
            i16 = 8;
            if (ic2Var5.getInteger(8) > 0) {
                TextView textView5 = (TextView) findViewById(R.id.i1l);
                if (textView5 != null) {
                    textView5.setText(com.tencent.mm.plugin.finder.assist.w2.h(ic2Var5.getInteger(8)));
                    textView5.setVisibility(0);
                }
            } else {
                ((TextView) findViewById(R.id.i1l)).setVisibility(8);
            }
            if (ic2Var5.getInteger(9) > 0) {
                TextView textView6 = (TextView) findViewById(R.id.dub);
                if (textView6 != null) {
                    textView6.setText(com.tencent.mm.plugin.finder.assist.w2.h(ic2Var5.getInteger(9)));
                    textView6.setVisibility(0);
                }
                d4(true);
            } else {
                ((TextView) findViewById(R.id.dub)).setVisibility(8);
                d4(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "likeCount = " + ic2Var5.getInteger(8) + ",favCount = " + ic2Var5.getInteger(9) + "\uff0cpurchased_total_count=" + ic2Var5.getInteger(12), null);
            viewFindViewById11.setTag(R.id.e61, Integer.valueOf(ic2Var5.getInteger(8)));
            viewFindViewById12.setTag(R.id.e7i, Integer.valueOf(ic2Var5.getInteger(9)));
        } else {
            i16 = 8;
        }
        ic2 ic2Var6 = this.f127840e;
        int integer3 = ic2Var6 != null ? ic2Var6.getInteger(12) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_LIVE_TOTAL_COUNT_INT, 0);
        ic2 ic2Var7 = this.f127840e;
        int integer4 = ic2Var7 != null ? ic2Var7.getInteger(29) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_MEMBER_TOTAL_COUNT_INT, 0);
        ic2 ic2Var8 = this.f127840e;
        int integer5 = ic2Var8 != null ? ic2Var8.getInteger(33) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_COURSE_TOTAL_COUNT_INT, 0);
        ic2 ic2Var9 = this.f127840e;
        int integer6 = ic2Var9 != null ? ic2Var9.getInteger(35) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_COLLECTION_TOTAL_COUNT_INT, 0);
        ic2 ic2Var10 = this.f127840e;
        int integer7 = ic2Var10 != null ? ic2Var10.getInteger(36) : f127836q1;
        ic2 ic2Var11 = this.f127840e;
        if (ic2Var11 != null) {
            f127836q1 = ic2Var11.getInteger(36);
            f127835p1 = (FinderJumpInfo) ic2Var11.getCustom(37);
        }
        if (integer3 > 0 || integer4 > 0 || integer5 > 0 || integer6 > 0 || integer7 > 0) {
            View viewFindViewById13 = findViewById(R.id.hpo);
            ArrayList arrayList16 = new ArrayList();
            num2 = num;
            arrayList16.add(num2);
            Collections.reverse(arrayList16);
            ie0.a.d(viewFindViewById13, arrayList16.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById13.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(viewFindViewById13, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById14 = findViewById(R.id.hpo);
            ArrayList arrayList17 = new ArrayList();
            arrayList17.add(Integer.valueOf(i16));
            Collections.reverse(arrayList17);
            ie0.a.d(viewFindViewById14, arrayList17.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById14.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(viewFindViewById14, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            num2 = num;
        }
        TextView textView7 = this.f127843h;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("finderPostNewFeed");
            throw null;
        }
        com.tencent.mm.ui.oj.o0(textView7.getPaint(), 0.8f);
        TextView textView8 = this.f127852q;
        com.tencent.mm.ui.oj.o0(textView8 != null ? textView8.getPaint() : null, 0.8f);
        View viewFindViewById15 = findViewById(R.id.g20);
        ArrayList arrayList18 = new ArrayList();
        arrayList18.add(num2);
        Collections.reverse(arrayList18);
        ie0.a.d(viewFindViewById15, arrayList18.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById15.setVisibility(((Integer) arrayList18.get(0)).intValue());
        ie0.a.f(viewFindViewById15, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (getIntent().getBooleanExtra("key_from_sns_post", false)) {
            View view2 = this.f127842g;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("finderPosBtn");
                throw null;
            }
            view2.post(new f40(view2));
            getIntent().removeExtra("key_from_sns_post");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[checkAutoShowPost] autoShow" + this.Z, null);
        bv4.m mVarC = bv4.n0.c(l00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int iW4 = l00.e.W4((l00.e) mVarC, getContext(), null, 2, null);
        if (this.Z && (iW4 == 3 || iW4 == 6)) {
            J3();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[checkAutoShowPost] has autoShow post bottom sheet ,set false", null);
            this.Z = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[checkAutoShowPost] not autoShow", null);
        }
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(getContext()));
        wq4.mj mjVarA = s1VarB != null ? b32.d.a(s1VarB, true) : null;
        View viewFindViewById16 = findViewById(R.id.aki);
        if (viewFindViewById16 != null) {
            int i18 = (mjVarA == null || !zY3) ? i16 : 0;
            ArrayList arrayList19 = new ArrayList();
            arrayList19.add(Integer.valueOf(i18));
            Collections.reverse(arrayList19);
            ie0.a.d(viewFindViewById16, arrayList19.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById16.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(viewFindViewById16, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "refreshSelf", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s65.a1.h(viewFindViewById16, new g40(this));
            viewFindViewById16.setOnClickListener(new h40(this, mjVarA));
        }
        G3();
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.T.getValue();
        if (j9Var != null) {
            f4(j9Var.f99557a, j9Var.f99560d);
        }
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var2 = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.f99860h.getValue();
        if (j9Var2 != null) {
            g4(j9Var2.f99557a, j9Var2.f99560d);
        }
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var3 = (com.tencent.mm.plugin.finder.extension.reddot.j9) com.tencent.mm.plugin.finder.extension.reddot.k9.f99862i.getValue();
        if (j9Var3 != null) {
            m4(j9Var3.f99557a);
        }
    }

    public final void b4() {
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(getActivity(), this.F, this.D, 1L, 1L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((fk2.f3) mVarC2).qc(getActivity(), this.F, this.D, 1L, 10L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        ((fk2.f3) mVarC3).qc(getActivity(), this.F, this.D, 1L, 2L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : this.f127840e != null ? r2.getInteger(8) : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        bv4.m mVarC4 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        ((fk2.f3) mVarC4).qc(getActivity(), this.F, this.D, 1L, 3L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : this.f127840e != null ? r2.getInteger(9) : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("WxMessageEntry");
        kr2 kr2VarG02 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("WxMessageEntryRight");
        bv4.m mVarC5 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
        ((fk2.f3) mVarC5).qc(getActivity(), this.F, this.D, 1L, 4L, (384 & 32) != 0 ? false : (kr2VarG0 == null && kr2VarG02 == null) ? false : true, (384 & 64) != 0 ? 0L : kr2VarG0 != null ? kr2VarG0.f403373e : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "finder_private_msg_entrance", this.f127839d, false, false, 12, null);
        kr2 kr2VarP0 = raVarR != null ? raVarR.P0("finder_private_msg_entrance") : null;
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).qc(getActivity(), this.F, this.D, 1L, 6L, kr2VarP0 != null, kr2VarP0 != null ? kr2VarP0.f403373e : 0, L3(kr2VarP0), np2.c.e(getContext()));
        long jR3 = R3();
        bv4.m mVarC6 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
        ((fk2.f3) mVarC6).qc(getActivity(), this.F, this.D, 1L, 7L, (384 & 32) != 0 ? false : jR3 > 0, (384 & 64) != 0 ? 0L : jR3, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        kr2 kr2VarG03 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreatorCenter");
        bv4.m mVarC7 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
        ((fk2.f3) mVarC7).qc(getActivity(), this.F, this.D, 1L, 8L, (384 & 32) != 0 ? false : kr2VarG03 != null, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        View viewFindViewById = findViewById(R.id.i_u);
        if ((viewFindViewById.getVisibility() == 0 ? viewFindViewById : null) != null) {
            bv4.m mVarC8 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC8, "getService(...)");
            ((fk2.f3) mVarC8).qc(getActivity(), this.F, false, 1L, 9L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        }
    }

    public final void c4() {
        String string;
        String strE = np2.c.e(getContext());
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.f127839d, false, 2, null);
        if (bVarT == null || (string = bVarT.D0().getString(24)) == null) {
            string = "";
        }
        TextView textView = (TextView) findViewById(R.id.cmm);
        View viewFindViewById = findViewById(R.id.cmn);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreatorCenter");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "setCreatorCenterHint defaultUsername:" + strE + " hint:" + string + " showInfo:" + kr2VarG0, null);
        if (kr2VarG0 != null || com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return;
        }
        textView.setText(string);
        textView.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setCreatorCenterHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setCreatorCenterHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void d4(boolean z16) {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        ((o32.h) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119038g8).getValue()).getClass();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FAV_TIPS_BOOLEAN_SYNC;
        boolean zO = r2VarD.o(y2Var, true);
        if (((Number) a20Var.O().p()).intValue() == 1) {
            if (z16 && zO) {
                ((TextView) findViewById(R.id.duc)).setVisibility(0);
                View viewFindViewById = findViewById(R.id.dud);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setFavTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setFavTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ((TextView) findViewById(R.id.duc)).setVisibility(8);
            View viewFindViewById2 = findViewById(R.id.dud);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setFavTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setFavTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rg0.j1.u().d().x(y2Var, Boolean.FALSE);
        }
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "cmdId " + cmdItem.getInteger(0), null);
        if (cmdItem.getInteger(0) == 111) {
            a4(false);
        }
    }

    public final void e4(boolean z16) {
        boolean z17 = ((Number) x52.nl.I4.p()).intValue() != 1 && com.tencent.mm.ui.oj.A();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "setLivePostBtnVisible is pad:" + z17 + ",visible:" + z16, null);
        if (!z16 || z17) {
            View view = this.f127856u;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.f127849o;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view3 = this.f127849o;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.f127856u;
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "setLivePostBtnVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view5 = this.f127849o;
        if (view5 != null) {
            AppCompatActivity context = getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view5, "start_live");
            aVar.ae(view5, 40, 25496);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr[1] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            aVar.Xd(view5, ph5.c1.j(lVarArr));
        }
    }

    public final void f4(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[showAccountBannedRedDot] isShow=" + z16 + ' ' + str, null);
        if (!kotlin.jvm.internal.o.b(str, this.f127839d)) {
            if (this.f127839d.length() > 0) {
                View viewFindViewById = findViewById(R.id.ktv);
                if (viewFindViewById == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showAccountBannedRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showAccountBannedRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View viewFindViewById2 = findViewById(R.id.ktv);
        if (viewFindViewById2 == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showAccountBannedRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showAccountBannedRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void g4(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[showMemberPersonalAuthorProfileRedDot] isShow=" + z16 + ' ' + str, null);
        if (!kotlin.jvm.internal.o.b(str, this.f127839d)) {
            if (this.f127839d.length() > 0) {
                View viewFindViewById = findViewById(R.id.q9n);
                if (viewFindViewById == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showPersonalAuthorProfileRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showPersonalAuthorProfileRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View viewFindViewById2 = findViewById(R.id.q9n);
        if (viewFindViewById2 == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showPersonalAuthorProfileRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "showPersonalAuthorProfileRedDot", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b8x;
    }

    public final void h4() {
        kr2 kr2VarB0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().b0("FinderSwitchAccount", this.f127839d);
        View view = this.f127855t;
        if (view == null) {
            return;
        }
        int i16 = kr2VarB0 != null ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateAccountSwitchRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateAccountSwitchRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void i4() throws JSONException {
        oh5.g gVar = this.A;
        View view = (View) ((oh5.n) gVar).getValue();
        TextView textView = (TextView) ((View) ((oh5.n) gVar).getValue()).findViewById(R.id.qci);
        TextView textView2 = (TextView) ((View) ((oh5.n) gVar).getValue()).findViewById(R.id.qch);
        int[] iArrA = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.a(np2.c.e(getContext()));
        int i16 = iArrA[4];
        int i17 = iArrA[5];
        int i18 = iArrA[6];
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "AuthorProfileMemberNotify", this.f127839d, false, false, 12, null);
        kr2 kr2VarP0 = raVarR != null ? raVarR.P0("AuthorProfileMemberNotify") : null;
        int i19 = kr2VarP0 != null ? kr2VarP0.f403373e : 0;
        int i26 = kr2VarP0 != null ? kr2VarP0.f403372d : 0;
        kr2 kr2Var = kr2VarP0;
        q40 q40Var = new q40(raVarR, kr2VarP0, this, i19, i18, i17, i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[updateFinderMemberMentionRedDot] memberTotalCount=" + i19 + " memberShowType=" + i26 + " hasReportMemberMsg=" + this.H, null);
        if (!this.H) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("vipCnt", i18);
            jSONObject.put("commentCnt", i17);
            jSONObject.put("likeCnt", i16);
            jSONObject.put("totalCnt", i19);
            if (raVarR != null && kr2Var != null) {
                fk2.q2 q2Var = fk2.q2.f230565a;
                AppCompatActivity context = getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                fk2.q2.i(q2Var, "4", raVarR, kr2Var, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            }
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            AppCompatActivity activity = getActivity();
            long j16 = this.F;
            boolean z16 = this.D;
            boolean z17 = i19 > 0;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            f3Var.qc(activity, j16, z16, 1L, 12L, z17, i19, wk5.i0.r(string, ",", ";", false), this.f127839d);
            this.H = true;
        }
        view.setOnClickListener(q40Var);
        if (i19 > 0) {
            textView2.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i19));
            textView.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i19));
            textView.setTextSize(0, is4.a.f(getActivity(), R.dimen.ad3) * is4.a.m(getActivity()));
            view.setTag(R.id.e76, Integer.valueOf(i19));
            return;
        }
        if (i19 == 0 && i26 == 1) {
            textView.setVisibility(8);
            textView2.setVisibility(0);
            view.setTag(R.id.e76, 0);
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            view.setTag(R.id.e76, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [com.tencent.mm.plugin.finder.viewmodel.component.jz] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [wq4.al2] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v7, types: [fk2.f3] */
    public final void j4() throws JSONException {
        Class cls;
        String str;
        Class cls2;
        int i16;
        Object[] objArr;
        char c16;
        int i17;
        int i18;
        String str2;
        int i19;
        String str3;
        int i26;
        Object[] objArr2;
        int i27;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "AuthorProfileNotify", this.f127839d, false, false, 12, null);
        View viewM3 = M3();
        TextView textView = (TextView) viewM3.findViewById(R.id.qci);
        TextView textView2 = (TextView) viewM3.findViewById(R.id.qch);
        TextView textView3 = (TextView) viewM3.findViewById(R.id.qcj);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        textView3.setVisibility(8);
        fk2.q2 q2Var = fk2.q2.f230565a;
        if (raVarR != null) {
            kr2 kr2VarP0 = raVarR.P0("AuthorProfileNotify");
            int i28 = kr2VarP0 != null ? kr2VarP0.f403373e : 0;
            int i29 = kr2VarP0 != null ? kr2VarP0.f403372d : 0;
            cls = dz0.w6.class;
            if (i28 <= 0) {
                str = "context";
                cls2 = jz.class;
                i19 = R.id.e76;
                i16 = 1;
                objArr = null;
                c16 = 2;
            } else if (i29 == 2) {
                textView2.setVisibility(8);
                textView.setVisibility(0);
                textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i28));
                textView.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i28));
                textView.setTextSize(0, is4.a.f(getActivity(), R.dimen.ad3) * is4.a.m(getActivity()));
                lk2 lk2Var = raVarR.field_ctrInfo;
                if (lk2Var == null || (str3 = lk2Var.f404138h) == null) {
                    str3 = "";
                }
                if (kotlin.jvm.internal.o.b(str3, this.f127838J)) {
                    c16 = 2;
                    str = "context";
                    cls2 = jz.class;
                    i26 = R.id.e76;
                    objArr2 = null;
                    i27 = 1;
                } else {
                    this.f127838J = str3;
                    i27 = 1;
                    int i36 = ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z().p()).intValue() == 1 ? 0 : 2;
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    AppCompatActivity context = getActivity();
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                    fk2.f3.ob(f3Var, "4", 1, 1, 5, i36, i28, null, null, 0L, jzVar != null ? jzVar.J3() : null, 0, 0, 3520, null);
                    if (kr2VarP0 != null) {
                        AppCompatActivity context2 = getActivity();
                        kotlin.jvm.internal.o.g(context2, "context");
                        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
                        al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
                        i26 = R.id.e76;
                        objArr2 = null;
                        c16 = 2;
                        str = "context";
                        cls2 = jz.class;
                        fk2.q2.i(q2Var, "4", raVarR, kr2VarP0, 1, al2VarJ3, 0, null, 0, 0, 480, null);
                    } else {
                        c16 = 2;
                        str = "context";
                        cls2 = jz.class;
                        i26 = R.id.e76;
                        objArr2 = null;
                    }
                }
                viewM3.setTag(i26, Integer.valueOf(i28));
                objArr = objArr2;
                i16 = i27;
            } else {
                c16 = 2;
                str = "context";
                cls2 = jz.class;
                i19 = R.id.e76;
                i16 = 1;
                objArr = null;
            }
            textView.setVisibility(8);
            textView2.setVisibility(0);
            viewM3.setTag(i19, 0);
        } else {
            cls = dz0.w6.class;
            str = "context";
            cls2 = jz.class;
            i16 = 1;
            objArr = null;
            c16 = 2;
            textView.setVisibility(8);
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            viewM3.setTag(R.id.e76, 0);
        }
        if (oc0.f120146a.l() == i16) {
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarR2 = pp2.c9.r(((dz0.w6) bv4.n0.c(cls)).ke(), "FinderMessageEntryRight", this.f127839d, false, false, 12, null);
            kr2 kr2VarB0 = ((dz0.w6) bv4.n0.c(cls)).ke().b0("FinderMessageEntryRight", this.f127839d);
            ?? sb6 = new StringBuilder("[FinderMessageEntryRight] msgRightShowInfo=");
            sb6.append(kr2VarB0 != null ? kr2VarB0.f403374f : objArr);
            sb6.append(" tipsId=");
            sb6.append(raVarR2 != null ? raVarR2.field_tipsId : objArr);
            sb6.append(",hasExposeFinderMentionRightMsgTips=");
            sb6.append(this.K);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), objArr);
            ?? r102 = kr2VarB0 != null ? kr2VarB0.f403374f : objArr;
            if (((r102 == 0 || r102.length() == 0) ? i16 : 0) != 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                bv4.m mVarC2 = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                textView3.setText(pp2.w5.L2((pp2.w5) mVarC2, (kr2VarB0 == null || (str2 = kr2VarB0.f403374f) == null) ? "" : str2, (int) textView3.getTextSize(), false, 4, null));
                if (raVarR2 != null && kr2VarB0 != null) {
                    String str4 = raVarR2.field_tipsId;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (!kotlin.jvm.internal.o.b(str4, this.K)) {
                        this.K = str4;
                        AppCompatActivity activity = getActivity();
                        kotlin.jvm.internal.o.g(activity, str);
                        ?? r103 = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(activity).a(cls2) : objArr;
                        fk2.q2.i(q2Var, "4", raVarR2, kr2VarB0, 1, r103 != 0 ? r103.J3() : objArr, 0, null, 0, 0, 480, null);
                        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
                            i17 = i16;
                        } else {
                            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            i17 = 0;
                        }
                        if (i17 != 0 || vs4.c.a()) {
                            i18 = i16;
                        } else {
                            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            i18 = 0;
                        }
                        if (i18 != 0) {
                            com.tencent.mm.sdk.platformtools.m2.o("Finder.SelfUIC", "report FinderMessageEntryRight expose uid=" + raVarR2.field_tips_uuid, new Object[0]);
                        }
                    }
                }
            }
        }
        if (this.G) {
            return;
        }
        int[] iArrA = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.a(np2.c.e(getContext()));
        int i37 = iArrA[0];
        int i38 = iArrA[i16];
        int i39 = iArrA[c16];
        int i46 = iArrA[3];
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "redDot check likeCount :" + i37 + " commentCount " + i38 + " followCount " + i39 + ' ', objArr);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("followCnt", i39);
        jSONObject.put("commentCnt", i38);
        jSONObject.put("likeCnt", i37);
        jSONObject.put("totalCnt", i46);
        ?? r76 = (fk2.f3) bv4.n0.c(fk2.f3.class);
        AppCompatActivity activity2 = getActivity();
        long j16 = this.F;
        boolean z16 = this.D;
        ?? r16 = i46 > 0 ? i16 : 0;
        long j17 = i46;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        r76.qc(activity2, j16, z16, 1L, 5L, r16, j17, wk5.i0.r(string, ",", ";", false), np2.c.e(getContext()));
        this.G = true;
    }

    public final void k4() throws JSONException {
        String str;
        lk2 lk2Var;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "finder_private_msg_entrance", this.f127839d, false, false, 12, null);
        kr2 kr2VarP0 = raVarR != null ? raVarR.P0("finder_private_msg_entrance") : null;
        TextView textView = (TextView) N3().findViewById(R.id.qci);
        View viewFindViewById = N3().findViewById(R.id.qch);
        int i16 = kr2VarP0 != null ? kr2VarP0.f403373e : 0;
        int i17 = kr2VarP0 != null ? kr2VarP0.f403372d : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[updateFinderMsgRedDot] " + kr2VarP0, null);
        if (i16 > 0 && i17 == 2) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(0);
            textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i16));
            textView.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i16));
            textView.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
            if (raVarR == null || (lk2Var = raVarR.field_ctrInfo) == null || (str = lk2Var.f404138h) == null) {
                str = "";
            }
            if (!kotlin.jvm.internal.o.b(str, this.I) && kr2VarP0 != null) {
                this.I = str;
                fk2.q2 q2Var = fk2.q2.f230565a;
                AppCompatActivity context = getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                fk2.q2.i(q2Var, "4", raVarR, kr2VarP0, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            }
        } else if (i17 == 1) {
            textView.setVisibility(8);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setVisibility(8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updateFinderMsgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView.getVisibility() == 0 || viewFindViewById.getVisibility() == 0) {
            View viewN3 = N3();
            if (viewN3 != null) {
                viewN3.setTag(R.id.e76, Integer.valueOf(kr2VarP0 != null ? kr2VarP0.f403373e : 0));
                return;
            }
            return;
        }
        View viewN32 = N3();
        if (viewN32 != null) {
            viewN32.setTag(R.id.e76, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l4(wq4.mj6 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.l4(wq4.mj6):void");
    }

    public final void m4(boolean z16) {
        String str;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarR = pp2.c9.r(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "PersonalCenterPurchasedContentEntry", this.f127839d, false, false, 12, null);
        kr2 kr2VarP0 = raVarR != null ? raVarR.P0("PersonalCenterPurchasedContentEntry") : null;
        View viewFindViewById = findViewById(R.id.qfl);
        TextView textView = (TextView) findViewById(R.id.qfm);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[updatePurchasedContentEntryRedDot] " + kr2VarP0, null);
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updatePurchasedContentEntryRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updatePurchasedContentEntryRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(8);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updatePurchasedContentEntryRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC", "updatePurchasedContentEntryRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(0);
        if (kr2VarP0 == null || (str = kr2VarP0.f403374f) == null) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        boolean z17 = false;
        int intExtra = intent != null ? intent.getIntExtra("INNER_ITEM_COUNT", 0) : 0;
        boolean z18 = true;
        if (i16 != 1) {
            if (i16 == 2) {
                ic2 ic2Var = this.f127840e;
                if (ic2Var == null || ic2Var.getInteger(8) != intExtra) {
                    z16 = true;
                    z18 = false;
                }
            } else if (i16 != 3) {
                if (i16 == 31121) {
                    z16 = true;
                }
                z17 = z16;
            } else {
                V3(true);
            }
            z16 = true;
            z18 = false;
            z17 = z16;
        } else {
            ic2 ic2Var2 = this.f127840e;
            z16 = ic2Var2 != null && ic2Var2.getInteger(9) == intExtra;
            z18 = false;
            z17 = true;
        }
        if (z16 && z17 && !z18) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "ifFavCountEquals = " + z16 + ",ifLikeCountEquals = " + z17 + ", isAccComplete=" + z18, null);
        d05.e.launchUI$default(this, null, null, new c20(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x059b  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r40) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(101, this);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(111, this);
        int i16 = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.a(np2.c.e(getContext()))[3];
        q12.b bVarT = k12.a.T(k12.b.f285577e, this.f127839d, false, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "onDestroy : " + (i16 + (bVarT != null ? bVarT.field_fansAddCount : 0)), null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MIX_CELL_TIPS_SHOWN_BOOLEAN, Boolean.TRUE);
        ((com.tencent.mm.plugin.finder.extension.reddot.b1) ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().U()).h(np2.c.e(getContext()), pp2.y7.f329637s);
        j70.m mVar = (j70.m) bv4.n0.c(j70.m.class);
        String key = String.valueOf(hashCode());
        ((w40.a) mVar).getClass();
        kotlin.jvm.internal.o.g(key, "key");
        bm0.c.f16974a.c(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x01a4  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t40.onResume():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        this.G = false;
        this.H = false;
        this.I = "";
        this.f127838J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.R = "";
        this.Q = "";
    }
}

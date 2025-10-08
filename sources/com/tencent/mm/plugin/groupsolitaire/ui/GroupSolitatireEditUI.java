package com.tencent.mm.plugin.groupsolitaire.ui;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import cv0.c;
import cx2.e;
import g70.f;
import gx2.n;
import gx2.p;
import h70.j;
import hx2.a;
import hx2.b;
import ix2.b0;
import ix2.c0;
import ix2.d0;
import ix2.g;
import ix2.g0;
import ix2.i0;
import ix2.s;
import ix2.t;
import ix2.u;
import ix2.w;
import ix2.y;
import ix2.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import nt0.kc;
import nt0.w1;
import oq4.l;
import r53.i3;
import rg0.j1;
import rn0.d1;
import rn0.q;
import tw4.e1;
import ww.w0;
import x90.x;

/* loaded from: classes7.dex */
public class GroupSolitatireEditUI extends BaseMvvmActivity implements w3 {
    public static final /* synthetic */ int V = 0;
    public int A;
    public int B;
    public e2 F;
    public int I;

    /* renamed from: J */
    public boolean f133751J;
    public Rect Q;
    public Rect R;
    public g S;

    /* renamed from: e */
    public RelativeLayout f133752e;

    /* renamed from: f */
    public ScrollView f133753f;

    /* renamed from: g */
    public CdnImageView f133754g;

    /* renamed from: h */
    public TextView f133755h;

    /* renamed from: i */
    public MMEditText f133756i;

    /* renamed from: m */
    public View f133757m;

    /* renamed from: n */
    public View f133758n;

    /* renamed from: o */
    public LinearLayout f133759o;

    /* renamed from: p */
    public ImageButton f133760p;

    /* renamed from: q */
    public MMEditText f133761q;

    /* renamed from: r */
    public LinearLayout f133762r;

    /* renamed from: s */
    public RelativeLayout f133763s;

    /* renamed from: t */
    public RelativeLayout f133764t;

    /* renamed from: u */
    public RelativeLayout f133765u;

    /* renamed from: v */
    public View f133766v;

    /* renamed from: w */
    public View f133767w;

    /* renamed from: x */
    public GestureDetector f133768x;

    /* renamed from: y */
    public z3 f133769y;

    /* renamed from: z */
    public boolean f133770z = false;
    public a C = null;
    public a D = null;
    public String E = "";
    public boolean G = false;
    public boolean H = false;
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public final ArrayList N = new ArrayList();
    public boolean P = false;
    public final TextWatcher T = new y(this);
    public final View.OnTouchListener U = new i0(this);

    public static void M6(GroupSolitatireEditUI groupSolitatireEditUI) {
        boolean z16;
        Pair pair;
        String str;
        String str2;
        Pair pair2;
        String str3;
        a aVar;
        String str4;
        groupSolitatireEditUI.P = true;
        if (groupSolitatireEditUI.f133770z && (aVar = groupSolitatireEditUI.C) != null && (str4 = aVar.I) != null && !x8.K0(str4.trim())) {
            groupSolitatireEditUI.C.I = groupSolitatireEditUI.getString(R.string.fso) + " " + groupSolitatireEditUI.C.I.trim();
            a aVar2 = groupSolitatireEditUI.C;
            aVar2.field_key = gx2.g.o(aVar2);
        }
        a aVarF = ((e) n0.c(e.class)).aa().f(groupSolitatireEditUI.E, groupSolitatireEditUI.C.field_key);
        gx2.g.h(aVarF, groupSolitatireEditUI.E);
        if (groupSolitatireEditUI.G) {
            z16 = aVarF != null;
            aVarF = gx2.g.A(groupSolitatireEditUI.C, aVarF, w1.s(), 2);
        } else {
            z16 = false;
        }
        a aVarClone = aVarF == null ? null : aVarF.clone();
        a aVarI = gx2.g.I(groupSolitatireEditUI.C, aVarF, w1.s(), true, false);
        if (aVarI.P) {
            gx2.g.z(aVarI);
        }
        if (aVarF != null && aVarF.field_active == 0 && aVarI.N.size() > 1) {
            ((e) n0.c(e.class)).da().b(aVarI, w1.s(), groupSolitatireEditUI.E);
        }
        aVarI.field_lastActiveTime = kc.e();
        gx2.g.K(aVarI, aVarF != null, false);
        int i16 = groupSolitatireEditUI.I;
        String str5 = "MicroMsg.groupsolitaire.PluginGroupSolitaire";
        if ((i16 == 4 || i16 == 5) || (groupSolitatireEditUI.G && aVarF != null)) {
            e eVar = (e) n0.c(e.class);
            String str6 = groupSolitatireEditUI.E;
            a aVar3 = groupSolitatireEditUI.C;
            boolean z17 = aVarF == null;
            eVar.getClass();
            String strJ = gx2.g.j(aVar3);
            q qVar = new q();
            qVar.f347423f = strJ;
            qVar.f347435i = 53;
            qVar.f347478s2 = new Pair(aVarI.field_key, gx2.g.a(strJ, aVarI, z16));
            ((w0) d1.a()).getClass();
            Pair pairI = t0.I(qVar, "", "", str6, "", null);
            if (z17) {
                pair = pairI;
                str = str6;
                ((e) n0.c(e.class)).da().a(((Long) pairI.second).longValue(), aVarI, aVarClone, false, 2);
                str2 = "MicroMsg.groupsolitaire.PluginGroupSolitaire";
            } else {
                pair = pairI;
                str = str6;
                str2 = "MicroMsg.groupsolitaire.PluginGroupSolitaire";
                if (!z17) {
                    ((e) n0.c(e.class)).da().i(aVarI, aVarClone, 2);
                }
            }
            gx2.g.L(((Long) pair.second).longValue(), w1.s(), aVarI, str);
            m2.j(str2, "sendGroupSolitatire() ret:%s lossOrig:%s", pair, Boolean.valueOf(z16));
            pair2 = new Pair(Long.valueOf(((Long) pair.second).longValue()), strJ);
        } else {
            e eVar2 = (e) n0.c(e.class);
            String str7 = groupSolitatireEditUI.E;
            boolean z18 = groupSolitatireEditUI.G;
            eVar2.getClass();
            String strJ2 = gx2.g.j(aVarI);
            q qVar2 = new q();
            qVar2.f347423f = strJ2;
            qVar2.f347435i = 53;
            qVar2.f347478s2 = new Pair(aVarI.field_key, gx2.g.a(strJ2, aVarI, z16));
            ((w0) d1.a()).getClass();
            Pair pairI2 = t0.I(qVar2, "", "", str7, "", null);
            if (z18) {
                str3 = str7;
                ((e) n0.c(e.class)).da().a(((Long) pairI2.second).longValue(), aVarI, aVarClone, false, 2);
                str5 = "MicroMsg.groupsolitaire.PluginGroupSolitaire";
            } else {
                str3 = str7;
                if (!z18) {
                    ((e) n0.c(e.class)).da().i(aVarI, aVarClone, 2);
                }
            }
            gx2.g.L(((Long) pairI2.second).longValue(), w1.s(), aVarI, str3);
            m2.j(str5, "sendGroupSolitatire() ret:%s", pairI2);
            pair2 = new Pair(Long.valueOf(((Long) pairI2.second).longValue()), strJ2);
        }
        Intent intent = new Intent();
        intent.putExtra("key_group_solitatire_content", (String) pair2.second);
        groupSolitatireEditUI.setResult(-1, intent);
        if (((Long) pair2.first).longValue() >= 0) {
            if (aVarI.field_msgSvrId == 0) {
                p pVarDa = ((e) n0.c(e.class)).da();
                long jLongValue = ((Long) pair2.first).longValue();
                a aVar4 = groupSolitatireEditUI.C;
                int i17 = groupSolitatireEditUI.I;
                int i18 = i17 == 3 || i17 == 4 ? 3 : i17;
                boolean z19 = groupSolitatireEditUI.G;
                pVarDa.getClass();
                if (jLongValue >= 0 && aVar4 != null) {
                    n nVar = new n(pVarDa);
                    nVar.f256805a = aVar4.field_username;
                    nVar.f256806b = i18;
                    nVar.f256808d = aVar4.field_key;
                    if (z19) {
                        nVar.f256807c = 2L;
                    } else {
                        nVar.f256807c = 1L;
                    }
                    pVarDa.f256814c.put(Long.valueOf(jLongValue), nVar);
                }
            } else {
                p pVarDa2 = ((e) n0.c(e.class)).da();
                int i19 = groupSolitatireEditUI.I;
                if (i19 == 3 || i19 == 4) {
                    i19 = 3;
                }
                pVarDa2.g(aVarI, i19, 3, groupSolitatireEditUI.G);
            }
        }
        groupSolitatireEditUI.finish();
    }

    public static void N6(GroupSolitatireEditUI groupSolitatireEditUI, boolean z16) {
        View view = groupSolitatireEditUI.f133767w;
        if (view == null) {
            return;
        }
        groupSolitatireEditUI.B = ((MMEditText) view).getSelectionStart();
        int height = ((WindowManager) groupSolitatireEditUI.getSystemService("window")).getDefaultDisplay().getHeight();
        groupSolitatireEditUI.f133767w.getGlobalVisibleRect(groupSolitatireEditUI.R);
        Rect rect = groupSolitatireEditUI.R;
        if (rect.bottom > height) {
            rect.bottom = height;
        }
        int height2 = (groupSolitatireEditUI.A + groupSolitatireEditUI.f133762r.getHeight()) - (height - groupSolitatireEditUI.R.bottom);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) groupSolitatireEditUI.f133766v.getLayoutParams();
        groupSolitatireEditUI.f133762r.getHeight();
        int i16 = groupSolitatireEditUI.R.bottom;
        if (!z16) {
            layoutParams.height = 0;
            groupSolitatireEditUI.f133766v.setLayoutParams(layoutParams);
            return;
        }
        if (i16 <= height - (groupSolitatireEditUI.A + groupSolitatireEditUI.f133762r.getHeight()) || groupSolitatireEditUI.A == 0) {
            return;
        }
        if (groupSolitatireEditUI.f133761q.isShown()) {
            groupSolitatireEditUI.f133761q.getGlobalVisibleRect(groupSolitatireEditUI.Q);
        } else {
            groupSolitatireEditUI.f133758n.getGlobalVisibleRect(groupSolitatireEditUI.Q);
        }
        Rect rect2 = groupSolitatireEditUI.Q;
        if (rect2.bottom > height) {
            rect2.bottom = height;
        }
        layoutParams.height = (height - rect2.bottom) + height2;
        groupSolitatireEditUI.f133766v.setLayoutParams(layoutParams);
        groupSolitatireEditUI.f133766v.postDelayed(new d0(groupSolitatireEditUI, height2), 100L);
    }

    public final void L6(String str) {
        ((MMEditText) this.f133767w).requestFocus();
        this.f133759o.postDelayed(new c0(this), 200L);
        ((MMEditText) this.f133767w).getText().insert(this.B, str + "; ");
    }

    public final void O6(boolean z16) {
        b bVar = new b();
        View viewInflate = getLayoutInflater().inflate(R.layout.biq, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.gud)).setText((this.C.N.size() + 1) + "");
        MMEditText mMEditText = (MMEditText) viewInflate.findViewById(R.id.guc);
        CharSequence charSequenceS6 = S6(w1.s(), false);
        if (!x8.J0(charSequenceS6)) {
            mMEditText.setText(((Object) charSequenceS6) + " ");
            bVar.f265588e = ((Object) charSequenceS6) + "";
        }
        bVar.f265584a = w1.s();
        a aVar = this.C;
        bVar.f265586c = aVar.K;
        bVar.f265589f = aVar.N.size() + 1;
        mMEditText.setTag(R.id.guj, 3);
        mMEditText.setTag(R.id.guh, bVar);
        mMEditText.requestFocus();
        mMEditText.setFocusable(true);
        mMEditText.setFocusableInTouchMode(true);
        mMEditText.addTextChangedListener(this.T);
        mMEditText.setOnTouchListener(this.U);
        mMEditText.setOnFocusChangeListener(new g0(this, mMEditText));
        mMEditText.setMaxLines(10);
        HashMap map = this.C.N;
        map.put(Integer.valueOf(map.size() + 1), bVar);
        this.f133759o.addView(viewInflate);
        this.N.add(viewInflate);
        viewInflate.post(new u(this));
        X6(z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x002c A[PHI: r3
  0x002c: PHI (r3v3 int) = (r3v2 int), (r3v4 int) binds: [B:30:0x001c, B:32:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P6(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.f133767w
            r1 = 0
            java.lang.Class<cx2.e> r2 = cx2.e.class
            if (r0 == 0) goto L3d
            boolean r3 = r0 instanceof com.tencent.mm.ui.widget.MMEditText
            if (r3 != 0) goto Lc
            goto L3d
        Lc:
            com.tencent.mm.ui.widget.MMEditText r0 = (com.tencent.mm.ui.widget.MMEditText) r0
            r3 = 2131308898(0x7f093162, float:1.8236065E38)
            java.lang.Object r0 = r0.getTag(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = 1
            if (r0 == r3) goto L2c
            r3 = 3
            r4 = 2
            if (r0 == r4) goto L2c
            r5 = 4
            if (r0 == r3) goto L2a
            if (r0 == r5) goto L28
            goto L2d
        L28:
            r1 = r4
            goto L2d
        L2a:
            r1 = r5
            goto L2d
        L2c:
            r1 = r3
        L2d:
            bv4.m r0 = bv4.n0.c(r2)
            cx2.e r0 = (cx2.e) r0
            gx2.p r0 = r0.da()
            hx2.a r2 = r6.C
            r0.d(r2, r7, r1)
            goto L4c
        L3d:
            bv4.m r0 = bv4.n0.c(r2)
            cx2.e r0 = (cx2.e) r0
            gx2.p r0 = r0.da()
            hx2.a r2 = r6.C
            r0.d(r2, r7, r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI.P6(int):void");
    }

    public final Pair Q6() {
        HashSet hashSet = new HashSet();
        boolean z16 = true;
        for (int i16 = 1; i16 <= this.D.N.size(); i16++) {
            b bVar = (b) this.D.N.get(Integer.valueOf(i16));
            if (x8.D0(bVar.f265584a, w1.s())) {
                hashSet.add(bVar);
            }
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet2 = new HashSet();
        for (int i17 = 1; i17 <= this.C.N.size(); i17++) {
            b bVar2 = (b) this.C.N.get(Integer.valueOf(i17));
            if (x8.D0(bVar2.f265584a, w1.s()) && !x8.K0(bVar2.f265588e.trim())) {
                arrayList.add(bVar2);
                hashSet2.add(bVar2);
            }
        }
        boolean z17 = false;
        if (hashSet.size() == arrayList.size()) {
            boolean z18 = arrayList.size() != hashSet2.size();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                if (!hashSet.contains((b) it.next())) {
                    break;
                }
            }
            z17 = z18;
        }
        return new Pair(Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    public final int R6(MMEditText mMEditText) {
        if (this.A == 0) {
            return 10;
        }
        int height = ((WindowManager) getSystemService("window")).getDefaultDisplay().getHeight();
        float height2 = (height - ((this.A + this.f133762r.getHeight()) + lk.a(this, 145))) / mMEditText.getLineHeight();
        if (height2 <= 0.0f) {
            height2 = 10.0f;
        }
        return (int) height2;
    }

    public final CharSequence S6(String str, boolean z16) {
        String strI0;
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (!z16 || x8.K0(d3VarN.F0())) {
            String strH1 = d3VarN.h1();
            e2 e2Var = this.F;
            strI0 = e2Var == null ? null : e2Var.I0(strH1);
        } else {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.h1();
        }
        x xVar = (x) n0.c(x.class);
        AppCompatActivity context = getContext();
        ((w90.e) xVar).getClass();
        return a0.i(context, strI0);
    }

    public final boolean T6() {
        if (this.K) {
            e1.C(this, getString(R.string.fsj), "", getString(R.string.fsi), getString(R.string.fsh), false, new ix2.p(this), new ix2.q(this), R.color.a2y);
        } else {
            p pVarDa = ((e) n0.c(e.class)).da();
            a aVar = this.C;
            int i16 = this.I;
            if (i16 == 3 || i16 == 4) {
                i16 = 3;
            }
            pVarDa.g(aVar, i16, 1, this.G);
            finish();
        }
        return true;
    }

    public final void U6() {
        if (this.f133752e.findFocus() == null) {
            return;
        }
        View viewFindFocus = this.f133752e.findFocus();
        this.f133767w = viewFindFocus;
        this.B = ((MMEditText) viewFindFocus).getSelectionStart();
    }

    public final void V6() {
        if (c.f((String) j1.u().d().l(274436, null))) {
            ((f) ((j) n0.c(j.class))).getClass();
            if (!pp4.u.d(this, "android.permission.ACCESS_FINE_LOCATION", true)) {
                if (!((Boolean) j1.u().d().m(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                    c01.b.c(this, getResources().getString(R.string.gh2, k2.d()), 30764, true);
                    return;
                } else {
                    ((f) ((j) n0.c(j.class))).getClass();
                    pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
                    return;
                }
            }
        } else {
            ((f) ((j) n0.c(j.class))).getClass();
            boolean zA = pp4.u.a(this, "android.permission.ACCESS_FINE_LOCATION", 64, null, null);
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "summerper checkPermission checkLocation[%b]", Boolean.valueOf(zA));
            if (!zA) {
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bc);
        intent.putExtra("map_view_type", 3);
        l.n(this, oa.b.LOCATION, ".ui.RedirectUI", intent, 4097);
    }

    public final void W6(int i16) {
        if (this.f133751J) {
            this.f133760p.setVisibility(8);
        } else {
            this.f133760p.setVisibility(i16);
        }
    }

    public final void X6(boolean z16) {
        boolean z17;
        int i16 = 1;
        while (true) {
            if (i16 > this.C.N.size()) {
                z17 = false;
                break;
            }
            b bVar = (b) this.C.N.get(Integer.valueOf(i16));
            if (bVar != null && !x8.K0(bVar.f265588e.trim())) {
                z17 = true;
                break;
            }
            i16++;
        }
        if (!this.G) {
            Pair pairQ6 = Q6();
            boolean zBooleanValue = ((Boolean) pairQ6.first).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pairQ6.second).booleanValue();
            if (z17 && (zBooleanValue || zBooleanValue2)) {
                enableOptionMenu(0, true);
                if (z16) {
                    return;
                }
                this.K = true;
                return;
            }
            enableOptionMenu(0, false);
            if (z16) {
                return;
            }
            this.K = false;
            return;
        }
        if (!z17) {
            enableOptionMenu(0, false);
            if (z16) {
                return;
            }
            this.K = false;
            return;
        }
        enableOptionMenu(0, true);
        if (z16) {
            return;
        }
        a aVar = this.D;
        if (aVar != null && x8.D0(this.C.H, aVar.H) && x8.D0(this.C.I, this.D.I) && x8.D0(this.C.f265583J, this.D.f265583J)) {
            Pair pairQ62 = Q6();
            boolean zBooleanValue3 = ((Boolean) pairQ62.first).booleanValue();
            boolean zBooleanValue4 = ((Boolean) pairQ62.second).booleanValue();
            if (!zBooleanValue3 && !zBooleanValue4) {
                if (z16) {
                    return;
                }
                this.K = false;
                return;
            }
        }
        if (z16) {
            return;
        }
        this.K = true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f133768x;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        super.dispatchTouchEvent(motionEvent);
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        try {
            hideVKB();
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "finish() hideVKB() %s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bir;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x050d  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI.initView():void");
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        boolean z17 = this.H;
        if (i16 > 0) {
            this.H = true;
        } else {
            this.H = false;
        }
        if (!z17 && this.H) {
            Iterator it = this.N.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setTag(null);
            }
        }
        if (i16 != 0) {
            this.A = i16;
        }
        if (this.G) {
            MMEditText mMEditText = this.f133756i;
            mMEditText.setMaxLines(R6(mMEditText));
            MMEditText mMEditText2 = this.f133761q;
            mMEditText2.setMaxLines(R6(mMEditText2));
        }
        View view = this.f133767w;
        if (view != null) {
            if (this.H) {
                view.postDelayed(new ix2.x(this), 100L);
            } else {
                view.post(new w(this));
            }
        }
        if (this.H) {
            if (this.f133762r.getTranslationY() != 0.0f) {
                this.f133762r.setTranslationY(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f133762r, "translationY", 0.0f, -this.A);
        } else {
            LinearLayout linearLayout = this.f133762r;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", linearLayout.getTranslationY(), 0.0f);
        }
        objectAnimatorOfFloat.setDuration(175L);
        objectAnimatorOfFloat.setInterpolator(new r4.b());
        objectAnimatorOfFloat.addListener(new z(this));
        objectAnimatorOfFloat.start();
        U6();
        View view2 = this.f133767w;
        if (view2 == null) {
            return;
        }
        view2.postDelayed(new ix2.a0(this), 50L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((MMEditText) this.f133767w).requestFocus();
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "onActivityResult reqCode: %d, retCod: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            return;
        }
        if (i16 != 4097) {
            if (i16 != 4098) {
                return;
            }
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "REQUEST_CODE_POST_CONTACT", null);
            g gVar = this.S;
            if (gVar != null) {
                gVar.a();
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("Kwebmap_locaion");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("kPoiName");
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "REQUEST_CODE_POST_LOC address: %s, poiName\uff1a%s", stringExtra, stringExtra2);
        if (stringExtra.contains(getString(R.string.fse))) {
            stringExtra = stringExtra.substring(stringExtra.indexOf(getString(R.string.fse)) + 1);
        }
        L6(stringExtra2 + "(" + stringExtra + ")");
        P6(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0064  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            super.onCreate(r7)
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r0 = "key_group_solitatire_create"
            r1 = 0
            boolean r7 = r7.getBooleanExtra(r0, r1)
            r6.G = r7
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r0 = "key_group_solitatire_key"
            java.lang.String r7 = r7.getStringExtra(r0)
            android.content.Intent r0 = r6.getIntent()
            java.lang.String r2 = "key_group_solitatire_chatroom_username"
            java.lang.String r0 = r0.getStringExtra(r2)
            r6.E = r0
            android.content.Intent r0 = r6.getIntent()
            java.lang.String r2 = "key_group_solitatire_scene"
            r3 = 3
            int r0 = r0.getIntExtra(r2, r3)
            r6.I = r0
            android.content.Intent r0 = r6.getIntent()
            java.lang.String r2 = "KEY_GROUP_SOLITATIRE_READ_ONLY"
            boolean r0 = r0.getBooleanExtra(r2, r1)
            r6.f133751J = r0
            int r0 = r6.I
            r2 = 1
            java.lang.Class<cx2.e> r4 = cx2.e.class
            if (r0 == r3) goto L64
            r3 = 4
            if (r0 == r3) goto L4f
            r3 = 5
            if (r0 != r3) goto L4d
            goto L4f
        L4d:
            r0 = r1
            goto L50
        L4f:
            r0 = r2
        L50:
            if (r0 == 0) goto L53
            goto L64
        L53:
            bv4.m r0 = bv4.n0.c(r4)
            cx2.e r0 = (cx2.e) r0
            gx2.j r0 = r0.aa()
            java.lang.String r3 = r6.E
            hx2.a r0 = r0.f(r3, r7)
            goto L87
        L64:
            bv4.m r0 = bv4.n0.c(r4)
            cx2.e r0 = (cx2.e) r0
            gx2.j r0 = r0.aa()
            java.lang.String r3 = r6.E
            java.util.concurrent.ConcurrentHashMap r0 = r0.f256789d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r7)
            java.lang.String r3 = r5.toString()
            java.lang.Object r0 = r0.get(r3)
            hx2.a r0 = (hx2.a) r0
        L87:
            java.lang.String r3 = "MicroMsg.groupsolitaire.GroupSolitatireEditUI"
            if (r0 != 0) goto L98
            java.lang.String r0 = "initData() key:%s temp == null"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r7)
            r6.finish()
            goto Ldd
        L98:
            hx2.a r0 = r0.clone()
            r6.C = r0
            if (r0 != 0) goto Lad
            java.lang.String r0 = "initData() key:%s mGroupSolitatire == null"
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r7)
            r6.finish()
            goto Ldd
        Lad:
            bv4.m r7 = bv4.n0.c(r4)
            cx2.e r7 = (cx2.e) r7
            gx2.j r7 = r7.aa()
            java.lang.String r0 = r6.E
            hx2.a r3 = r6.C
            java.lang.String r3 = r3.field_key
            hx2.a r7 = r7.f(r0, r3)
            r6.D = r7
            java.lang.Class<ao1.f> r7 = ao1.f.class
            wg0.a r7 = rg0.j1.s(r7)
            ao1.f r7 = (ao1.f) r7
            zn1.a r7 = (zn1.a) r7
            com.tencent.mm.storage.f2 r7 = r7.a()
            java.lang.String r0 = r6.E
            com.tencent.mm.storage.e2 r7 = r7.G0(r0)
            r6.F = r7
            r6.setResult(r1)
            r1 = r2
        Ldd:
            if (r1 != 0) goto Le0
            return
        Le0:
            r6.initView()
            android.content.res.Resources r7 = r6.getResources()
            r0 = 2131102586(0x7f060b7a, float:1.7817614E38)
            int r7 = r7.getColor(r0)
            r6.setNavigationbarColor(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (this.H) {
            return true;
        }
        T6();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f133769y;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "onRequestPermissionsResult", null);
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (iArr[0] == 0) {
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "onRequestPermissionsResult OK", null);
            V6();
        } else {
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "onRequestPermissionsResult failed", null);
            e1.B(getContext(), getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.hhg), false, new b0(this), null);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f133753f.post(new s(this));
        int i16 = this.I;
        if (i16 != 2) {
            if (!(i16 == 3 || i16 == 4) && i16 != 5) {
                return;
            }
        }
        this.f133759o.postDelayed(new t(this), 200L);
    }
}

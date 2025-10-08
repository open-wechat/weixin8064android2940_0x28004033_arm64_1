package qe2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import fe2.l5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.cb4;
import wq4.cb5;
import wq4.db4;
import wq4.eb4;
import wq4.mb4;
import wq4.mm1;
import wq4.nr1;
import wq4.pb4;
import wq4.pr1;
import wq4.tr1;
import wq4.x62;
import wq4.ya4;

/* loaded from: classes3.dex */
public final class v0 extends UIComponent implements View.OnClickListener {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public com.tencent.mm.plugin.finder.view.u0 G;
    public com.tencent.mm.ui.widget.dialog.g0 H;
    public String I;

    /* renamed from: J */
    public long f336275J;
    public long K;
    public int L;
    public int M;
    public byte[] N;
    public int P;
    public String Q;
    public mm1 R;
    public f S;
    public e T;

    /* renamed from: d */
    public final oh5.g f336276d;

    /* renamed from: e */
    public final oh5.g f336277e;

    /* renamed from: f */
    public final oh5.g f336278f;

    /* renamed from: g */
    public final oh5.g f336279g;

    /* renamed from: h */
    public final oh5.g f336280h;

    /* renamed from: i */
    public final oh5.g f336281i;

    /* renamed from: m */
    public final oh5.g f336282m;

    /* renamed from: n */
    public final oh5.g f336283n;

    /* renamed from: o */
    public final oh5.g f336284o;

    /* renamed from: p */
    public final oh5.g f336285p;

    /* renamed from: q */
    public final oh5.g f336286q;

    /* renamed from: r */
    public final oh5.g f336287r;

    /* renamed from: s */
    public final oh5.g f336288s;

    /* renamed from: t */
    public final oh5.g f336289t;

    /* renamed from: u */
    public final oh5.g f336290u;

    /* renamed from: v */
    public final oh5.g f336291v;

    /* renamed from: w */
    public final oh5.g f336292w;

    /* renamed from: x */
    public final oh5.g f336293x;

    /* renamed from: y */
    public final oh5.g f336294y;

    /* renamed from: z */
    public final oh5.g f336295z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f336276d = oh5.h.a(new h(this));
        this.f336277e = oh5.h.a(new u0(this));
        this.f336278f = oh5.h.a(new o(this));
        this.f336279g = oh5.h.a(new i(this));
        this.f336280h = oh5.h.a(new o0(this));
        this.f336281i = oh5.h.a(new j(this));
        this.f336282m = oh5.h.a(new n(this));
        this.f336283n = oh5.h.a(new k(this));
        this.f336284o = oh5.h.a(new l(this));
        this.f336285p = oh5.h.a(new g(this));
        this.f336286q = oh5.h.a(new x(this));
        this.f336287r = oh5.h.a(new z(this));
        this.f336288s = oh5.h.a(new y(this));
        this.f336289t = oh5.h.a(new p0(this));
        this.f336290u = oh5.h.a(new r0(this));
        this.f336291v = oh5.h.a(new m0(this));
        this.f336292w = oh5.h.a(new t(this));
        this.f336293x = oh5.h.a(new m(this));
        this.f336294y = oh5.h.a(new s(this));
        this.f336295z = oh5.h.a(new r(this));
        this.A = oh5.h.a(new u(this));
        this.B = oh5.h.a(new p(this));
        this.C = oh5.h.a(new q(this));
        this.D = oh5.h.a(new s0(this));
        this.E = oh5.h.a(new t0(this));
        this.F = oh5.h.a(new a0(this));
        this.I = "";
        this.M = 1;
        this.Q = "";
        this.S = f.f336142d;
        this.T = e.f336127d;
    }

    public static final void B3(v0 v0Var) {
        v0Var.getClass();
        rb2.s0 s0Var = new rb2.s0(v0Var.L, "", v0Var.K, v0Var.f336275J, v0Var.N, "", v0Var.I, null, null);
        s0Var.q(v0Var.getActivity(), v0Var.getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = s0Var.j();
        if (v0Var.getActivity() instanceof MMActivity) {
            AppCompatActivity activity = v0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) activity);
        }
        gVarJ.K(new n0(v0Var));
    }

    public final void C3(boolean z16) throws JSONException {
        pr1 pr1Var;
        mm1 mm1Var = this.R;
        if (mm1Var != null) {
            int i16 = 1;
            tr1 tr1Var = (tr1) mm1Var.getCustom(1);
            if (tr1Var == null || (pr1Var = (pr1) tr1Var.getCustom(13)) == null) {
                return;
            }
            z3 z3Var = z3.f97244a;
            if (!z16) {
                String str = this.Q;
                String str2 = str != null ? str : "";
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strC = fx1.b.c();
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lottery_type", Integer.valueOf(pr1Var.getInteger(0)));
                nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                long j16 = this.f336275J;
                ((mz.m) rVar).getClass();
                jSONObject.putOpt("object_id", fx1.b.s(j16));
                int i17 = this.M;
                if (i17 != 1) {
                    i16 = 3;
                    if (i17 != 2) {
                        i16 = i17 != 3 ? 0 : 2;
                    }
                }
                jSONObject.putOpt("source_type", Integer.valueOf(i16));
                if (pr1Var.getInteger(0) == 0) {
                    jSONObject.putOpt("lottery_status", 4);
                } else {
                    jSONObject.putOpt("lottery_status", Integer.valueOf(pr1Var.getInteger(8)));
                }
                z3Var.b(str2, strC, "live_lottery_details_button", jSONObject.toString());
                return;
            }
            String str3 = this.Q;
            if (str3 == null) {
                str3 = "";
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC2 = fx1.b.c();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("lottery_type", Integer.valueOf(pr1Var.getInteger(0)));
            nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
            long j17 = this.f336275J;
            ((mz.m) rVar2).getClass();
            jSONObject2.putOpt("object_id", fx1.b.s(j17));
            int i18 = this.M;
            if (i18 != 1) {
                i16 = 3;
                if (i18 != 2) {
                    i16 = i18 != 3 ? 0 : 2;
                }
            }
            jSONObject2.putOpt("source_type", Integer.valueOf(i16));
            if (pr1Var.getInteger(0) == 0) {
                jSONObject2.putOpt("lottery_status", 4);
            } else {
                jSONObject2.putOpt("lottery_status", Integer.valueOf(pr1Var.getInteger(8)));
            }
            z3Var.a(str3, "", strC2, "live_lottery_details_button", jSONObject2.toString());
        }
    }

    public final TextView D3() {
        Object value = ((oh5.n) this.f336285p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final ImageView E3() {
        Object value = ((oh5.n) this.f336276d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final TextView F3() {
        Object value = ((oh5.n) this.f336281i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView G3() {
        Object value = ((oh5.n) this.f336282m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView I3() {
        Object value = ((oh5.n) this.f336278f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final String J3() {
        tr1 tr1Var;
        nr1 nr1Var;
        FinderContact finderContact;
        mm1 mm1Var = this.R;
        String nickname = (mm1Var == null || (tr1Var = (tr1) mm1Var.getCustom(1)) == null || (nr1Var = (nr1) tr1Var.getCustom(16)) == null || (finderContact = (FinderContact) nr1Var.getCustom(1)) == null) ? null : finderContact.getNickname();
        return nickname == null ? "" : nickname;
    }

    public final String K3() {
        tr1 tr1Var;
        nr1 nr1Var;
        FinderContact finderContact;
        mm1 mm1Var = this.R;
        String username = (mm1Var == null || (tr1Var = (tr1) mm1Var.getCustom(1)) == null || (nr1Var = (nr1) tr1Var.getCustom(16)) == null || (finderContact = (FinderContact) nr1Var.getCustom(1)) == null) ? null : finderContact.getUsername();
        return username == null ? "" : username;
    }

    public final TextView L3() {
        Object value = ((oh5.n) this.f336286q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView M3() {
        Object value = ((oh5.n) this.f336288s).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView N3() {
        Object value = ((oh5.n) this.f336287r).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView O3() {
        Object value = ((oh5.n) this.f336280h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView P3() {
        Object value = ((oh5.n) this.f336277e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void Q3(pr1 pr1Var) {
        if (pr1Var.getInteger(0) == 4) {
            F3().setVisibility(8);
            return;
        }
        TextView textViewF3 = F3();
        String string = pr1Var.getString(2);
        if (string == null) {
            string = "";
        }
        textViewF3.setText(string);
        if (pr1Var.getInteger(5) == 1) {
            F3().setText(F3().getContext().getResources().getString(R.string.dqh));
            F3().setBackground(null);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.p1, null));
            F3().setEnabled(false);
            return;
        }
        int integer = pr1Var.getInteger(3);
        oh5.g gVar = this.f336283n;
        if (integer == 0) {
            F3().setBackgroundResource(R.drawable.a09);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.an, null));
            F3().setVisibility(0);
            F3().setEnabled(true);
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaim", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryClaimMethod;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaim", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryClaimMethod;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (pr1Var.getInteger(0) == 3) {
            oh5.g gVar2 = this.f336291v;
            Object value2 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setVisibility(0);
            Object value3 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            TextView textView = (TextView) value3;
            String string2 = pr1Var.getString(2);
            String str = string2 == null ? "" : string2;
            try {
                String string3 = textView.getContext().getString(R.string.dkv, str);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                int I = wk5.n0.I(string3, str, 0, false, 6, null);
                int length = string3.length();
                SpannableString spannableString = new SpannableString(string3);
                spannableString.setSpan(new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Link_100)), I, length, 33);
                textView.setText(spannableString);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("LotteryUtil", e16, "set order detail text failed", new Object[0]);
            }
            Object value4 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            ((TextView) value4).setOnClickListener(new q0(pr1Var, this));
        }
        F3().setVisibility(8);
        Object value5 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        View view2 = (View) value5;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaim", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryClaimMethod;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaim", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryClaimMethod;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value6 = ((oh5.n) this.f336284o).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) value6;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        y0 y0Var = new y0();
        LinkedList<x62> list = pr1Var.getList(6);
        kotlin.jvm.internal.o.f(list, "getClaim_info(...)");
        LinkedList linkedList = y0Var.f336320d;
        linkedList.clear();
        if (!list.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
            for (x62 x62Var : list) {
                String string4 = x62Var.getString(0);
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = x62Var.getString(1);
                if (string5 == null) {
                    string5 = "";
                }
                arrayList3.add(new w0(y0Var, string4, string5));
            }
            linkedList.addAll(arrayList3);
        }
        y0Var.notifyDataSetChanged();
        recyclerView.setAdapter(y0Var);
    }

    public final void R3(ya4 ya4Var) {
        String str;
        if (ya4Var == null || (str = ya4Var.f415049e) == null) {
            str = "";
        }
        boolean z16 = ya4Var != null && ya4Var.f415050f == 0;
        boolean z17 = ya4Var != null && ya4Var.f415052h == 1;
        F3().setVisibility(0);
        if (z17) {
            F3().setText(F3().getContext().getResources().getString(R.string.dqh));
            F3().setBackground(null);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.p1, null));
            F3().setEnabled(false);
            return;
        }
        if (z16) {
            F3().setText(str);
            F3().setBackgroundResource(R.drawable.a09);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.an, null));
            F3().setVisibility(0);
            F3().setEnabled(true);
            return;
        }
        F3().setVisibility(8);
        LinkedList<pb4> detailList = ya4Var != null ? ya4Var.f415053i : null;
        if (detailList != null && (detailList.isEmpty() ^ true)) {
            Object value = ((oh5.n) this.f336283n).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaimForMilestone", "(Lcom/tencent/mm/protocal/protobuf/MilestoneLotteryClaimInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/FinderLiveLotteryAudienceUIC", "setClaimForMilestone", "(Lcom/tencent/mm/protocal/protobuf/MilestoneLotteryClaimInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value2 = ((oh5.n) this.f336284o).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            RecyclerView recyclerView = (RecyclerView) value2;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            y0 y0Var = new y0();
            kotlin.jvm.internal.o.g(detailList, "detailList");
            LinkedList linkedList = y0Var.f336320d;
            linkedList.clear();
            if (!detailList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(detailList, 10));
                for (pb4 pb4Var : detailList) {
                    String str2 = pb4Var.f407273d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = pb4Var.f407274e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    arrayList2.add(new w0(y0Var, str2, str3));
                }
                linkedList.addAll(arrayList2);
            }
            y0Var.notifyDataSetChanged();
            recyclerView.setAdapter(y0Var);
        }
    }

    public final void S3(f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "clickForPageChange " + fVar, null);
        this.S = fVar;
    }

    public final void T3(String str, boolean z16) throws Resources.NotFoundException {
        if (z16) {
            str = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwd);
        } else {
            if (str == null || str.length() == 0) {
                str = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwc);
            }
        }
        kotlin.jvm.internal.o.d(str);
        F3().setText(str);
        F3().setVisibility(0);
        if (z16) {
            F3().setBackground(null);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.p1, null));
            F3().setEnabled(false);
        } else {
            F3().setBackgroundResource(R.drawable.a09);
            F3().setTextColor(F3().getContext().getResources().getColor(R.color.an, null));
            F3().setEnabled(true);
        }
    }

    public final void U3(boolean z16) {
        e eVar = z16 ? e.f336129f : e.f336128e;
        if (eVar != this.T) {
            int iOrdinal = eVar.ordinal();
            if (iOrdinal == 1) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).we(yc2.r1.C1, K3(), String.valueOf(this.K), this.I, this.P);
            } else if (iOrdinal == 2) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).we(yc2.r1.B1, K3(), String.valueOf(this.K), this.I, this.P);
            }
        }
        this.T = eVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b15;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        q01.b bVar;
        byte[] byteArrayExtra;
        if (i16 == 1001 && i17 == -1) {
            if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("launch_from_select_addr")) == null) {
                bVar = null;
            } else {
                bVar = new q01.b();
                bVar.parseFrom(byteArrayExtra);
            }
            if (bVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryAudienceUIC", "request addr but result is empty!", null);
                return;
            }
            AppCompatActivity context = getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(context.getResources().getString(R.string.dpc));
            r1Var.n(context.getResources().getString(R.string.dpb));
            r1Var.j(context.getResources().getString(R.string.dpa));
            r1Var.i(new b3(r1Var));
            r1Var.l(new b0(this, bVar));
            r1Var.o();
            this.H = r1Var.f198589c;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:395:0x047d A[PHI: r24
  0x047d: PHI (r24v1 java.lang.String) = 
  (r24v0 java.lang.String)
  (r24v3 java.lang.String)
  (r24v3 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
  (r24v4 java.lang.String)
 binds: [B:394:0x047b, B:309:0x028f, B:310:0x0291, B:311:0x02b6, B:314:0x02be, B:316:0x02c7, B:318:0x02d0, B:336:0x0307, B:338:0x030f, B:340:0x0319, B:342:0x0321, B:344:0x0327, B:352:0x033b, B:357:0x0355, B:334:0x0303, B:330:0x02f6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r34) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qe2.v0.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setSelfNavigationBarVisible(8);
        }
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
        Intent intent = getActivity().getIntent();
        this.K = intent.getLongExtra("KEY_LOTTERY_HISTORY_LIVE_ID", 0L);
        this.f336275J = intent.getLongExtra("KEY_LOTTERY_HISTORY_OBJECT_ID", 0L);
        String stringExtra = intent.getStringExtra("KEY_LOTTERY_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.I = stringExtra;
        this.L = intent.getIntExtra("KEY_SCENE", 0);
        this.M = intent.getIntExtra("FROM_SCENE", 1);
        this.N = intent.getByteArrayExtra("KEY_LIVE_COOKIES");
        String stringExtra2 = intent.getStringExtra("KEY_FROM_COMMENT_SCENE");
        this.Q = stringExtra2 != null ? stringExtra2 : "";
        this.P = intent.getIntExtra("KEY_LOTTERY_HISTORY_SOURCE", 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "source:" + this.P + "! fromScene: " + this.M, null);
        TextView textView = (TextView) findViewById(R.id.f82);
        h12.f fVar = h12.f.f257991a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 14.0f, 0.0f, 8, null);
        TextView textView2 = (TextView) findViewById(R.id.f89);
        Context context2 = textView2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 14.0f, 0.0f, 8, null);
        TextView textView3 = (TextView) findViewById(R.id.f8m);
        Context context3 = textView3.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        h12.f.a(fVar, context3, textView3, 14.0f, 0.0f, 8, null);
        TextView textView4 = (TextView) findViewById(R.id.f8a);
        Context context4 = textView4.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        h12.f.a(fVar, context4, textView4, 14.0f, 0.0f, 8, null);
        Object value = ((oh5.n) this.f336279g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new v(this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(F3(), "finder_live_lottery_call_anchor");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(F3(), l5.f228148u1.a());
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(F3(), 8, 25561);
        rb2.s0 s0Var = new rb2.s0(this.L, "", this.K, this.f336275J, this.N, "", this.I, null, null);
        s0Var.q(getActivity(), getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = s0Var.j();
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) activity2);
        }
        gVarJ.K(new w(this));
        Object value2 = ((oh5.n) this.f336289t).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setPadding(0, nk.h(getActivity()), 0, 0);
        oh5.g gVar = this.f336290u;
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((TextView) value3).setPadding(0, 0, 0, nk.c(getActivity()));
        l3 l3Var = l3.f336213a;
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        l3Var.f((TextView) value4);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.view.u0 u0Var = this.G;
        if (u0Var != null) {
            u0Var.o();
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.H;
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        db4 db4Var;
        eb4 eb4Var;
        cb4 cb4Var;
        db4 db4Var2;
        eb4 eb4Var2;
        cb4 cb4Var2;
        db4 db4Var3;
        eb4 eb4Var3;
        cb4 cb4Var3;
        db4 db4Var4;
        eb4 eb4Var4;
        cb4 cb4Var4;
        mb4 mb4Var;
        cb5 cb5Var;
        boolean z16 = false;
        if (this.S == f.f336144f) {
            mm1 mm1Var = this.R;
            if ((mm1Var != null ? (mb4) mm1Var.getCustom(12) : null) != null) {
                mm1 mm1Var2 = this.R;
                if (mm1Var2 != null && (mb4Var = (mb4) mm1Var2.getCustom(12)) != null && (cb5Var = (cb5) mb4Var.getCustom(1)) != null && cb5Var.getBoolean(0)) {
                    z16 = true;
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "page resume,red packet is_received!", null);
                    return;
                } else {
                    d05.e.launchUI$default(this, null, null, new g0(this, null), 3, null);
                    return;
                }
            }
        }
        if (this.S == f.f336145g) {
            mm1 mm1Var3 = this.R;
            if ((mm1Var3 != null ? (db4) mm1Var3.getCustom(11) : null) != null) {
                mm1 mm1Var4 = this.R;
                if (!((mm1Var4 == null || (db4Var4 = (db4) mm1Var4.getCustom(11)) == null || (eb4Var4 = (eb4) db4Var4.getCustom(1)) == null || (cb4Var4 = (cb4) eb4Var4.getCustom(0)) == null || !cb4Var4.getBoolean(4)) ? false : true)) {
                    mm1 mm1Var5 = this.R;
                    if (!((mm1Var5 == null || (db4Var3 = (db4) mm1Var5.getCustom(11)) == null || (eb4Var3 = (eb4) db4Var3.getCustom(1)) == null || (cb4Var3 = (cb4) eb4Var3.getCustom(0)) == null || cb4Var3.getInteger(1) != 2) ? false : true)) {
                        d05.e.launchUI$default(this, null, null, new h0(this, null), 3, null);
                        return;
                    }
                }
                StringBuilder sb6 = new StringBuilder("page resume,coupon_is_expired:");
                mm1 mm1Var6 = this.R;
                sb6.append((mm1Var6 == null || (db4Var2 = (db4) mm1Var6.getCustom(11)) == null || (eb4Var2 = (eb4) db4Var2.getCustom(1)) == null || (cb4Var2 = (cb4) eb4Var2.getCustom(0)) == null) ? null : Boolean.valueOf(cb4Var2.getBoolean(4)));
                sb6.append(",coupon_status:");
                mm1 mm1Var7 = this.R;
                sb6.append((mm1Var7 == null || (db4Var = (db4) mm1Var7.getCustom(11)) == null || (eb4Var = (eb4) db4Var.getCustom(1)) == null || (cb4Var = (cb4) eb4Var.getCustom(0)) == null) ? null : Integer.valueOf(cb4Var.getInteger(1)));
                sb6.append('!');
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", sb6.toString(), null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "page resume clickForPageChange:" + this.S + '!', null);
    }
}

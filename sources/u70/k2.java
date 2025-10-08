package u70;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.i95;
import wq4.k95;

/* loaded from: classes.dex */
public final class k2 extends UIComponent implements w3 {

    /* renamed from: w */
    public static final f1 f370514w = new f1(null);

    /* renamed from: d */
    public di5.a f370515d;

    /* renamed from: e */
    public di5.a f370516e;

    /* renamed from: f */
    public final z3 f370517f;

    /* renamed from: g */
    public final oh5.g f370518g;

    /* renamed from: h */
    public final oh5.g f370519h;

    /* renamed from: i */
    public boolean f370520i;

    /* renamed from: m */
    public boolean f370521m;

    /* renamed from: n */
    public final Map f370522n;

    /* renamed from: o */
    public final List f370523o;

    /* renamed from: p */
    public final List f370524p;

    /* renamed from: q */
    public String f370525q;

    /* renamed from: r */
    public String f370526r;

    /* renamed from: s */
    public final List f370527s;

    /* renamed from: t */
    public final List f370528t;

    /* renamed from: u */
    public boolean f370529u;

    /* renamed from: v */
    public final oh5.g f370530v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f370515d = y1.f370703d;
        this.f370516e = z1.f370707d;
        this.f370517f = new z3(activity);
        this.f370518g = oh5.h.a(new h2(activity));
        this.f370519h = oh5.h.a(new j2(this));
        this.f370522n = new LinkedHashMap();
        this.f370523o = new ArrayList();
        this.f370524p = new ArrayList();
        this.f370525q = "";
        this.f370526r = "";
        this.f370527s = new ArrayList();
        this.f370528t = new ArrayList();
        this.f370529u = true;
        this.f370530v = oh5.h.a(new i2(this));
    }

    public static final void B3(k2 k2Var, i95 i95Var, View view, int i16, String str) {
        f370514w.a(k2Var.f370522n, i16, i95Var);
        long j16 = i95Var.getLong(3);
        int iA = l2.a(i95Var);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "notes_candidate");
        aVar.ae(view, 40, 33926);
        Map mapK = ph5.c1.k(new oh5.l("note_type", Integer.valueOf(i16)), new oh5.l("add_username", str), new oh5.l("note_sid", (String) ((oh5.n) k2Var.f370518g).getValue()), new oh5.l("candidate_source_type", Integer.valueOf(iA)));
        if (i16 == 1) {
            mapK.put("candidate_type", Long.valueOf(j16));
        }
        aVar.Xd(view, mapK);
    }

    public static final View C3(k2 k2Var, Context context, String str) {
        TextView textView;
        k2Var.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e1_, (ViewGroup) null);
        if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R.id.u3_)) != null) {
            textView.setText(str);
            oj.o0(textView.getPaint(), 0.8f);
            textView.setSingleLine();
        }
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D3(u70.k2 r5, java.lang.String r6, kotlin.coroutines.Continuation r7) throws java.io.IOException {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof u70.i1
            if (r0 == 0) goto L16
            r0 = r7
            u70.i1 r0 = (u70.i1) r0
            int r1 = r0.f370496f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f370496f = r1
            goto L1b
        L16:
            u70.i1 r0 = new u70.i1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f370494d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f370496f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r5.N3()
            if (r7 == 0) goto L3d
            goto La4
        L3d:
            u70.e1 r7 = u70.e1.f370457a
            boolean r5 = r5.f370520i
            if (r5 == 0) goto L45
            r5 = r3
            goto L46
        L45:
            r5 = 2
        L46:
            r0.f370496f = r3
            java.lang.Object r7 = r7.a(r6, r5, r0)
            if (r7 != r1) goto L4f
            goto La5
        L4f:
            i80.u r7 = (i80.u) r7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getRecommendImageMsgId called getRecommendList result remark:"
            r5.<init>(r6)
            java.util.List r6 = r7.f268228a
            int r6 = r6.size()
            r5.append(r6)
            java.lang.String r6 = " phone:"
            r5.append(r6)
            java.util.List r6 = r7.f268229b
            int r6 = r6.size()
            r5.append(r6)
            java.lang.String r6 = " img:"
            r5.append(r6)
            r6 = 4
            wq4.i95 r7 = r7.f268230c
            if (r7 == 0) goto L83
            long r0 = r7.getLong(r6)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            goto L84
        L83:
            r2 = r4
        L84:
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "MicroMsg.RecommendRemarkUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r4)
            r0 = 0
            if (r7 == 0) goto L99
            long r5 = r7.getLong(r6)
            goto L9a
        L99:
            r5 = r0
        L9a:
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto La4
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r5)
            goto La5
        La4:
            r1 = r4
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.k2.D3(u70.k2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E3(java.lang.String r11, java.util.List r12, kotlin.coroutines.Continuation r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.k2.E3(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F3(java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.k2.F3(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final k95 G3() {
        return (k95) this.f370530v.getValue();
    }

    public final void I3(String talker, List existingImages, di5.a whenNoRecommend, di5.l onRecommendImage) {
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(existingImages, "existingImages");
        kotlin.jvm.internal.o.g(whenNoRecommend, "whenNoRecommend");
        kotlin.jvm.internal.o.g(onRecommendImage, "onRecommendImage");
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), kotlinx.coroutines.p1.f293214a, null, new m1(this, talker, whenNoRecommend, existingImages, onRecommendImage, null), 2, null);
    }

    public final void J3(String talker, di5.a getPhoneList, di5.a isReachPhoneLimit, FlowLayout flowLayout, di5.l onAppendPhone) {
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(getPhoneList, "getPhoneList");
        kotlin.jvm.internal.o.g(isReachPhoneLimit, "isReachPhoneLimit");
        kotlin.jvm.internal.o.g(flowLayout, "flowLayout");
        kotlin.jvm.internal.o.g(onAppendPhone, "onAppendPhone");
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new q1(this, talker, getPhoneList, flowLayout, ((Boolean) isReachPhoneLimit.invoke()).booleanValue(), onAppendPhone, null), 3, null);
    }

    public final void K3(String talker, di5.a getRemarkText, di5.a getPhoneList, di5.a isReachPhoneLimit, di5.l onAppendPhone, di5.l lVar, di5.a aVar) {
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(getRemarkText, "getRemarkText");
        kotlin.jvm.internal.o.g(getPhoneList, "getPhoneList");
        kotlin.jvm.internal.o.g(isReachPhoneLimit, "isReachPhoneLimit");
        kotlin.jvm.internal.o.g(onAppendPhone, "onAppendPhone");
        if (N3()) {
            return;
        }
        View viewFindViewById = findViewById(R.id.trv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FlowLayout flowLayout = (FlowLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tmd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new t1(talker, this, flowLayout, getRemarkText, aVar, getPhoneList, isReachPhoneLimit, (FlowLayout) viewFindViewById2, onAppendPhone, lVar, null), 3, null);
    }

    public final void L3(String talker, FlowLayout flowLayout, di5.a getRemarkText, di5.a aVar) {
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(flowLayout, "flowLayout");
        kotlin.jvm.internal.o.g(getRemarkText, "getRemarkText");
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new x1(getRemarkText, this, talker, flowLayout, new kotlin.jvm.internal.c0(), aVar, null), 3, null);
    }

    public final void M3(String str, List list, List list2) {
        this.f370526r = str == null ? "" : str;
        if (list != null) {
            ((ArrayList) this.f370527s).addAll(list);
        }
        if (list2 != null) {
            ((ArrayList) this.f370528t).addAll(list2);
        }
        if (!com.tencent.mm.sdk.platformtools.m2.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onFinishClick() called page:".concat(getActivity().getClass().getSimpleName()), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onFinishClick() called page:" + getActivity().getClass().getSimpleName() + " remark:" + str + " phoneList:" + list + " img:" + list2, null);
    }

    public final boolean N3() {
        if (this.f370520i || G3().getLong(3) > 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "initRecommendRemark() return shownData.sayHiTime = " + G3().getLong(3), null);
        return true;
    }

    public final String getUsername() {
        return (String) this.f370519h.getValue();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "height:%s", Integer.valueOf(i16));
        if (i16 != 0) {
            this.f370515d.invoke();
        } else {
            this.f370516e.invoke();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        if (this.f370520i) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onBeforeFinish save shown data", null);
        f0 f0Var = f0.f370466a;
        String username = getUsername();
        kotlin.jvm.internal.o.f(username, "<get-username>(...)");
        k95 data = G3();
        kotlin.jvm.internal.o.g(data, "data");
        f0Var.f().D(username, data.toByteArray());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f370517f.f197543b = this;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f370517f.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f370517f.d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f370517f.e();
        if (this.f370521m) {
            if (this.f370529u) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onResume() first resume", null);
                this.f370529u = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onResume() update shown data", null);
                f0 f0Var = f0.f370466a;
                String username = getUsername();
                kotlin.jvm.internal.o.f(username, "<get-username>(...)");
                k95 k95VarE = f0Var.e(username);
                k95 k95VarG3 = G3();
                kotlin.jvm.internal.o.g(k95VarG3, "<this>");
                k95VarG3.set(0, k95VarE.getList(0));
                k95VarG3.set(4, k95VarE.getList(4));
                k95VarG3.set(1, k95VarE.getList(1));
                k95VarG3.set(5, k95VarE.getList(5));
                k95VarG3.set(2, k95VarE.getString(2));
            }
        }
        if (this.f370520i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "onResume() save shown data", null);
            f0 f0Var2 = f0.f370466a;
            String username2 = getUsername();
            kotlin.jvm.internal.o.f(username2, "<get-username>(...)");
            k95 data = G3();
            kotlin.jvm.internal.o.g(data, "data");
            f0Var2.f().D(username2, data.toByteArray());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f370517f.e();
        }
    }
}

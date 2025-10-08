package com.tencent.mm.plugin.profile.half_screen;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import r53.i3;

/* loaded from: classes.dex */
public final class k1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final LifecycleScope f144721d;

    /* renamed from: e, reason: collision with root package name */
    public r3 f144722e;

    /* renamed from: f, reason: collision with root package name */
    public final d1[] f144723f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f144724g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f144721d = new LifecycleScope("MicroMsg.RecommendRemarkSaveUIC", activity, 0, 4, null);
        d1 d1Var = d1.f144667d;
        this.f144723f = new d1[]{d1Var, d1Var, d1Var};
        this.f144724g = e1.f144674d;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(java.util.concurrent.atomic.AtomicInteger r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.half_screen.k1.B3(java.util.concurrent.atomic.AtomicInteger):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        boolean zA;
        String stringExtra = getIntent().getStringExtra("Contact_User");
        if (stringExtra == null) {
            return;
        }
        boolean z16 = true;
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(stringExtra, true);
        if (d3VarN == null) {
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("contact_set_remark_from_recommend");
        String stringExtra3 = getIntent().getStringExtra("contact_add_phone_from_recommend");
        String stringExtra4 = getIntent().getStringExtra("contact_add_image_desc_from_recommend");
        if (stringExtra2 == null && stringExtra3 == null && stringExtra4 == null) {
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(1);
        String strF0 = d3VarN.F0();
        String stringExtra5 = getIntent().getStringExtra("contact_phone_number_list");
        if (stringExtra5 == null) {
            stringExtra5 = d3VarN.f248423x1;
            m2.j("MicroMsg.ModPhoneUIC", "is null phone, mContactPhoneNumberList: %s", stringExtra5);
        }
        String[] strArrC = com.tencent.mm.contact.a.c(d3VarN, stringExtra5);
        List listG = strArrC != null ? ph5.z.G(strArrC) : ph5.p0.f327427d;
        m2.j("MicroMsg.RecommendRemarkSaveUIC", "recommend remark: " + stringExtra2 + ", phone: " + stringExtra3 + ", image: " + stringExtra4, null);
        boolean z17 = stringExtra2 == null || wk5.n0.K(stringExtra2);
        d1[] d1VarArr = this.f144723f;
        if (!z17) {
            kotlin.jvm.internal.o.d(strF0);
            if (wk5.n0.y(strF0, stringExtra2, false)) {
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "current remark contains recommend remark, len: " + strF0.length(), null);
                d1VarArr[0] = d1.f144669f;
            } else {
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "current remark does not contains recommend remark, len: " + strF0.length(), null);
                atomicInteger.incrementAndGet();
                if (strF0.length() > 0) {
                    zA = ModRemarkUI.f144649t.a(d3VarN, strF0 + ' ' + stringExtra2);
                } else {
                    zA = ModRemarkUI.f144649t.a(d3VarN, stringExtra2);
                }
                d1VarArr[0] = zA ? d1.f144668e : d1.f144670g;
                B3(atomicInteger);
            }
        }
        if (!(stringExtra3 == null || wk5.n0.K(stringExtra3))) {
            if (listG.contains(stringExtra3)) {
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "current phone contains recommend phone, len: " + listG.size(), null);
                d1VarArr[1] = d1.f144669f;
            } else {
                atomicInteger.incrementAndGet();
                List listO = ph5.n0.O(ph5.n0.s0(listG, stringExtra3));
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "current phone does not contains recommend phone, len: " + listG.size() + ", newLen: " + listO.size(), null);
                d1VarArr[1] = ModPhoneUI.f144648r.a(d3VarN, listO) ? d1.f144668e : d1.f144670g;
                B3(atomicInteger);
            }
        }
        if (stringExtra4 != null && !wk5.n0.K(stringExtra4)) {
            z16 = false;
        }
        if (!z16) {
            atomicInteger.incrementAndGet();
            m2.j("MicroMsg.RecommendRemarkSaveUIC", "downloading recommend image", null);
            com.tencent.mm.plugin.profile.j1.f144791a.g(d3VarN, new LifecycleScope("MicroMsg.BaseRemarkUI", getActivity(), 0, 4, null), new f1(this), new h1(stringExtra, stringExtra4, this, atomicInteger, d3VarN));
        }
        B3(atomicInteger);
        m2.j("MicroMsg.RecommendRemarkSaveUIC", "save recommend sync process end", null);
    }
}

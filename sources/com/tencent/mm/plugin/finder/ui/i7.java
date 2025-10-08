package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;

/* loaded from: classes2.dex */
public final class i7 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveFeedUI f121679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f121680b;

    public i7(FinderImmersiveFeedUI finderImmersiveFeedUI, long j16) {
        this.f121679a = finderImmersiveFeedUI;
        this.f121680b = j16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderObject finderObject;
        FinderImmersiveFeedUI finderImmersiveFeedUI = this.f121679a;
        Intent intent = finderImmersiveFeedUI.getIntent();
        String sessionBuffer = null;
        String strValueOf = String.valueOf(intent != null ? intent.getStringExtra("key_extra_info") : null);
        if (ym5.l.e(strValueOf)) {
            strValueOf = rz.m.f350841a;
        }
        oh5.l[] lVarArr = new oh5.l[8];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        lVarArr[3] = new oh5.l("extra_info", strValueOf);
        Intent intent2 = finderImmersiveFeedUI.getIntent();
        lVarArr[4] = new oh5.l("enter_source_info", String.valueOf(intent2 != null ? intent2.getStringExtra("key_enter_source_info") : null));
        long j16 = this.f121680b;
        lVarArr[5] = new oh5.l("feed_id", ah0.v.t(j16));
        lVarArr[6] = new oh5.l("media_type", Integer.valueOf(finderImmersiveFeedUI.f120917q));
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (finderItemH != null && (finderObject = finderItemH.getFinderObject()) != null) {
            sessionBuffer = finderObject.getSessionBuffer();
        }
        lVarArr[7] = new oh5.l("session_buffer", sessionBuffer);
        return ph5.c1.j(lVarArr);
    }
}

package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;
import wq4.bj1;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class sp implements zb5.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f125026a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f125027b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tp f125028c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f125029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f125030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f125031f;

    public sp(FinderObject finderObject, int i16, tp tpVar, long j16, String str, Intent intent) {
        this.f125026a = finderObject;
        this.f125027b = i16;
        this.f125028c = tpVar;
        this.f125029d = j16;
        this.f125030e = str;
        this.f125031f = intent;
    }

    @Override // zb5.d0
    public void b(FinderObject finderObject) {
        bj1 bj1Var;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        FinderObject finderObject2 = this.f125026a;
        if (finderObject2 != null && finderObject2.getLiveInfo() == null) {
            finderObject2.setLiveInfo(finderObject.getLiveInfo());
        }
        dz0.d2 d2Var = (dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class));
        int i16 = this.f125027b;
        d2Var.ic(finderObject, i16);
        tp tpVar = this.f125028c;
        String name = tpVar.f125103a.getClass().getName();
        FinderObject finderObject3 = finderObject2 == null ? finderObject : finderObject2;
        tp tpVar2 = this.f125028c;
        tpVar.d(name, finderObject3, tpVar2.f125105c, tpVar2.f125106d, this.f125029d, this.f125030e);
        FinderContact contact = finderObject.getContact();
        if (contact != null && contact.getLiveStatus() == 1) {
            Context context = tpVar2.f125103a;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[9];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(finderObject.getId()));
            jp1 liveInfo = finderObject.getLiveInfo();
            lVarArr[1] = new oh5.l("live_id", liveInfo != null ? ah0.v.t(liveInfo.getLong(0)) : null);
            lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(i16));
            FinderContact contact2 = finderObject.getContact();
            lVarArr[3] = new oh5.l("finder_username", contact2 != null ? contact2.getUsername() : null);
            lVarArr[4] = new oh5.l("session_buffer", finderObject.getSessionBuffer());
            lVarArr[5] = new oh5.l("behaviour_session_id", al2VarJ3.getString(1));
            lVarArr[6] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
            yc2.s1 s1Var = yc2.s1.f434493e;
            lVarArr[7] = new oh5.l("live_enter_status", 1L);
            lVarArr[8] = new oh5.l("share_username", "");
            ((kq1.a) vVar).hc("finder_feed_living_label_click", null, ph5.c1.j(lVarArr), 26236);
        }
        jp1 liveInfo2 = finderObject.getLiveInfo();
        int integer = liveInfo2 != null ? liveInfo2.getInteger(42) : 0;
        Intent intent = this.f125031f;
        intent.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", integer);
        jp1 liveInfo3 = finderObject.getLiveInfo();
        if (liveInfo3 == null || (bj1Var = (bj1) liveInfo3.getCustom(45)) == null) {
            return;
        }
        intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class rp implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98778b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f98779c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f98780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f98781e;

    public rp(c75.s0 s0Var, sf2.r1 r1Var, int i16, boolean z16, long j16) {
        this.f98777a = s0Var;
        this.f98778b = r1Var;
        this.f98779c = i16;
        this.f98780d = z16;
        this.f98781e = j16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[8];
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", strC);
        Context context = this.f98777a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[1] = new oh5.l("comment_scene", Integer.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m));
        sf2.r1 r1Var = this.f98778b;
        lVarArr[2] = new oh5.l("feed_id", ah0.v.t(r1Var.getFeedObject().getId()));
        lVarArr[3] = new oh5.l("feed_location_id", Integer.valueOf(this.f98779c));
        bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
        lVarArr[4] = new oh5.l("recommend_reason", flow_card_recommand_reason != null ? flow_card_recommand_reason.getString(0) : null);
        lVarArr[5] = new oh5.l("follow_type", Integer.valueOf(this.f98780d ? 1 : 0));
        lVarArr[6] = new oh5.l("session_buffer", r1Var.getFeedObject().getFeedObject().getSessionBuffer());
        lVarArr[7] = new oh5.l("pagein_feedid", ah0.v.t(this.f98781e));
        return ph5.c1.j(lVarArr);
    }
}

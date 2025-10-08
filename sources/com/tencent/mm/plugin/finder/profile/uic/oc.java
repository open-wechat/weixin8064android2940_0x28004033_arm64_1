package com.tencent.mm.plugin.finder.profile.uic;

import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class oc implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f117196a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f117197b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f117198c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f117199d;

    public oc(al2 al2Var, long j16, int i16, String str) {
        this.f117196a = al2Var;
        this.f117197b = j16;
        this.f117198c = i16;
        this.f117199d = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[8];
        al2 al2Var = this.f117196a;
        lVarArr[0] = new oh5.l("behaviour_session_id", al2Var != null ? al2Var.getString(0) : null);
        lVarArr[1] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[3] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        lVarArr[4] = new oh5.l("ref_commentscene", al2Var != null ? Integer.valueOf(al2Var.getInteger(7)) : null);
        lVarArr[5] = new oh5.l("source_feedid", ah0.v.t(this.f117197b));
        lVarArr[6] = new oh5.l("source_feed_commentScene", Integer.valueOf(this.f117198c));
        lVarArr[7] = new oh5.l("source_feed_sessionbuffer", this.f117199d);
        return ph5.c1.j(lVarArr);
    }
}

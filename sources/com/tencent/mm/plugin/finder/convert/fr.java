package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class fr implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f97800a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97801b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f97802c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f97803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f97804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f97805f;

    public fr(long j16, BaseFinderFeed baseFinderFeed, int i16, String str, String str2, al2 al2Var) {
        this.f97800a = j16;
        this.f97801b = baseFinderFeed;
        this.f97802c = i16;
        this.f97803d = str;
        this.f97804e = str2;
        this.f97805f = al2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(this.f97800a));
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(this.f97801b.getItemId()));
        lVarArr[2] = new oh5.l("profile_feed_index", Integer.valueOf(this.f97802c));
        lVarArr[3] = new oh5.l("source_feed_sessionbuffer", this.f97803d);
        lVarArr[4] = new oh5.l("session_buffer", this.f97804e);
        al2 al2Var = this.f97805f;
        lVarArr[5] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[6] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[7] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        return ph5.c1.j(lVarArr);
    }
}

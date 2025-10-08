package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.CheckBox;
import org.json.JSONException;
import wq4.l06;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class l00 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f112385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p00 f112386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f112387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f112388g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CheckBox f112389h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f112390i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f112391m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f112392n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f112393o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f112394p;

    public l00(ok1 ok1Var, p00 p00Var, String str, boolean z16, CheckBox checkBox, String str2, String str3, com.tencent.mm.plugin.finder.live.plugin.i iVar, boolean z17, Context context) {
        this.f112385d = ok1Var;
        this.f112386e = p00Var;
        this.f112387f = str;
        this.f112388g = z16;
        this.f112389h = checkBox;
        this.f112390i = str2;
        this.f112391m = str3;
        this.f112392n = iVar;
        this.f112393o = z17;
        this.f112394p = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        l06 l06Var;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        ok1 ok1Var = this.f112385d;
        yc2.p0.sd(p0Var, 13, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
        p00 p00Var = this.f112386e;
        if (p00Var != null) {
            p00Var.a(true);
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = this.f112387f;
        if (this.f112388g) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_TEAM_START_LIVE_CHECKED_BOOLEAN_SYNC;
            CheckBox checkBox = this.f112389h;
            r2VarD.x(y2Var, Boolean.valueOf(checkBox.isChecked()));
            if (checkBox.isChecked()) {
                String string = (ok1Var == null || (l06Var = (l06) ok1Var.getCustom(16)) == null) ? null : l06Var.getString(1);
                if (string == null) {
                    string = "";
                }
                h0Var.f292782d = string;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "jumpGame " + this.f112390i + ", " + this.f112391m + ", launchParams:" + ((String) h0Var.f292782d), null);
        ah0.v.J(null, new k00(this.f112391m, h0Var, this.f112392n, this.f112393o, this.f112394p, this.f112390i));
    }
}

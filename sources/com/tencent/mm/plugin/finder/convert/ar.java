package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ar implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f97392a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.e5 f97393b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f97394c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97395d;

    public ar(al2 al2Var, sf2.e5 e5Var, String str, c75.s0 s0Var) {
        this.f97392a = al2Var;
        this.f97393b = e5Var;
        this.f97394c = str;
        this.f97395d = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        String string3;
        oh5.l[] lVarArr = new oh5.l[7];
        String str2 = "";
        al2 al2Var = this.f97392a;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2Var == null || (string2 = al2Var.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string2);
        if (al2Var != null && (string3 = al2Var.getString(0)) != null) {
            str2 = string3;
        }
        lVarArr[2] = new oh5.l("behaviour_session_id", str2);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0));
        lVarArr[4] = new oh5.l("music_id", this.f97393b.f355333f.f403761d);
        lVarArr[5] = new oh5.l("finder_username", this.f97394c);
        lVarArr[6] = new oh5.l("profile_tab_name", this.f97395d.f20431e.getResources().getString(R.string.ey7));
        return ph5.c1.j(lVarArr);
    }
}

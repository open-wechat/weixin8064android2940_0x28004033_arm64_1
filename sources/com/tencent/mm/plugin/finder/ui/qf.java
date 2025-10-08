package com.tencent.mm.plugin.finder.ui;

import java.util.Map;
import wq4.al2;

/* loaded from: classes9.dex */
public final class qf implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ al2 f122020a;

    /* renamed from: b */
    public final /* synthetic */ FinderSettingInfoUI f122021b;

    public qf(al2 al2Var, FinderSettingInfoUI finderSettingInfoUI) {
        this.f122020a = al2Var;
        this.f122021b = finderSettingInfoUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        al2 al2Var = this.f122020a;
        return ph5.c1.j(new oh5.l("behaviour_session_id", al2Var.getString(0)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2Var.getInteger(5))), new oh5.l("ref_commentscene", Integer.valueOf(al2Var.getInteger(7))), new oh5.l("finder_username", this.f122021b.f121082e));
    }
}

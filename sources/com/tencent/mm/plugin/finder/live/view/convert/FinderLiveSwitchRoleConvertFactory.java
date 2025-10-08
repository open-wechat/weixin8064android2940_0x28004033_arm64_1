package com.tencent.mm.plugin.finder.live.view.convert;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import di5.a;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qd2.c;
import qd2.h;
import qd2.j;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B/\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvertFactory;", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "Lkotlin/Function1;", "Loh5/f0;", "onSwitchRole", "Ldi5/l;", "getOnSwitchRole", "()Ldi5/l;", "setOnSwitchRole", "(Ldi5/l;)V", "Lkotlin/Function0;", "onAddRole", "Ldi5/a;", "getOnAddRole", "()Ldi5/a;", "setOnAddRole", "(Ldi5/a;)V", "<init>", "(Ldi5/l;Ldi5/a;)V", "Companion", "qd2/j", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveSwitchRoleConvertFactory implements s {
    public static final int ADD_ROLE = 2;
    public static final j Companion = new j(null);
    public static final int SWITCH_ROLE = 1;
    private a onAddRole;
    private l onSwitchRole;

    public FinderLiveSwitchRoleConvertFactory() {
        this(null, null, 3, null);
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return type != 1 ? type != 2 ? new l2() : new c(this.onAddRole) : new h(this.onSwitchRole);
    }

    public final a getOnAddRole() {
        return this.onAddRole;
    }

    public final l getOnSwitchRole() {
        return this.onSwitchRole;
    }

    public final void setOnAddRole(a aVar) {
        o.g(aVar, "<set-?>");
        this.onAddRole = aVar;
    }

    public final void setOnSwitchRole(l lVar) {
        this.onSwitchRole = lVar;
    }

    public FinderLiveSwitchRoleConvertFactory(l lVar, a onAddRole) {
        o.g(onAddRole, "onAddRole");
        this.onSwitchRole = lVar;
        this.onAddRole = onAddRole;
    }

    public /* synthetic */ FinderLiveSwitchRoleConvertFactory(l lVar, a aVar, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : lVar, (i16 & 2) != 0 ? qd2.i.f335591d : aVar);
    }
}

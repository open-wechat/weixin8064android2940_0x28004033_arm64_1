package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.nf1;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f109073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f109074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f109075f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f109076g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(l3 l3Var, xd2.b bVar, boolean z16, boolean z17, boolean z18) {
        super(2);
        this.f109073d = l3Var;
        this.f109074e = z16;
        this.f109075f = z17;
        this.f109076g = z18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        l3 l3Var = this.f109073d;
        if (num != null && num.intValue() == 0) {
            l3.w1(l3Var, 3);
            xd2.b bVar = l3Var.S;
            nf1 nf1Var = bVar != null ? bVar.f422630u : null;
            if (nf1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "shouldShowAutoGenWidget:autoGenReplayOption is null, return false", null);
            } else {
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("FINDER_LIVE_MMKV");
                boolean z16 = nf1Var.getInteger(0) == 1 && kotlin.jvm.internal.o.b(r4VarH != null ? Boolean.valueOf(r4VarH.getBoolean("HAS_SHOW_AUTO_GEN_REPLAY_ID", false)) : null, Boolean.FALSE);
                nf1Var.getInteger(0);
                z = z16;
            }
            ViewGroup viewGroup = l3Var.f3734d;
            if (z) {
                StringBuilder sb6 = new StringBuilder("showSetAutoReplayGenWidget() called with: needDanmu=");
                boolean z17 = this.f109074e;
                sb6.append(z17);
                sb6.append(", onlyMember=");
                boolean z18 = this.f109075f;
                sb6.append(z18);
                sb6.append(", genHighlight=");
                boolean z19 = this.f109076g;
                sb6.append(z19);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", sb6.toString(), null);
                if (l3Var.V == null) {
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    l3Var.V = new com.tencent.mm.plugin.finder.live.widget.x7(context, new g3(l3Var, z17, z18, z19));
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "showSetAutoReplayGenWidget", null);
                com.tencent.mm.plugin.finder.live.widget.x7 x7Var = l3Var.V;
                if (x7Var != null) {
                    x7Var.u();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "shouldShowAutoGenWidget returned false, skipping widget display", null);
            }
            String string = viewGroup.getContext().getResources().getString(R.string.nms);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Context context2 = viewGroup.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        } else {
            if (str == null || str.length() == 0) {
                String string2 = l3Var.f3734d.getContext().getResources().getString(R.string.e6x);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                Context context3 = l3Var.f3734d.getContext();
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context3);
                b4Var2.f198353c = string2;
                b4Var2.c();
            }
        }
        return oh5.f0.f319900a;
    }
}

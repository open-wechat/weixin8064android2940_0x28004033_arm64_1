package com.tencent.mm.ui.mmec;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import d50.k;
import dz0.w6;
import g63.i;
import gy.c;
import i25.b;
import kotlin.Metadata;
import ox.g2;
import pp2.f5;
import pp2.z8;
import s65.a1;
import ty.a;
import wq4.kr2;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/mmec/NewCardPackageTipPreference;", "Lcom/tencent/mm/ui/FinderIconViewTipPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NewCardPackageTipPreference extends FinderIconViewTipPreference {
    public NewCardPackageTipPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.FinderIconViewTipPreference, com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.ui.base.preference.NormalIconPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        viewG.post(new b(this));
        c cVarDa = ((a) ((g2) n0.c(g2.class))).da();
        if (cVarDa.f257000c && cVarDa.f256998a == 2) {
            m2.j("NewCardPackageTipPreference", "[onCreateView] preloadEnvForMiniProgram...", null);
            ((h4) n0.c(h4.class)).ng(r5.H);
        }
        a1.h(viewG, new i25.c(this));
        return viewG;
    }

    public final void e1(int i16) {
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        ra raVarI0 = z8VarKe.I0("Card.Entrance.Left");
        kr2 kr2VarG0 = z8VarKe.G0("Card.Entrance.Left");
        if (raVarI0 != null && kr2VarG0 != null) {
            ((i) ((k) n0.c(k.class))).da(i16, raVarI0, kr2VarG0);
        }
        ra raVarI02 = z8VarKe.I0("Card.Entrance.Right");
        kr2 kr2VarG02 = z8VarKe.G0("Card.Entrance.Right");
        if (raVarI02 != null && kr2VarG02 != null) {
            ((i) ((k) n0.c(k.class))).da(i16, raVarI02, kr2VarG02);
        }
        StringBuilder sb6 = new StringBuilder("[report] action=");
        sb6.append(i16);
        sb6.append(" leftShowInfo=");
        sb6.append(kr2VarG0 != null);
        sb6.append(" rightShowInfo=");
        sb6.append(kr2VarG02 != null);
        m2.j("NewCardPackageTipPreference", sb6.toString(), null);
    }

    public NewCardPackageTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    public NewCardPackageTipPreference(Context context) {
        super(context, null);
    }
}

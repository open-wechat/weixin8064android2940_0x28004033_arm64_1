package com.tencent.mm.plugin.finder.profile;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC;
import com.tencent.mm.plugin.finder.profile.uic.g4;
import com.tencent.mm.plugin.finder.profile.uic.i0;
import com.tencent.mm.plugin.finder.profile.uic.lb;
import com.tencent.mm.plugin.finder.profile.uic.y5;
import com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment;
import java.util.Set;
import kotlin.Metadata;
import pp2.n7;
import vi2.p4;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileUIFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderReportFragment;", "Lr52/c;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileUIFragment extends FinderReportFragment implements r52.c {

    /* renamed from: n, reason: collision with root package name */
    public final Set f116373n = ph5.z.y0(new Class[]{FinderProfileTabUIC.class, i0.class, lb.class, g4.class, d05.a0.a(kotlin.jvm.internal.i0.a(n7.class)), y5.class, com.tencent.mm.plugin.finder.viewmodel.component.l.class, p4.class, xo2.f.class, FinderProfileUiStyleUIC.class});

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O, reason: from getter */
    public Set getF116373n() {
        return this.f116373n;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment
    public int X() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("finder_username") : null;
        kotlin.jvm.internal.o.d(string);
        Bundle arguments2 = getArguments();
        boolean z16 = false;
        Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("KEY_FINDER_SELF_FLAG", false)) : null;
        kotlin.jvm.internal.o.d(boolValueOf);
        boolean zBooleanValue = boolValueOf.booleanValue();
        Context context = getContext();
        if (kotlin.jvm.internal.o.b(string, context != null ? np2.c.e(context) : null) && zBooleanValue) {
            z16 = true;
        }
        return z16 ? 33 : 32;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment
    public int Y() {
        return 3;
    }
}

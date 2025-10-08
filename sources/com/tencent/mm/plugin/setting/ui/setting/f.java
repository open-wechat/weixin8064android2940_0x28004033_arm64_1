package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import java.util.Set;

/* loaded from: classes7.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f151548d;

    /* renamed from: e */
    public final /* synthetic */ tt.d0 f151549e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, tt.d0 d0Var) {
        super(0);
        this.f151548d = z16;
        this.f151549e = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f151548d) {
            Set<b> set = g.f151588e;
            kotlin.jvm.internal.o.f(set, "access$getStatusProviders$p(...)");
            for (b bVar : set) {
                g gVar = g.f151584a;
                kotlin.jvm.internal.o.d(bVar);
                tt.d0 d0Var = this.f151549e;
                kotlin.jvm.internal.o.d(d0Var);
                int iA = d0Var.f366882c == tt.f0.f366894n ? com.tencent.mm.sdk.platformtools.a3.a(R.color.adg) : g.f151585b;
                boolean z16 = ((ut.o1) g.f151589f).f375512f;
                String str = d0Var.f366883d;
                if (z16) {
                    bVar.b(str, Integer.valueOf(iA));
                } else {
                    bVar.b(str + ' ' + d0Var.f366884e + '%', Integer.valueOf(iA));
                }
            }
        } else {
            Set<b> set2 = g.f151588e;
            kotlin.jvm.internal.o.f(set2, "access$getStatusProviders$p(...)");
            for (b bVar2 : set2) {
                g gVar2 = g.f151584a;
                kotlin.jvm.internal.o.d(bVar2);
                gVar2.b(bVar2);
            }
        }
        return oh5.f0.f319900a;
    }
}

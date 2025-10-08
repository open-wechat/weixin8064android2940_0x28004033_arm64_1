package com.tencent.mm.plugin.finder.live.ui.at;

import android.content.Context;
import com.tencent.mm.storage.d3;
import rg0.j1;

/* loaded from: classes.dex */
public final class g extends o {
    public final String D;
    public final oh5.g E;
    public final oh5.g F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String groupId, Context context, Boolean bool, com.tencent.mm.plugin.finder.ui.at.a callback) {
        super(context, bool, callback);
        kotlin.jvm.internal.o.g(groupId, "groupId");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.D = groupId;
        this.E = oh5.h.a(new e(this));
        this.F = oh5.h.a(new f(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.ui.at.o, com.tencent.mm.plugin.finder.ui.at.k
    public c75.s C() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.live.ui.at.FinderLiveAtGroupMemberDialog$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != 2 ? type != 4 ? new j(this.this$0.f121219r) : new p(this.this$0.f121219r) : new t(this.this$0.f121219r);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.live.ui.at.o, com.tencent.mm.plugin.finder.ui.at.k
    public String D(d3 ct5) {
        kotlin.jvm.internal.o.g(ct5, "ct");
        String strI0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.D).I0(ct5.h1());
        if (strI0.length() == 0) {
            strI0 = ct5.k2();
        }
        kotlin.jvm.internal.o.d(strI0);
        return strI0;
    }

    @Override // com.tencent.mm.plugin.finder.live.ui.at.o, com.tencent.mm.plugin.finder.ui.at.k
    public qb3.a F() {
        return (qb3.a) ((oh5.n) this.E).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.ui.at.o, com.tencent.mm.plugin.finder.ui.at.k
    public qb3.b G() {
        return (FinderLiveAtGroupSearchDataSource) ((oh5.n) this.F).getValue();
    }
}

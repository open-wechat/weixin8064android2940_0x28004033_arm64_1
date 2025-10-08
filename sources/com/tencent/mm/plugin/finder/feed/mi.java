package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class mi extends r0 {

    /* renamed from: q */
    public final s65.q1 f101512q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi(MMActivity context, ji presenter, int i16, int i17) {
        super(context, presenter, i16, i17, false);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f101512q = new ki(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new li(this));
    }

    public s65.q1 u() {
        return this.f101512q;
    }

    public void v(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }
}

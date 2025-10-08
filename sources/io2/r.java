package io2;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLinearLayoutManager f271739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(FinderLinearLayoutManager finderLinearLayoutManager) {
        super(0);
        this.f271739d = finderLinearLayoutManager;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLinearLayoutManager finderLinearLayoutManager = this.f271739d;
        Context context = finderLinearLayoutManager.f124612v;
        if (context != null) {
            return new q(finderLinearLayoutManager, context);
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }
}

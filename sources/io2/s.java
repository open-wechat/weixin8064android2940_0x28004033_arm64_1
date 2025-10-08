package io2;

import android.content.Context;
import android.view.ViewConfiguration;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLinearLayoutManager f271740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(FinderLinearLayoutManager finderLinearLayoutManager) {
        super(0);
        this.f271740d = finderLinearLayoutManager;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f271740d.f124612v;
        if (context != null) {
            return Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }
}

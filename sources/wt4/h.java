package wt4;

import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import xc3.p;

/* loaded from: classes6.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f417240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View view) {
        super(1);
        this.f417240d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMBaseAccessibilityConfig it = (MMBaseAccessibilityConfig) obj;
        o.g(it, "it");
        xc3.q qVarA = i.a(i.f417241a, this.f417240d, it);
        return qVarA == null ? Boolean.FALSE : Boolean.valueOf(p.f422362f.a(qVarA.f422375a));
    }
}

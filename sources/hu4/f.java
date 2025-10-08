package hu4;

import com.tencent.mm.sns_compose.SnsWithTaUI;
import com.tencent.mm.sns_compose.page.p1;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsWithTaUI f265253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SnsWithTaUI snsWithTaUI) {
        super(0);
        this.f265253d = snsWithTaUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsWithTaUI activity = this.f265253d;
        o.g(activity, "activity");
        return (p1) z.f207384a.a(activity).a(p1.class);
    }
}

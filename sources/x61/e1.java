package x61;

import android.content.Context;
import android.os.Build;
import java.util.Map;

/* loaded from: classes8.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f420929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(boolean z16) {
        super(2);
        this.f420929d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (context != null) {
            outRes.put("notificationAuthorized", i1.a(j1.f420946b, (!this.f420929d || Build.VERSION.SDK_INT < 28) ? new s3.l1(context).a() : f0.f420937p.get()));
        }
        return oh5.f0.f319900a;
    }
}

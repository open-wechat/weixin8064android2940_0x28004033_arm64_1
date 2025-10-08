package x61;

import android.content.Context;
import java.util.Map;

/* loaded from: classes8.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f420928d = new d1();

    public d1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (context != null) {
            outRes.put("microphoneAuthorized", i1.a(j1.f420946b, ue.u.b(context, null, "android.permission.RECORD_AUDIO")));
        }
        return oh5.f0.f319900a;
    }
}

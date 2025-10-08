package x61;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f420956d = new n1();

    public n1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        Map outRes = (Map) obj2;
        kotlin.jvm.internal.o.g(outRes, "outRes");
        if (context == null) {
            context = a3.f181960a;
        }
        outRes.put("deviceOrientation", 2 == context.getResources().getConfiguration().orientation ? "landscape" : "portrait");
        return oh5.f0.f319900a;
    }
}

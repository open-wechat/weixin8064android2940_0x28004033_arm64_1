package xj2;

import java.util.ArrayList;
import java.util.Iterator;
import qb2.wd;

/* loaded from: classes3.dex */
public final class x0 implements wd {

    /* renamed from: a */
    public final /* synthetic */ k1 f424247a;

    public x0(k1 k1Var) {
        this.f424247a = k1Var;
    }

    public void a(String sdkUserId, float f16, String gestureId, String randomId, float f17, float f18, float f19, float f26, String giftComboId, String giftSoundId) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(gestureId, "gestureId");
        kotlin.jvm.internal.o.g(randomId, "randomId");
        kotlin.jvm.internal.o.g(giftComboId, "giftComboId");
        kotlin.jvm.internal.o.g(giftSoundId, "giftSoundId");
        Iterator it = ((ArrayList) this.f424247a.f424162a).iterator();
        while (it.hasNext()) {
            ((di5.b) it.next()).S(sdkUserId, Float.valueOf(f16), gestureId, randomId, Float.valueOf(f17), Float.valueOf(f18), Float.valueOf(f19), Float.valueOf(f26), giftComboId, giftSoundId);
        }
    }
}

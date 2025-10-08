package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f323802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r0 r0Var, di5.l lVar, String str) {
        super(0);
        this.f323801d = r0Var;
        this.f323802e = lVar;
        this.f323803f = str;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323801d;
        if ((r0Var.f323893n & 1) != 0) {
            m2.s(r0Var.f323899t, "evaluate in wrong status " + r0Var.f323893n + " , discard event", null);
        } else {
            String str = r0Var.f323881b;
            String str2 = this.f323803f;
            di5.l lVar = this.f323802e;
            if (lVar != null) {
                HashMap map = r0Var.f323891l;
                int i16 = r0Var.f323892m + 1;
                r0Var.f323892m = i16;
                map.put(Integer.valueOf(i16), lVar);
                e4 e4Var = r0Var.f323900u;
                if (e4Var != null) {
                    e4Var.e7(str, str2, r0Var.f323892m);
                }
            } else {
                e4 e4Var2 = r0Var.f323900u;
                if (e4Var2 != null) {
                    e4Var2.e7(str, str2, 0);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

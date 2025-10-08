package v52;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s1 f378606d;

    /* renamed from: e */
    public final /* synthetic */ boolean f378607e;

    /* renamed from: f */
    public final /* synthetic */ Context f378608f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(s1 s1Var, boolean z16, Context context) {
        super(0);
        this.f378606d = s1Var;
        this.f378607e = z16;
        this.f378608f = context;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f378606d;
        if (((ArrayList) s1Var.f378647n).size() >= 2) {
            com.tencent.mm.sdk.platformtools.m2.j(s1Var.f378646m, "checkProduceVisitorView: do not need to produce, view size = " + ((ArrayList) s1Var.f378647n).size(), null);
        } else {
            boolean z16 = this.f378607e;
            Context context = this.f378608f;
            if (z16) {
                ah0.v.T(0L, new o1(s1Var, context));
            } else {
                s1.v(s1Var, context);
            }
        }
        return oh5.f0.f319900a;
    }
}

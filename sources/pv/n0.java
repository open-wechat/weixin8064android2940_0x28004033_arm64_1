package pv;

import kotlin.Result;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f330940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f330941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(kotlinx.coroutines.q qVar, kotlinx.coroutines.x0 x0Var) {
        super(1);
        this.f330940d = qVar;
        this.f330941e = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (((kotlinx.coroutines.r) this.f330940d).m() && kotlinx.coroutines.y0.h(this.f330941e)) {
            kotlinx.coroutines.q qVar = this.f330940d;
            kotlinx.coroutines.x0 x0Var = this.f330941e;
            synchronized (qVar) {
                try {
                    kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) qVar;
                    if (rVar.m() && kotlinx.coroutines.y0.h(x0Var)) {
                        rVar.resumeWith(value);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("FlutterBizGetPOIHelper", "Callback exception: " + e16.getMessage(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

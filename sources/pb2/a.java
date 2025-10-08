package pb2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.o2;
import oh5.f0;
import zd2.g6;

/* loaded from: classes3.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f326351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(o oVar) {
        super(1);
        this.f326351d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g6 g6Var;
        e1 e1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o oVar = this.f326351d;
        m2.j(oVar.f326379m, "checkShowLotteryResult notify close: " + zBooleanValue, null);
        if (zBooleanValue && (g6Var = oVar.f326386t) != null && (e1Var = g6Var.f443808d) != null) {
            o2.a(e1Var, null, 1, null);
        }
        return f0.f319900a;
    }
}

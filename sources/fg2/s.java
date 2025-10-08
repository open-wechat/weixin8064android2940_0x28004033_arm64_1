package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import pp2.k4;
import pp2.q6;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f229155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f229157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i0 i0Var, int i16, k4 k4Var) {
        super(1);
        this.f229155d = i0Var;
        this.f229156e = i16;
        this.f229157f = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        boolean z16 = i0.L;
        i0 i0Var = this.f229155d;
        m2.j(i0Var.t(), "switchCompleteCallback: result=" + iIntValue, null);
        if (iIntValue == -1) {
            i0Var.J(this.f229156e);
        }
        ((q6) this.f229157f).setFluentSwitchCompleteCallback(null);
        return oh5.f0.f319900a;
    }
}

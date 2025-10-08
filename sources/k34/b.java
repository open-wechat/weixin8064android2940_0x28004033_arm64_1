package k34;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l23.a0;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicSclViewContainer f286076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f286077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f286078f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MagicSclViewContainer magicSclViewContainer, c cVar, a0 a0Var) {
        super(0);
        this.f286076d = magicSclViewContainer;
        this.f286077e = cVar;
        this.f286078f = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 data = this.f286078f;
        MagicSclViewContainer magicSclViewContainer = this.f286076d;
        cl0.a f64667e = magicSclViewContainer.getF64667e();
        c cVar = this.f286077e;
        if (f64667e == null) {
            m2.s("MicroMsg.MBBaseOperateCoverViewJsApi", "MagicCardCustomViewContainer null", null);
            cVar.u("coverView null");
        } else {
            try {
                cVar.getClass();
                o.g(data, "data");
                cVar.v(data, magicSclViewContainer, data.getInt("viewId"));
            } catch (JSONException unused) {
                m2.s("MicroMsg.MBBaseOperateCoverViewJsApi", "invalid viewId", null);
                cVar.u("invalid viewId");
            }
        }
        return f0.f319900a;
    }
}

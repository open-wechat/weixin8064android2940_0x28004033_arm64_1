package bs0;

import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final /* synthetic */ class m extends kotlin.jvm.internal.m implements di5.a {
    public m(Object obj) {
        super(0, obj, d0.class, "performNext", "performNext()V", 0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        d0 d0Var = (d0) this.receiver;
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "performNext music: " + d0Var.J3(), null);
        boolean z16 = d0Var.K3().f65664f;
        l7 l7Var = d0Var.f17610y;
        if (z16) {
            if (d0Var.P3(l7Var)) {
                kotlinx.coroutines.l.d(d0Var.getMainScope(), null, null, new as0.o(d0Var, null), 3, null);
            } else {
                d0Var.N3(false, "");
                d0Var.getContext().finish();
            }
        } else if (d0Var.J3() || d0Var.P3(l7Var)) {
            kotlinx.coroutines.l.d(d0Var.getMainScope(), null, null, new as0.o(d0Var, null), 3, null);
        } else {
            d0Var.M3();
        }
        return oh5.f0.f319900a;
    }
}

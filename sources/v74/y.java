package v74;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.f00;
import oh5.f0;
import vj.a9;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f380085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TingMemberShipSubscribeRequest f380086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f380087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f380088g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a9 f380089h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r3 r3Var, TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, z zVar, Context context, a9 a9Var) {
        super(1);
        this.f380085d = r3Var;
        this.f380086e = tingMemberShipSubscribeRequest;
        this.f380087f = zVar;
        this.f380088g = context;
        this.f380089h = a9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f00 f00Var = (f00) obj;
        this.f380085d.dismiss();
        a9 a9Var = this.f380089h;
        if (f00Var != null) {
            TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = this.f380086e;
            tingMemberShipSubscribeRequest.f50564e = f00Var;
            this.f380087f.e((FragmentActivity) this.f380088g, tingMemberShipSubscribeRequest, f00Var, a9Var);
        } else {
            m2.e("MicroMsg.TingMembershipHelper", "startMembershipSubscribe fetchJoinInfo failed", null);
            if (a9Var != null) {
                a9Var.a(new ga(ia.f383106f, null));
            }
        }
        return f0.f319900a;
    }
}

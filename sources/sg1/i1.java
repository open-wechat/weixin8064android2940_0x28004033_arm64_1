package sg1;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.g70;
import gf5.h70;

/* loaded from: classes7.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.z f355848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(gf5.z zVar) {
        super(0);
        this.f355848d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = i0.f355834a;
        gf5.z statusModel = this.f355848d;
        kotlin.jvm.internal.o.g(statusModel, "statusModel");
        if (statusModel.b() == h70.NOTIFY_CODE_PREPARE_DONE) {
            String str = statusModel.f246509h[2] ? statusModel.f246506e : "";
            try {
                g70 g70Var = new g70();
                g70Var.parseFrom(Base64.decode(str, 0));
                i0.f355841h = g70Var;
            } catch (Exception e16) {
                m2.e("MM.Mig.MigrationGlobalHolder", "Fail to parse: status=" + statusModel.b() + ", extra=" + str + ", exception=" + e16, null);
            }
        } else {
            i0.f355838e = statusModel;
            i0Var.h();
            if (statusModel.b() == h70.NOTIFY_CODE_NONE) {
                i0Var.a();
            }
        }
        return oh5.f0.f319900a;
    }
}

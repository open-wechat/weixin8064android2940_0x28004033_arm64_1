package gc5;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.iam_scan.g0 f237433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f237434e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(com.tencent.wechat.aff.iam_scan.g0 g0Var, v vVar) {
        super(0);
        this.f237433d = g0Var;
        this.f237434e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = new Bundle();
        com.tencent.wechat.aff.iam_scan.g0 g0Var = this.f237433d;
        if (g0Var != null) {
            bundle.putFloat("param_zoom_ratio", g0Var.f202834d);
            v vVar = this.f237434e;
            hc5.b bVar = vVar.f237452m;
            if (bVar != null) {
                com.tencent.wechat.aff.iam_scan.f0 f0Var = vVar.f237443d;
                bVar.a(f0Var != null ? f0Var.f202820d : 0L, bundle);
            }
        }
        return oh5.f0.f319900a;
    }
}

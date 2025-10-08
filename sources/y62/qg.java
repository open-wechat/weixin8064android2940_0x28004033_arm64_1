package y62;

import android.os.Bundle;
import org.json.JSONException;
import wq4.ey3;

/* loaded from: classes3.dex */
public final class qg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f431537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ey3 f431538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f431539f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg(sg sgVar, ey3 ey3Var, Bundle bundle) {
        super(0);
        this.f431537d = sgVar;
        this.f431538e = ey3Var;
        this.f431539f = bundle;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        this.f431537d.X3(this.f431538e, this.f431539f);
        return oh5.f0.f319900a;
    }
}

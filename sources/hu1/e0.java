package hu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f265205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f265206b;

    public e0(h0 h0Var, Context context) {
        this.f265205a = h0Var;
        this.f265206b = context;
    }

    @Override // i40.f0
    public void fail() {
        h0 h0Var = this.f265205a;
        m2.j(h0Var.f265212j, "OpenLiteApp expose fail", null);
        h0Var.a(this.f265206b);
    }

    @Override // i40.f0
    public void success() {
        m2.j(this.f265205a.f265212j, "OpenLiteApp expose success", null);
    }
}

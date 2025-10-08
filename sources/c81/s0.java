package c81;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20781e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20782f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f20783g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f20784h;

    public s0(v0 v0Var, String str, String str2, Bundle bundle, boolean z16) {
        this.f20780d = v0Var;
        this.f20781e = str;
        this.f20782f = str2;
        this.f20783g = bundle;
        this.f20784h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f20781e;
        v0 v0Var = this.f20780d;
        try {
            v0Var.g0().M(str, this.f20782f, gj4.a.a(this.f20783g), this.f20784h);
        } catch (Exception e16) {
            m2.e(v0Var.C1(), "stubCallback.onHandleEnd(), callbackId:" + str + ", exception:" + e16, null);
        }
    }
}

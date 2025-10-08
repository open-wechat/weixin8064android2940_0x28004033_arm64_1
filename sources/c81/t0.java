package c81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20787e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20788f;

    public t0(v0 v0Var, int i16, String str) {
        this.f20786d = v0Var;
        this.f20787e = i16;
        this.f20788f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f20787e;
        v0 v0Var = this.f20786d;
        try {
            v0Var.z0(i16);
        } catch (Exception e16) {
            m2.e(v0Var.C1(), "stubCallback.setFontSizeCb(" + this.f20788f + '(' + i16 + ")), exception:" + e16, null);
        }
    }
}

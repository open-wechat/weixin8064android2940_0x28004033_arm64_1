package androidx.compose.ui.platform;

import android.content.Context;

/* loaded from: classes12.dex */
public final class x0 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6500a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f6501b;

    public x0(Context context, z0 z0Var) {
        this.f6500a = context;
        this.f6501b = z0Var;
    }

    @Override // j1.z1
    public void dispose() {
        this.f6500a.getApplicationContext().unregisterComponentCallbacks(this.f6501b);
    }
}

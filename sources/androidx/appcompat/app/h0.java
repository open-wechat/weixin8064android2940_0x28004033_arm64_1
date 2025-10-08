package androidx.appcompat.app;

import android.view.KeyEvent;

/* loaded from: classes12.dex */
public class h0 implements g4.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f5002d;

    public h0(i0 i0Var) {
        this.f5002d = i0Var;
    }

    @Override // g4.w
    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return this.f5002d.u(keyEvent);
    }
}

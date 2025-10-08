package j02;

import android.content.Context;
import bv4.w;
import m02.i;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w {

    /* renamed from: d, reason: collision with root package name */
    public volatile n02.b f275282d = null;

    /* renamed from: e, reason: collision with root package name */
    public volatile i f275283e = null;

    public i aa() {
        j1.b().c();
        if (this.f275283e == null) {
            synchronized (this) {
                if (this.f275283e == null) {
                    this.f275283e = new i();
                }
            }
        }
        return this.f275283e;
    }

    public n02.b da() {
        j1.b().c();
        if (this.f275282d == null) {
            synchronized (this) {
                if (this.f275282d == null) {
                    this.f275282d = new n02.b(j1.u().f345459f);
                }
            }
        }
        return this.f275282d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        aa();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (this.f275283e != null) {
            i iVar = this.f275283e;
            iVar.getClass();
            j1.n().d(iVar.f301654e);
            this.f275283e = null;
        }
    }
}

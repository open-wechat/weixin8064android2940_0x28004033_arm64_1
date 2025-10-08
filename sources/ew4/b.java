package ew4;

import android.app.Activity;
import android.view.ActionMode;
import android.view.MenuInflater;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f224405d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.b f224406e;

    /* renamed from: f, reason: collision with root package name */
    public MenuInflater f224407f;

    /* renamed from: g, reason: collision with root package name */
    public k0.b f224408g = null;

    public b(Activity activity) {
        this.f224405d = activity;
    }

    public abstract androidx.appcompat.app.b e();

    public MenuInflater f() {
        if (this.f224407f == null) {
            if (this.f224406e == null) {
                this.f224406e = e();
            }
            androidx.appcompat.app.b bVar = this.f224406e;
            if (bVar != null) {
                this.f224407f = new k0.j(bVar.m());
            } else {
                this.f224407f = new k0.j(this.f224405d);
            }
        }
        return this.f224407f;
    }

    public ActionMode g(ActionMode.Callback callback) {
        k0.f fVar = new k0.f(this.f224405d, callback);
        k0.b bVar = this.f224408g;
        if (bVar != null) {
            bVar.a();
        }
        a aVar = new a(this, fVar);
        if (this.f224406e == null) {
            this.f224406e = e();
        }
        androidx.appcompat.app.b bVar2 = this.f224406e;
        if (bVar2 != null) {
            this.f224408g = bVar2.M(aVar);
        }
        k0.b bVar3 = this.f224408g;
        if (bVar3 != null) {
            return fVar.e(bVar3);
        }
        return null;
    }
}

package t4;

import android.os.Bundle;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;

/* loaded from: classes11.dex */
public class c extends j0 implements androidx.loader.content.d {

    /* renamed from: d */
    public final int f360726d;

    /* renamed from: e */
    public final Bundle f360727e;

    /* renamed from: f */
    public final androidx.loader.content.e f360728f;

    /* renamed from: g */
    public y f360729g;

    /* renamed from: h */
    public d f360730h;

    /* renamed from: i */
    public androidx.loader.content.e f360731i;

    public c(int i16, Bundle bundle, androidx.loader.content.e eVar, androidx.loader.content.e eVar2) {
        this.f360726d = i16;
        this.f360727e = bundle;
        this.f360728f = eVar;
        this.f360731i = eVar2;
        eVar.registerListener(i16, this);
    }

    public void b() {
        y yVar = this.f360729g;
        d dVar = this.f360730h;
        if (yVar == null || dVar == null) {
            return;
        }
        super.removeObserver(dVar);
        observe(yVar, dVar);
    }

    @Override // androidx.lifecycle.g0
    public void onActive() {
        this.f360728f.startLoading();
    }

    @Override // androidx.lifecycle.g0
    public void onInactive() {
        this.f360728f.stopLoading();
    }

    @Override // androidx.lifecycle.g0
    public void removeObserver(k0 k0Var) {
        super.removeObserver(k0Var);
        this.f360729g = null;
        this.f360730h = null;
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.g0
    public void setValue(Object obj) {
        super.setValue(obj);
        androidx.loader.content.e eVar = this.f360731i;
        if (eVar != null) {
            eVar.reset();
            this.f360731i = null;
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(64);
        sb6.append("LoaderInfo{");
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append(" #");
        sb6.append(this.f360726d);
        sb6.append(" : ");
        f4.b.a(this.f360728f, sb6);
        sb6.append("}}");
        return sb6.toString();
    }
}

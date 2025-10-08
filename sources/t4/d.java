package t4;

import androidx.lifecycle.k0;

/* loaded from: classes11.dex */
public class d implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final androidx.loader.content.e f360732d;

    /* renamed from: e, reason: collision with root package name */
    public final a f360733e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f360734f = false;

    public d(androidx.loader.content.e eVar, a aVar) {
        this.f360732d = eVar;
        this.f360733e = aVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f360733e.onLoadFinished(this.f360732d, obj);
        this.f360734f = true;
    }

    public String toString() {
        return this.f360733e.toString();
    }
}

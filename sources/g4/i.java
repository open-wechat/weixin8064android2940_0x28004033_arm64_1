package g4;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes14.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    public ClipData f235886a;

    /* renamed from: b, reason: collision with root package name */
    public final int f235887b;

    /* renamed from: c, reason: collision with root package name */
    public final int f235888c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f235889d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f235890e;

    public i(m mVar) {
        this.f235886a = mVar.f235914a.b();
        k kVar = mVar.f235914a;
        this.f235887b = kVar.getSource();
        this.f235888c = kVar.getFlags();
        this.f235889d = kVar.c();
        this.f235890e = kVar.getExtras();
    }

    @Override // g4.h
    public void a(ClipData clipData) {
        this.f235886a = clipData;
    }

    @Override // g4.h
    public m build() {
        return new m(new l(this));
    }
}

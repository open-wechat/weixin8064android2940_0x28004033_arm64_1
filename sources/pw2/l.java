package pw2;

import android.widget.AdapterView;
import nt0.g9;

/* loaded from: classes9.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f331304b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdapterView.AdapterContextMenuInfo f331305c;

    public l(iw2.i iVar, boolean z16, AdapterView.AdapterContextMenuInfo adapterContextMenuInfo) {
        this.f331303a = iVar;
        this.f331304b = z16;
        this.f331305c = adapterContextMenuInfo;
    }

    @Override // a65.a
    public Object call(Object obj) {
        g9.h(this.f331303a.field_sessionId, new k(this.f331304b, this.f331305c));
        return null;
    }
}

package mj0;

import java.util.Map;

/* loaded from: classes15.dex */
public final class i implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f305580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f305581b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sj0.a f305582c;

    public i(l lVar, Map.Entry entry, sj0.a aVar) {
        this.f305580a = lVar;
        this.f305581b = entry;
        this.f305582c = aVar;
    }

    @Override // mj0.b
    public void a(boolean z16) {
        if (z16) {
            this.f305580a.b((f) ((oh5.l) this.f305581b.getValue()).f319908e, this.f305582c, "onDataItemLoadEnd");
        }
    }
}

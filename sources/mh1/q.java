package mh1;

import android.net.Uri;

/* loaded from: classes11.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f304967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, String str) {
        super(0);
        this.f304967d = rVar;
        this.f304968e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Uri uriA = this.f304967d.a(this.f304968e);
        n nVar = r.f304969d;
        r rVarB = uriA.getPath() != null ? (r) r.f304970e.get(uriA.getPath()) : null;
        if (rVarB == null && (rVarB = nVar.b(uriA)) != null && uriA.getPath() != null) {
            r.f304970e.put(uriA.getPath(), rVarB);
        }
        return rVarB;
    }
}

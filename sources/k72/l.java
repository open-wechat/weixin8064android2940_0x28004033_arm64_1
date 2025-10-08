package k72;

import rb2.w1;
import wq4.f12;

/* loaded from: classes3.dex */
public final class l implements w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f286816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f286817b;

    public l(m mVar, String str) {
        this.f286816a = mVar;
        this.f286817b = str;
    }

    @Override // rb2.w1
    public void a(int i16, int i17, String str, f12 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new k(i17, this.f286816a, this.f286817b, resp));
    }
}

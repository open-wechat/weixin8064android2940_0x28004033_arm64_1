package co0;

import kotlin.jvm.internal.o;
import qr0.k;

/* loaded from: classes12.dex */
public final class g extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f25541a;

    public g(i iVar) {
        this.f25541a = iVar;
    }

    @Override // go0.b
    public void d(int i16, String str, String str2, Boolean bool) {
        if (k.a()) {
            this.f25541a.f25545c.d(i16, str, str2, bool);
        } else {
            k.b(new f(this, i16, str, str2, bool));
        }
    }

    @Override // co0.c
    public void e(go0.k recordParam) {
        o.g(recordParam, "recordParam");
        if (k.a()) {
            this.f25541a.f25545c.e(recordParam);
        } else {
            k.b(new e(this, recordParam));
        }
    }
}

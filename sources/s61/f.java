package s61;

import com.tencent.mm.plugin.appbrand.service.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements ne1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f352149a;

    public f(k kVar) {
        this.f352149a = kVar;
    }

    @Override // ne1.a
    public String a(String str, String str2, int i16) {
        c0 c0Var;
        if (!o.b(str, "sendSnapshotWebViewInfo") || (c0Var = (c0) this.f352149a.f352167d.f70473p) == null) {
            return "";
        }
        o.d(str2);
        c0Var.e("onSnapshotWebViewInfo2AppService", str2, 0);
        return "";
    }
}

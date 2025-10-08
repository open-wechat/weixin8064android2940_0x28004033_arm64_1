package vn3;

import com.tencent.mm.modelbase.f;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f385090a = new b();

    @Override // a65.a
    public Object call(Object obj) {
        f fVar = (f) obj;
        m2.j("MicroMsg.ScanOpenIMReporter", "doReport callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
        return f0.f319900a;
    }
}

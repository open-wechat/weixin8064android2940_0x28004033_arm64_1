package oa4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class d implements fy2.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f317548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f317549b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r6 f317550c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f317551d;

    public d(f fVar, String str, r6 r6Var, long j16) {
        this.f317548a = fVar;
        this.f317549b = str;
        this.f317550c = r6Var;
        this.f317551d = j16;
    }

    @Override // fy2.d
    public final void a(boolean z16) {
        f fVar = this.f317548a;
        HashMap map = fVar.f317556g;
        Boolean bool = Boolean.TRUE;
        String str = this.f317549b;
        map.put(str, bool);
        m2.j(fVar.f317558i, "HdiffApk, onPatchResult, result.isSuccess = %s, isPatchFileRead = %s", Boolean.valueOf(z16), Boolean.valueOf(fVar.f317560n));
        if (fVar.f317560n) {
            x.f317587a.e(this.f317550c, this.f317551d, fVar.f317553d);
            fVar.f317556g.remove(str);
        }
    }
}

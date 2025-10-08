package hy2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes9.dex */
public class l0 implements fy2.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f265656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f265657b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f265658c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f265659d;

    public l0(d0 d0Var, String str, File file, long j16) {
        this.f265659d = d0Var;
        this.f265656a = str;
        this.f265657b = file;
        this.f265658c = j16;
    }

    @Override // fy2.d
    public void a(boolean z16) {
        this.f265659d.f265631h.put(this.f265656a, Boolean.TRUE);
        m2.j("Tinker.SyncResponseProcessor", "HdiffApk, onPatchResult, result.isSuccess = %s, isPatchFileRead = %s", Boolean.valueOf(z16), Boolean.valueOf(this.f265659d.f265634n));
        if (this.f265659d.f265634n) {
            this.f265659d.d(this.f265657b, this.f265658c);
            this.f265659d.f265631h.remove(this.f265656a);
        }
    }
}

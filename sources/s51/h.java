package s51;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class h implements da1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f351919a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f351920b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f351921c;

    public h(y yVar, int i16, String str) {
        this.f351919a = yVar;
        this.f351920b = i16;
        this.f351921c = str;
    }

    @Override // da1.b
    public final void a(WxaPkgLoadProgress progress) {
        kotlin.jvm.internal.o.g(progress, "progress");
        p.y(this.f351919a, String.valueOf(this.f351920b), "progressUpdate", this.f351921c, progress.f71033d, progress.f71034e, progress.f71035f);
    }
}

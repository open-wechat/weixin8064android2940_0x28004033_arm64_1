package dj;

import com.tencent.mm.advertise.cgi.MagicAdIPCCgiData;
import com.tencent.mm.advertise.cgi.MagicAdIPCCgiPullData;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.List;

/* loaded from: classes7.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f211871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f211872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f211873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f211874g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f211875h;

    public s(String str, c0 c0Var, boolean z16, List list, w wVar) {
        this.f211871d = str;
        this.f211872e = c0Var;
        this.f211873f = z16;
        this.f211874g = list;
        this.f211875h = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new MagicAdIPCCgiData(fj.f.f229618e, new MagicAdIPCCgiPullData(this.f211871d), null, 4, null), fj.e.class, new r(this.f211871d, this.f211872e, this.f211873f, this.f211874g, this.f211875h));
    }
}

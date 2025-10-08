package kb1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.bs3;

/* loaded from: classes8.dex */
public class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f288054a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f288055b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f288056c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f288057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f288058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f288059f;

    public g(t tVar, int i16, String str, String str2, String str3, boolean z16, s sVar) {
        this.f288054a = i16;
        this.f288055b = str;
        this.f288056c = str2;
        this.f288057d = str3;
        this.f288058e = z16;
        this.f288059f = sVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        if (((bs3) obj).f395897d.f399330d == 0 && 1 == this.f288054a) {
            String str = this.f288055b;
            String str2 = this.f288056c;
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "setAuth, add allow cache appId = %s, api = %s  scope=%s", str, str2, this.f288057d);
            if (this.f288058e) {
                t.f288088d.d(str, str2);
            }
        }
        this.f288059f.a();
        return null;
    }
}

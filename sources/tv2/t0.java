package tv2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes12.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f367274a;

    /* renamed from: b, reason: collision with root package name */
    public final String f367275b;

    /* renamed from: c, reason: collision with root package name */
    public final String f367276c;

    /* renamed from: d, reason: collision with root package name */
    public final String f367277d;

    public t0(u0 u0Var, yt2.l lVar) {
        nh5.a.g("need net video", lVar.f439440d);
        this.f367274a = lVar.f439453t;
        this.f367275b = lVar.f439446m;
        this.f367276c = lVar.f439444h;
        this.f367277d = "https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/appcenter/index.html?v_d=eY1maoA1&no_cache=1";
    }

    public t0(u0 u0Var, yt2.l lVar, String str, String str2) {
        nh5.a.g("need local video", !lVar.f439440d);
        this.f367274a = lVar.f439453t;
        this.f367275b = lVar.f439446m;
        this.f367276c = str2;
        this.f367277d = "https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/appcenter/index.html?v_d=eY1maoA1&no_cache=1";
    }
}

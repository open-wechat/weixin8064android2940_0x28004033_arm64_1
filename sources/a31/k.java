package a31;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import es2.q;
import fs2.w;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class k extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public String f893q;

    /* renamed from: r, reason: collision with root package name */
    public w f894r;

    /* renamed from: s, reason: collision with root package name */
    public AppBrandRecentTaskInfo f895s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f896t;

    /* renamed from: u, reason: collision with root package name */
    public int f897u;

    /* renamed from: v, reason: collision with root package name */
    public int f898v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f899w;

    /* renamed from: x, reason: collision with root package name */
    public int f900x;

    /* renamed from: y, reason: collision with root package name */
    public final j f901y;

    /* renamed from: z, reason: collision with root package name */
    public final i f902z;

    public k(int i16) {
        super(9, i16);
        this.f901y = new j(this);
        this.f902z = new i(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        AppBrandRecentTaskInfo appBrandRecentTaskInfoAa = ((w1) ((x3) n0.c(x3.class))).aa(this.f894r.f233145e);
        this.f895s = appBrandRecentTaskInfoAa;
        if (appBrandRecentTaskInfoAa == null) {
            return;
        }
        int i16 = this.f894r.f233143c;
        boolean z16 = true;
        boolean z17 = false;
        if (i16 != 2) {
            if (i16 != 3) {
                z16 = false;
            } else {
                z17 = true;
            }
        }
        this.f896t = q.d(fs2.i.c(appBrandRecentTaskInfoAa.f71949x, this.f283907e, z16, z17)).f233078a;
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = this.f895s;
        this.f283916n = appBrandRecentTaskInfo.f71948w;
        this.f897u = appBrandRecentTaskInfo.D;
        this.f898v = appBrandRecentTaskInfo.E;
        this.f899w = appBrandRecentTaskInfo.G;
        this.f900x = appBrandRecentTaskInfo.F;
    }

    @Override // js2.g
    public String b() {
        return this.f895s.f71948w;
    }

    @Override // js2.g
    public String d() {
        return this.f895s.f71949x;
    }

    @Override // js2.g
    public int h() {
        return this.f894r.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f901y;
    }

    @Override // js2.g
    public String j() {
        return this.f893q;
    }
}

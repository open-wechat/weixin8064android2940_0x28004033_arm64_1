package a31;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class d extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f874n;

    /* renamed from: o, reason: collision with root package name */
    public String f875o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f876p;

    public d(g gVar, String str) {
        this.f876p = gVar;
        this.f874n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertWeAppTask";
    }

    @Override // fs2.c
    public boolean i() {
        g gVar = this.f876p;
        gVar.f881f.h();
        h hVar = gVar.f881f;
        int[] iArr = es2.d.f223657d;
        String str = this.f874n;
        hVar.e0(iArr, str);
        AppBrandRecentTaskInfo appBrandRecentTaskInfoAa = ((w1) ((x3) n0.c(x3.class))).aa(str);
        if (appBrandRecentTaskInfoAa != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z16 = x8.f182599a;
            String str2 = appBrandRecentTaskInfoAa.f71947v;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            long jHashCode = str3.hashCode();
            gVar.f881f.s(393216, 1, jHashCode, str3, jCurrentTimeMillis, appBrandRecentTaskInfoAa.f71949x);
            h hVar2 = gVar.f881f;
            String str4 = appBrandRecentTaskInfoAa.f71949x;
            hVar2.s(393216, 2, jHashCode, str3, jCurrentTimeMillis, es2.n.i(str4, false));
            gVar.f881f.s(393216, 3, jHashCode, str3, jCurrentTimeMillis, es2.n.i(str4, true));
            this.f875o = str4;
            m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "inserted we app info id = %s", str3);
        }
        gVar.f881f.j();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{name: %s id: %s}", this.f875o, this.f874n);
    }
}

package p11;

import com.tencent.mm.autogen.mmdata.rpt.WAPrefetchHitPkgStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.j;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import o11.f;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f323659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323660e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323661f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323662g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f323663h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f323664i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, String str, String str2, int i16, int i17, String str3) {
        super(0);
        this.f323659d = bVar;
        this.f323660e = str;
        this.f323661f = str2;
        this.f323662g = i16;
        this.f323663h = i17;
        this.f323664i = str3;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f323659d;
        bVar.getClass();
        String str = this.f323661f;
        if (!(str == null || str.length() == 0)) {
            c cVar = new c();
            cVar.field_appId = str;
            cVar.field_version = this.f323662g;
            int i16 = this.f323663h;
            cVar.field_packageType = i16;
            if (i16 == 6) {
                cVar.field_packageKey = str;
            } else {
                if (i16 == 12 || i16 == 13) {
                    cVar.field_packageKey = "";
                } else {
                    String str2 = this.f323664i;
                    cVar.field_packageKey = str2 != null ? str2 : "";
                }
            }
            cVar.field_hitCount = 0;
            cVar.field_source = 0;
            cVar.field_reportId = 0;
            if (bVar.get(cVar, new String[0])) {
                if (cVar.field_source == 1) {
                    boolean z16 = cVar.field_hitCount <= 0;
                    f.INSTANCE.b(cVar.field_reportId, !z16 ? 57 : 56);
                    WAPrefetchHitPkgStruct wAPrefetchHitPkgStruct = new WAPrefetchHitPkgStruct();
                    wAPrefetchHitPkgStruct.f59093d = wAPrefetchHitPkgStruct.b("Username", ((j) h9.Ma(j.class)).O0(cVar.field_appId), true);
                    wAPrefetchHitPkgStruct.f59094e = wAPrefetchHitPkgStruct.b("Appid", cVar.field_appId, true);
                    wAPrefetchHitPkgStruct.f59095f = cVar.field_version;
                    wAPrefetchHitPkgStruct.f59096g = z16 ? 1L : 0L;
                    wAPrefetchHitPkgStruct.f59097h = cVar.field_reportId;
                    wAPrefetchHitPkgStruct.f59098i = cVar.field_packageType;
                    wAPrefetchHitPkgStruct.f59099j = wAPrefetchHitPkgStruct.b("ModuleName", cVar.field_packageKey, true);
                    wAPrefetchHitPkgStruct.f59100k = wAPrefetchHitPkgStruct.b("InstanceId", this.f323660e, true);
                    wAPrefetchHitPkgStruct.k();
                }
                cVar.field_hitCount++;
                m2.j("MicroMsg.AppBrand.PredownloadGetCodeStatStorage", "checkReportOnLocalPkg(" + bVar.x0(cVar) + "), update hitCount=" + cVar.field_hitCount + ", updated:" + bVar.update(cVar, new String[0]), null);
            } else {
                m2.j("MicroMsg.AppBrand.PredownloadGetCodeStatStorage", "checkReportOnLocalPkg(" + bVar.x0(cVar) + "), not pre-downloaded before", null);
            }
        }
        return f0.f319900a;
    }
}

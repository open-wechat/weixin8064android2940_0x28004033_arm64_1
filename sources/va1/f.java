package va1;

import com.tencent.mm.autogen.mmdata.rpt.WeChat_use_weapp_openStruct;
import com.tencent.mm.autogen.mmdata.rpt.wechat_use_weapp_clickStruct;
import com.tencent.mm.autogen.mmdata.rpt.wechat_use_weapp_exposeStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.k2;
import oh5.h;
import oh5.i;
import oh5.j;
import ra1.w0;

/* loaded from: classes6.dex */
public final class f implements w0 {

    /* renamed from: a */
    public final long f380530a;

    /* renamed from: b */
    public final ta1.g f380531b;

    /* renamed from: c */
    public final AppBrandOpenMaterialCollection f380532c;

    /* renamed from: d */
    public final oh5.g f380533d;

    /* renamed from: e */
    public final oh5.g f380534e;

    /* renamed from: f */
    public final oh5.g f380535f;

    /* renamed from: g */
    public final oh5.g f380536g;

    /* renamed from: h */
    public final oh5.g f380537h;

    /* renamed from: i */
    public final HashSet f380538i;

    /* renamed from: j */
    public final HashSet f380539j;

    /* renamed from: k */
    public boolean f380540k;

    /* renamed from: l */
    public String f380541l;

    /* renamed from: m */
    public String f380542m;

    public f(long j16, ta1.g _openMaterialScene, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, String str) {
        o.g(_openMaterialScene, "_openMaterialScene");
        this.f380530a = j16;
        this.f380531b = _openMaterialScene;
        this.f380532c = appBrandOpenMaterialCollection;
        i iVar = i.f319905f;
        this.f380533d = h.b(iVar, d.f380528d);
        this.f380534e = h.b(iVar, e.f380529d);
        this.f380535f = h.b(iVar, b.f380526d);
        this.f380536g = h.b(iVar, new a(this));
        this.f380537h = h.b(iVar, new c(this));
        this.f380538i = new HashSet();
        this.f380539j = new HashSet();
        if (str == null) {
            str = k2.a("OpenMaterial#" + _openMaterialScene.name());
            o.f(str, "buildSessionId(...)");
        }
        this.f380541l = str;
        this.f380542m = "MicroMsg.AppBrand.AppBrandOpenMaterialReporter#" + this.f380541l;
    }

    public long a() {
        int iOrdinal = this.f380531b.ordinal();
        if (iOrdinal == 0) {
            return 1L;
        }
        if (iOrdinal == 1) {
            return 2L;
        }
        if (iOrdinal == 2) {
            return 3L;
        }
        if (iOrdinal == 3) {
            return 4L;
        }
        if (iOrdinal == 4) {
            return 5L;
        }
        if (iOrdinal == 5) {
            return 6L;
        }
        throw new j();
    }

    public final long b() {
        return ((Number) this.f380536g.getValue()).longValue();
    }

    public final WeChat_use_weapp_openStruct c() {
        return (WeChat_use_weapp_openStruct) this.f380533d.getValue();
    }

    public void d() {
        m2.j(this.f380542m, "onBottomSheetListPageEntranceExposure", null);
        if (this.f380540k) {
            return;
        }
        WeChat_use_weapp_openStruct weChat_use_weapp_openStructC = c();
        weChat_use_weapp_openStructC.p(this.f380541l);
        weChat_use_weapp_openStructC.f59997k = this.f380530a;
        weChat_use_weapp_openStructC.f59991e = 2L;
        weChat_use_weapp_openStructC.f59992f = a();
        weChat_use_weapp_openStructC.f59993g = b();
        weChat_use_weapp_openStructC.f59994h = 0L;
        weChat_use_weapp_openStructC.k();
        this.f380540k = true;
    }

    public void e() {
        m2.j(this.f380542m, "onBottomSheetMoreClick", null);
        WeChat_use_weapp_openStruct weChat_use_weapp_openStructC = c();
        weChat_use_weapp_openStructC.p(this.f380541l);
        weChat_use_weapp_openStructC.f59997k = this.f380530a;
        weChat_use_weapp_openStructC.f59991e = 3L;
        weChat_use_weapp_openStructC.f59992f = a();
        weChat_use_weapp_openStructC.f59993g = b();
        weChat_use_weapp_openStructC.f59994h = 0L;
        weChat_use_weapp_openStructC.k();
    }

    public void f(AppBrandOpenMaterialDetailModel openMaterialDetailModel) {
        List list;
        o.g(openMaterialDetailModel, "openMaterialDetailModel");
        m2.j(this.f380542m, "onListPageAppBrandClick", null);
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f380532c;
        long jIndexOf = ((appBrandOpenMaterialCollection == null || (list = appBrandOpenMaterialCollection.f81210g) == null) ? 0 : list.indexOf(openMaterialDetailModel)) + 1;
        wechat_use_weapp_clickStruct wechat_use_weapp_clickstruct = (wechat_use_weapp_clickStruct) this.f380534e.getValue();
        wechat_use_weapp_clickstruct.f60291d = wechat_use_weapp_clickstruct.b("session", this.f380541l, true);
        wechat_use_weapp_clickstruct.f60296i = this.f380530a;
        wechat_use_weapp_clickstruct.f60297j = 2L;
        wechat_use_weapp_clickstruct.f60292e = ((Number) this.f380537h.getValue()).longValue();
        wechat_use_weapp_clickstruct.f60293f = jIndexOf;
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = openMaterialDetailModel.f81213d;
        wechat_use_weapp_clickstruct.f60294g = wechat_use_weapp_clickstruct.b("weapp_ID", appBrandOpenMaterialModel.f81220d, true);
        String str = appBrandOpenMaterialModel.f81225i;
        if (str == null) {
            str = "";
        }
        wechat_use_weapp_clickstruct.f60295h = wechat_use_weapp_clickstruct.b("weapp_name", str, true);
        wechat_use_weapp_clickstruct.k();
    }

    public void g(AppBrandOpenMaterialModel openMaterialModel) {
        o.g(openMaterialModel, "openMaterialModel");
        m2.j(this.f380542m, "onListPageAppBrandExposure", null);
        HashSet hashSet = this.f380539j;
        if (hashSet.contains(openMaterialModel)) {
            return;
        }
        wechat_use_weapp_exposeStruct wechat_use_weapp_exposestruct = (wechat_use_weapp_exposeStruct) this.f380535f.getValue();
        wechat_use_weapp_exposestruct.f60301d = wechat_use_weapp_exposestruct.b("session", this.f380541l, true);
        wechat_use_weapp_exposestruct.f60306i = this.f380530a;
        wechat_use_weapp_exposestruct.f60307j = 2L;
        wechat_use_weapp_exposestruct.f60302e = 2L;
        wechat_use_weapp_exposestruct.f60303f = wechat_use_weapp_exposestruct.b("weapp_id", openMaterialModel.f81220d, true);
        String str = openMaterialModel.f81225i;
        if (str == null) {
            str = "";
        }
        wechat_use_weapp_exposestruct.f60304g = wechat_use_weapp_exposestruct.b("weapp_name", str, true);
        wechat_use_weapp_exposestruct.k();
        hashSet.add(openMaterialModel);
    }

    public void h(long j16, String str, String str2, long j17) {
        m2.j(this.f380542m, "onListPageItemClick " + j16, null);
        wechat_use_weapp_clickStruct wechat_use_weapp_clickstruct = (wechat_use_weapp_clickStruct) this.f380534e.getValue();
        wechat_use_weapp_clickstruct.f60291d = wechat_use_weapp_clickstruct.b("session", this.f380541l, true);
        wechat_use_weapp_clickstruct.f60296i = this.f380530a;
        wechat_use_weapp_clickstruct.f60297j = j16;
        wechat_use_weapp_clickstruct.f60298k = wechat_use_weapp_clickstruct.b("device_ID", str, true);
        wechat_use_weapp_clickstruct.f60299l = wechat_use_weapp_clickstruct.b("display_name", str2, true);
        wechat_use_weapp_clickstruct.f60300m = j17;
        wechat_use_weapp_clickstruct.k();
    }

    public void i(long j16, String str, String str2, long j17) {
        m2.j(this.f380542m, "onListPageItemExposure " + j16, null);
        wechat_use_weapp_exposeStruct wechat_use_weapp_exposestruct = (wechat_use_weapp_exposeStruct) this.f380535f.getValue();
        wechat_use_weapp_exposestruct.f60301d = wechat_use_weapp_exposestruct.b("session", this.f380541l, true);
        wechat_use_weapp_exposestruct.f60306i = this.f380530a;
        wechat_use_weapp_exposestruct.f60307j = j16;
        wechat_use_weapp_exposestruct.f60302e = 2L;
        wechat_use_weapp_exposestruct.f60308k = wechat_use_weapp_exposestruct.b("device_ID", str, true);
        wechat_use_weapp_exposestruct.f60309l = wechat_use_weapp_exposestruct.b("display_name", str2, true);
        wechat_use_weapp_exposestruct.f60310m = j17;
        wechat_use_weapp_exposestruct.k();
    }

    public /* synthetic */ f(long j16, ta1.g gVar, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, String str, int i16, kotlin.jvm.internal.i iVar) {
        this(j16, gVar, (i16 & 4) != 0 ? null : appBrandOpenMaterialCollection, (i16 & 8) != 0 ? null : str);
    }
}

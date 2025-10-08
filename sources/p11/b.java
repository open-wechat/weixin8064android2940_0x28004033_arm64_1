package p11;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.sdk.platformtools.x8;
import gc1.e;
import gl.k0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b extends e {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f323665f = {l0.getCreateSQLs(c.A, "AppBrandWxaPkgPreDownloadStatistics2"), "DROP TABLE IF EXISTS AppBrandWxaPkgPreDownloadStatistics"};

    /* renamed from: e, reason: collision with root package name */
    public final i0 f323666e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, c.A, "AppBrandWxaPkgPreDownloadStatistics2", k0.f250456o);
        o.g(db6, "db");
        this.f323666e = db6;
    }

    public final void G0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strA;
        w8 w8VarC;
        String string;
        Cursor all = getAll();
        if (all != null) {
            try {
                if (all.moveToFirst()) {
                    LinkedList<c> linkedList = new LinkedList();
                    do {
                        c cVar = new c();
                        cVar.convertFrom(all);
                        linkedList.add(cVar);
                    } while (all.moveToNext());
                    for (c cVar2 : linkedList) {
                        String str = cVar2.field_appId;
                        String str2 = cVar2.field_packageKey;
                        int i16 = cVar2.field_packageType;
                        String str3 = "";
                        if (i16 == 0) {
                            strA = "";
                        } else if (i16 == 6) {
                            strA = ModulePkgInfo.PLUGIN_CODE;
                        } else if (i16 == 12) {
                            strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
                        } else if (i16 == 13) {
                            strA = m5.a(str2) + "$__WITHOUT_PLUGINCODE__";
                        } else if (i16 == 22) {
                            strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
                        } else if (i16 != 23) {
                            strA = m5.a(str2);
                        } else {
                            strA = m5.a(str2) + "$__WITHOUT_MULTI_PLUGINCODE__";
                        }
                        z9 z9VarGa = h9.ga();
                        boolean z16 = true;
                        if (z9VarGa != null) {
                            if (x8.K0(null)) {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str);
                                if (!x8.K0(strA)) {
                                    str3 = "$" + strA;
                                }
                                sb6.append(str3);
                                string = sb6.toString();
                            } else {
                                string = null;
                            }
                            w8VarC = z9VarGa.C(string, cVar2.field_version, 0, "pkgPath");
                        } else {
                            w8VarC = null;
                        }
                        if (w8VarC != null) {
                            String str4 = w8VarC.field_pkgPath;
                            if (str4 != null && str4.length() != 0) {
                                z16 = false;
                            }
                            if (z16) {
                            }
                        }
                        super.delete(cVar2, new String[0]);
                    }
                }
            } finally {
            }
        }
        ai5.b.a(all, null);
    }

    public final String x0(c cVar) {
        return "appId:" + cVar.field_appId + ", version:" + cVar.field_version + ", packageType:" + cVar.field_packageType + ", packageKey:" + cVar.field_packageKey + ", source:" + cVar.field_source + ", reportId:" + cVar.field_reportId;
    }
}

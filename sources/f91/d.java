package f91;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.aa;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.launching.r4;
import com.tencent.mm.plugin.appbrand.launching.w6;
import com.tencent.mm.plugin.appbrand.launching.x6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.ke;
import wq4.l53;

/* loaded from: classes8.dex */
public final class d implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashSet f227458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e65.b f227459b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f227460c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f227461d;

    public d(HashSet hashSet, e65.b bVar, String str, String str2) {
        this.f227458a = hashSet;
        this.f227459b = bVar;
        this.f227460c = str;
        this.f227461d = str2;
    }

    @Override // e65.f
    public void a(Object obj) {
        String strA;
        String string;
        int iIntValue;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e65.b bVar = this.f227459b;
        try {
            LinkedList linkedList = new LinkedList();
            z9 z9VarGa = h9.ga();
            for (x6 x6Var : this.f227458a) {
                l53[] l53VarArrA = r4.a((ke) fVar.f66523d, x6Var);
                if (l53VarArrA != null) {
                    l53 l53Var = l53VarArrA[1];
                    String str = l53Var != null ? l53Var.f403759p : null;
                    if (str == null || str.length() == 0) {
                        l53 l53Var2 = l53VarArrA[0];
                        if (l53Var2 != null) {
                            h hVar = h.f227468d;
                            kotlin.jvm.internal.o.d(l53Var2);
                            linkedList.add(h.aa(hVar, l53Var2));
                        }
                    } else {
                        h hVar2 = h.f227468d;
                        l53 l53Var3 = l53VarArrA[1];
                        kotlin.jvm.internal.o.d(l53Var3);
                        linkedList.add(h.aa(hVar2, l53Var3));
                    }
                    String str2 = x6Var.f80500d;
                    String str3 = x6Var.f80501e;
                    int i16 = x6Var.f80502f;
                    String str4 = "";
                    if (i16 == 0) {
                        strA = "";
                    } else if (i16 == 6) {
                        strA = ModulePkgInfo.PLUGIN_CODE;
                    } else if (i16 == 12) {
                        strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
                    } else if (i16 == 13) {
                        strA = m5.a(str3) + "$__WITHOUT_PLUGINCODE__";
                    } else if (i16 == 22) {
                        strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
                    } else if (i16 != 23) {
                        strA = m5.a(str3);
                    } else {
                        strA = m5.a(str3) + "$__WITHOUT_MULTI_PLUGINCODE__";
                    }
                    if (x8.K0(null)) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str2);
                        if (!x8.K0(strA)) {
                            str4 = "$" + strA;
                        }
                        sb6.append(str4);
                        string = sb6.toString();
                    } else {
                        string = null;
                    }
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    if (x6Var.f80508o) {
                        Integer numA = w6.a(l53VarArrA);
                        if (numA != null) {
                            iIntValue = numA.intValue();
                        }
                    } else {
                        Integer numA2 = w6.a(l53VarArrA);
                        iIntValue = numA2 != null ? numA2.intValue() : x6Var.f80504h;
                    }
                    w8 w8VarC = z9VarGa.C(string, iIntValue, x6Var.f80503g, new String[0]);
                    if (w8VarC == null) {
                        w8VarC = new w8();
                        w8VarC.field_appId = string;
                        w8VarC.field_version = iIntValue;
                        w8VarC.field_versionMd5 = w6.b(l53VarArrA);
                    }
                    w8VarC.field_NewMd5 = w6.b(l53VarArrA);
                    l53 l53Var4 = l53VarArrA[0];
                    w8VarC.field_downloadURL = l53Var4 != null ? l53Var4.f403751e : null;
                    aa.a(z9VarGa, w8VarC);
                }
            }
            bVar.c(linkedList);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandLaunchDataPrefetchExportServiceImpl", "prefetchContactAndPkgDownloadInfo, username:" + this.f227460c + ", path:" + this.f227461d + ", convert to retList failed, exception:" + e16, null);
            bVar.a(e16);
        }
    }
}

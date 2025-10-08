package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import wq4.ce;
import wq4.n8;

/* loaded from: classes6.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f89110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f89111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(List list, int i16) {
        super(2);
        this.f89110d = list;
        this.f89111e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        u0 result = (u0) obj;
        ce response = (ce) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(response, "response");
        boolean z16 = result.f89068a;
        boolean z17 = true;
        Object[] objArr = null;
        List list = this.f89110d;
        boolean z18 = result.f89071d;
        if (z16) {
            p1 p1Var = p1.f89025a;
            StringBuilder sb6 = new StringBuilder("response.AppMsgContextList size:");
            LinkedList<n8> linkedList = response.f396345d;
            sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", sb6.toString(), null);
            tj4.c cVar = new tj4.c();
            cVar.f365062d = result.f89069b;
            cVar.f365059a = list.size();
            if (linkedList != null) {
                for (n8 n8Var : linkedList) {
                    if ((n8Var == null || (str = n8Var.f405470d) == null || vk4.i.o(str) != z17) ? false : z17) {
                        kotlin.jvm.internal.o.d(n8Var);
                        p1 p1Var2 = p1.f89025a;
                        StringBuilder sb7 = new StringBuilder("appMsgContext url:");
                        sb7.append(n8Var.f405470d);
                        sb7.append(" content:");
                        String str2 = n8Var.f405471e;
                        sb7.append(str2 != null ? str2.length() : 0);
                        sb7.append(" clientCacheTime:");
                        sb7.append(n8Var.f405472f);
                        sb7.append(" forceUrl:");
                        sb7.append(n8Var.f405473g);
                        sb7.append(" lastModifyTime:");
                        sb7.append(n8Var.f405474h);
                        sb7.append(" noNeedUpdate:");
                        sb7.append(n8Var.f405475i);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", sb7.toString(), objArr);
                        r0 r0Var = p1.f89033i;
                        String Url = n8Var.f405470d;
                        kotlin.jvm.internal.o.f(Url, "Url");
                        r0Var.c(Url, n8Var);
                        bk1.z zVar = bk1.z.f16660a;
                        String Url2 = n8Var.f405470d;
                        kotlin.jvm.internal.o.f(Url2, "Url");
                        if (zVar.c(Url2)) {
                            String Url3 = n8Var.f405470d;
                            kotlin.jvm.internal.o.f(Url3, "Url");
                            int i16 = n8Var.f405477n;
                            int i17 = n8Var.f405478o;
                            int i18 = n8Var.f405479p;
                            String str3 = "https://" + w9.a(R.string.fy9) + '/';
                            String strB = "https://" + w9.a(R.string.fy9) + '/';
                            try {
                                byte[] bytes = oh5.u.a(i16).getBytes(wk5.c.f393260a);
                                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                                String strEncodeToString = Base64.encodeToString(bytes, 2);
                                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                                strB = vk4.i.b(vk4.i.b(vk4.i.b(str3, "__biz", strEncodeToString), "mid", oh5.u.a(i17)), "idx", String.valueOf(i18));
                            } catch (Exception unused) {
                            }
                            d.s(Url3, strB);
                        }
                        if (!z18) {
                            if (n8Var.f405475i) {
                                cVar.f365061c++;
                                tj4.a.a(31);
                            } else {
                                cVar.f365060b++;
                                tj4.a.a(32);
                            }
                            cVar.f365064f += n8Var.computeSize();
                        }
                        p1 p1Var3 = p1.f89025a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "terry trace: preloaded " + n8Var.f405470d, null);
                        int i19 = n8Var.f405481r;
                        LinkedList linkedList2 = n8Var.f405484u;
                        int i26 = this.f89111e;
                        if (i19 == 8) {
                            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).G(i26, !(linkedList2 == null || linkedList2.isEmpty()) ? 10 : 11, 0, 0);
                        }
                        y1.f89107a.c(linkedList2, i26);
                    } else {
                        p1 p1Var4 = p1.f89025a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadLogic", "batchSyncAppMsgContext no Url response", objArr);
                    }
                    z17 = true;
                    objArr = null;
                }
            }
            cVar.a();
        } else {
            p1 p1Var5 = p1.f89025a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PreloadLogic", "terry trace: preloaded fail", null);
        }
        if (!z18) {
            tj4.a.a(23);
            tj4.a.b(908, 26, list.size(), true);
            tj4.a.a(result.f89068a ? 24 : 25);
        }
        return oh5.f0.f319900a;
    }
}

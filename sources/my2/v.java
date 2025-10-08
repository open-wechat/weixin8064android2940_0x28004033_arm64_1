package my2;

import android.content.Context;
import android.os.Build;
import bv4.n0;
import com.google.protobuf.k8;
import com.tencent.ilink.CloudSession;
import com.tencent.ilink.IlinkContext;
import com.tencent.ilink.NetworkManager;
import com.tencent.ilink.network.ResourceRequestInfo;
import com.tencent.ilink.network.ResourceRequestScene;
import com.tencent.mm.plugin.multitalk.ilinkservice.g0;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.y0;
import ny2.m0;
import ph5.b1;
import rg0.j1;
import tq4.lf;
import vn.w0;
import wq4.kd6;
import wq4.ld6;
import wq4.md6;
import wq4.sd6;
import wq4.td6;
import wq4.ud6;
import wq4.xg0;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes8.dex */
public final class v extends bv4.w implements y20.r {

    /* renamed from: d */
    public final int f307765d = 1;

    /* renamed from: e */
    public final int f307766e = 2;

    /* renamed from: f */
    public final int f307767f = 3;

    /* renamed from: g */
    public final int f307768g = 4;

    /* renamed from: h */
    public final int f307769h = 5;

    /* renamed from: i */
    public final Object f307770i = new Object();

    /* renamed from: m */
    public final ConcurrentHashMap f307771m = new ConcurrentHashMap();

    /* renamed from: n */
    public final ConcurrentHashMap f307772n = new ConcurrentHashMap();

    /* renamed from: o */
    public final ConcurrentHashMap f307773o = new ConcurrentHashMap();

    /* renamed from: p */
    public NetworkManager f307774p;

    public final int Ba() {
        String strC = w4.c(a3.f181960a);
        if (strC != null) {
            int iHashCode = strC.hashCode();
            if (iHashCode != 1621) {
                if (iHashCode != 1652) {
                    if (iHashCode != 1683) {
                        if (iHashCode != 1714) {
                            if (iHashCode == 2664213 && strC.equals("WIFI")) {
                                return 4;
                            }
                        } else if (strC.equals("5G")) {
                            return 5;
                        }
                    } else if (strC.equals("4G")) {
                        return 3;
                    }
                } else if (strC.equals("3G")) {
                    return 2;
                }
            } else if (strC.equals("2G")) {
                return 1;
            }
        }
        return 0;
    }

    public final ArrayList Ca(LinkedList linkedList) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ld6 ld6Var = (ld6) it.next();
            oy2.b bVar = new oy2.b();
            int i16 = ld6Var.f403984p;
            bVar.field_resourceRet = i16;
            bVar.field_projectId = ld6Var.f403975d;
            bVar.field_resourceName = ld6Var.f403976e;
            if (i16 >= 0) {
                bVar.field_resourceVersion = ld6Var.f403977f;
                bVar.field_resourceSize = ld6Var.f403978g;
                bVar.field_url = ld6Var.f403980i;
                bVar.field_md5 = ld6Var.f403979h;
                bVar.field_createTime = ld6Var.f403981m;
                bVar.field_resourceType = ld6Var.f403985q;
                bVar.field_resourceExpireTime = ld6Var.f403986r;
                bVar.field_resourceStoreType = ld6Var.f403987s;
                xg0 xg0Var = ld6Var.f403988t;
                if (xg0Var != null) {
                    bVar.field_encryptAlgo = xg0Var.f414297d;
                    bVar.field_encryptFileSize = xg0Var.f414298e;
                    bVar.field_encryptMd5 = xg0Var.f414299f;
                    bVar.field_encryptUrl = xg0Var.f414300g;
                    com.tencent.mm.protobuf.g gVar = xg0Var.f414301h;
                    bVar.field_encryptKey = gVar != null ? gVar.g() : null;
                    com.tencent.mm.protobuf.g gVar2 = xg0Var.f414302i;
                    bVar.field_encryptIv = gVar2 != null ? gVar2.g() : null;
                    com.tencent.mm.protobuf.g gVar3 = xg0Var.f414303m;
                    bVar.field_encryptTag = gVar3 != null ? gVar3.g() : null;
                    com.tencent.mm.protobuf.g gVar4 = xg0Var.f414304n;
                    bVar.field_encryptAad = gVar4 != null ? gVar4.g() : null;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = ld6Var.f403982n.f395473d.size();
                for (int i17 = 0; i17 < size; i17++) {
                    arrayList2.add(b1.d(new oh5.l(((td6) ld6Var.f403982n.f395473d.get(i17)).f410695d, ((td6) ld6Var.f403982n.f395473d.get(i17)).f410696e)));
                }
                bVar.f1(arrayList2);
                sd6 sd6Var = ld6Var.f403983o;
                if (sd6Var != null) {
                    bVar.field_baseVersion = sd6Var.f409818d;
                    bVar.field_diffAlgo = sd6Var.f409819e;
                    bVar.field_diffSize = sd6Var.f409820f;
                    bVar.field_diffMd5 = sd6Var.f409821g;
                    bVar.field_diffUrl = sd6Var.f409822h;
                    xg0 xg0Var2 = sd6Var.f409823i;
                    if (xg0Var2 != null) {
                        bVar.field_diffEncryptAlgo = xg0Var2.f414297d;
                        bVar.field_diffEncryptFileSize = xg0Var2.f414298e;
                        bVar.field_diffEncryptMd5 = xg0Var2.f414299f;
                        bVar.field_diffEncryptUrl = xg0Var2.f414300g;
                        com.tencent.mm.protobuf.g gVar5 = xg0Var2.f414301h;
                        bVar.field_diffEncryptKey = gVar5 != null ? gVar5.g() : null;
                        com.tencent.mm.protobuf.g gVar6 = xg0Var2.f414302i;
                        bVar.field_diffEncryptIv = gVar6 != null ? gVar6.g() : null;
                        com.tencent.mm.protobuf.g gVar7 = xg0Var2.f414303m;
                        bVar.field_diffEncryptTag = gVar7 != null ? gVar7.g() : null;
                        com.tencent.mm.protobuf.g gVar8 = xg0Var2.f414304n;
                        bVar.field_diffEncryptAad = gVar8 != null ? gVar8.g() : null;
                    }
                }
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public void Fa(String bizType, y20.q handler) {
        kotlin.jvm.internal.o.g(bizType, "bizType");
        kotlin.jvm.internal.o.g(handler, "handler");
        if (a3.q()) {
            sa();
            ya();
            ConcurrentHashMap concurrentHashMap = this.f307773o;
            if (concurrentHashMap.containsKey(bizType)) {
                return;
            }
            concurrentHashMap.put(bizType, handler);
        }
    }

    public final void Ia(LinkedList linkedList) {
        md6 md6Var = new md6();
        md6Var.f404858d = "platform";
        ud6 ud6Var = new ud6();
        ud6Var.f411555m = 2;
        md6Var.f404859e = ud6Var;
        linkedList.add(md6Var);
        md6 md6Var2 = new md6();
        md6Var2.f404858d = "device_type";
        ud6 ud6Var2 = new ud6();
        int i16 = lf.f366620a;
        ud6Var2.f411551f = vn.q.f384892a;
        md6Var2.f404859e = ud6Var2;
        linkedList.add(md6Var2);
        md6 md6Var3 = new md6();
        md6Var3.f404858d = TPDownloadProxyEnum.USER_DEVICE_MODEL;
        ud6 ud6Var3 = new ud6();
        ud6Var3.f411551f = lf.f366622c;
        md6Var3.f404859e = ud6Var3;
        linkedList.add(md6Var3);
        md6 md6Var4 = new md6();
        md6Var4.f404858d = "device_brand";
        ud6 ud6Var4 = new ud6();
        ud6Var4.f411551f = lf.f366621b;
        md6Var4.f404859e = ud6Var4;
        linkedList.add(md6Var4);
        md6 md6Var5 = new md6();
        md6Var5.f404858d = "device_name";
        ud6 ud6Var5 = new ud6();
        ud6Var5.f411551f = lf.f366623d;
        md6Var5.f404859e = ud6Var5;
        linkedList.add(md6Var5);
        md6 md6Var6 = new md6();
        md6Var6.f404858d = "client_version";
        ud6 ud6Var6 = new ud6();
        ud6Var6.f411555m = com.tencent.mm.sdk.platformtools.z.f182623h;
        md6Var6.f404859e = ud6Var6;
        linkedList.add(md6Var6);
        md6 md6Var7 = new md6();
        md6Var7.f404858d = TPDownloadProxyEnum.USER_OS_VERSION;
        ud6 ud6Var7 = new ud6();
        ud6Var7.f411551f = String.valueOf(Build.VERSION.SDK_INT);
        md6Var7.f404859e = ud6Var7;
        linkedList.add(md6Var7);
        md6 md6Var8 = new md6();
        md6Var8.f404858d = "support_64_bit";
        ud6 ud6Var8 = new ud6();
        String[] SUPPORTED_64_BIT_ABIS = Build.SUPPORTED_64_BIT_ABIS;
        kotlin.jvm.internal.o.f(SUPPORTED_64_BIT_ABIS, "SUPPORTED_64_BIT_ABIS");
        ud6Var8.f411555m = (SUPPORTED_64_BIT_ABIS.length == 0 ? 1 : 0) ^ 1;
        md6Var8.f404859e = ud6Var8;
        linkedList.add(md6Var8);
        md6 md6Var9 = new md6();
        md6Var9.f404858d = "device_is_64_bit_runtime";
        ud6 ud6Var9 = new ud6();
        ud6Var9.f411555m = w0.q() ? 1 : 0;
        md6Var9.f404859e = ud6Var9;
        linkedList.add(md6Var9);
        md6 md6Var10 = new md6();
        md6Var10.f404858d = TPDownloadProxyEnum.USER_NETWORK_TYPE;
        ud6 ud6Var10 = new ud6();
        ud6Var10.f411555m = Ba();
        md6Var10.f404859e = ud6Var10;
        linkedList.add(md6Var10);
    }

    public final void Ka(Map map, LinkedList linkedList) {
        Set<Map.Entry> setEntrySet;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        for (Map.Entry entry : setEntrySet) {
            kd6 kd6Var = new kd6();
            kd6Var.f403068d = (String) entry.getKey();
            kd6Var.f403069e = ((Number) entry.getValue()).intValue();
            linkedList.add(kd6Var);
        }
    }

    public final void Ma(Map map, LinkedList linkedList) {
        Set<Map.Entry> setEntrySet;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof String) {
                md6 md6Var = new md6();
                md6Var.f404858d = (String) entry.getKey();
                ud6 ud6Var = new ud6();
                Object value2 = entry.getValue();
                kotlin.jvm.internal.o.e(value2, "null cannot be cast to non-null type kotlin.String");
                ud6Var.f411551f = (String) value2;
                md6Var.f404859e = ud6Var;
                linkedList.add(md6Var);
            } else if (value instanceof Double) {
                md6 md6Var2 = new md6();
                md6Var2.f404858d = (String) entry.getKey();
                ud6 ud6Var2 = new ud6();
                Object value3 = entry.getValue();
                kotlin.jvm.internal.o.e(value3, "null cannot be cast to non-null type kotlin.Double");
                ud6Var2.f411550e = ((Double) value3).doubleValue();
                md6Var2.f404859e = ud6Var2;
                linkedList.add(md6Var2);
            } else if (value instanceof Integer) {
                md6 md6Var3 = new md6();
                md6Var3.f404858d = (String) entry.getKey();
                ud6 ud6Var3 = new ud6();
                Object value4 = entry.getValue();
                kotlin.jvm.internal.o.e(value4, "null cannot be cast to non-null type kotlin.Int");
                ud6Var3.f411554i = ((Integer) value4).intValue();
                md6Var3.f404859e = ud6Var3;
                linkedList.add(md6Var3);
            } else if (value instanceof Long) {
                md6 md6Var4 = new md6();
                md6Var4.f404858d = (String) entry.getKey();
                ud6 ud6Var4 = new ud6();
                Object value5 = entry.getValue();
                kotlin.jvm.internal.o.e(value5, "null cannot be cast to non-null type kotlin.Long");
                ud6Var4.f411549d = ((Long) value5).longValue();
                md6Var4.f404859e = ud6Var4;
                linkedList.add(md6Var4);
            }
        }
    }

    public final void aa(List list, Map map, Map map2, List list2, Map map3, y20.k kVar, int i16, long j16, y20.j jVar) {
        HashMap map4 = new HashMap();
        if (kVar != y20.k.f428762d) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                map4.put((String) it.next(), Integer.valueOf(kVar.ordinal()));
            }
        } else if (map3 != null) {
            map4.putAll(map3);
        }
        if (jVar != null) {
            jVar.a(list, map, map2, list2, map4, kVar, i16, j16);
        }
    }

    public final void da(List list, Map map, List list2, Map map2, y20.k kVar, int i16, long j16, int i17, int i18, com.tencent.mm.protobuf.g gVar, y20.j jVar) {
        HashMap map3 = new HashMap();
        if (kVar != y20.k.f428762d) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                map3.put((String) it.next(), Integer.valueOf(kVar.ordinal()));
            }
        } else if (map2 != null) {
            map3.putAll(map2);
        }
        if (jVar != null) {
            jVar.e(list, map, list2, map3, kVar, i16, j16, i17, i18, gVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0509  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fa(long r20, int r22, byte[] r23) {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: my2.v.fa(long, int, byte[]):void");
    }

    public void ga(y20.n checkResourceRequestInfo, y20.j checkResourceUpdateHandler) {
        Set<Map.Entry> setEntrySet;
        kotlin.jvm.internal.o.g(checkResourceRequestInfo, "checkResourceRequestInfo");
        kotlin.jvm.internal.o.g(checkResourceUpdateHandler, "checkResourceUpdateHandler");
        if (a3.q()) {
            sa();
            ya();
            StringBuilder sb6 = new StringBuilder("start to check resource ProjectId : ");
            String str = checkResourceRequestInfo.f428770a;
            sb6.append(str);
            sb6.append(", resourceName : ");
            String str2 = checkResourceRequestInfo.f428771b;
            sb6.append(str2);
            m2.j("MicroMsg.ILinkFeatureService", sb6.toString(), null);
            ny2.l builder = ny2.m.f315408m.toBuilder();
            str.getClass();
            builder.f315401d |= 1;
            builder.f315402e = str;
            builder.onChanged();
            if (str2 != null) {
                builder.f315401d |= 2;
                builder.f315403f = str2;
                builder.onChanged();
            }
            ny2.u uVarC = builder.c();
            uVarC.h("package_type");
            m0 m0VarD = uVarC.d();
            m0VarD.g("wechat_android");
            uVarC.i(m0VarD);
            ny2.u uVarC2 = builder.c();
            uVarC2.h("uin");
            m0 m0VarD2 = uVarC2.d();
            String strJ = j1.b().j();
            kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
            long j16 = Long.parseLong(strJ);
            m0VarD2.f315416d |= 8;
            m0VarD2.f315420h = j16;
            m0VarD2.onChanged();
            uVarC2.i(m0VarD2);
            ny2.u uVarC3 = builder.c();
            uVarC3.h("client_version");
            m0 m0VarD3 = uVarC3.d();
            long j17 = com.tencent.mm.sdk.platformtools.z.f182623h;
            m0VarD3.f315416d |= 8;
            m0VarD3.f315420h = j17;
            m0VarD3.onChanged();
            uVarC3.i(m0VarD3);
            ny2.u uVarC4 = builder.c();
            uVarC4.h(TPDownloadProxyEnum.USER_OS_VERSION);
            m0 m0VarD4 = uVarC4.d();
            m0VarD4.g(String.valueOf(Build.VERSION.SDK_INT));
            uVarC4.i(m0VarD4);
            ny2.u uVarC5 = builder.c();
            uVarC5.h(TPDownloadProxyEnum.USER_DEVICE_MODEL);
            m0 m0VarD5 = uVarC5.d();
            m0VarD5.g(lf.f366622c);
            uVarC5.i(m0VarD5);
            ny2.u uVarC6 = builder.c();
            uVarC6.h(TPDownloadProxyEnum.USER_NETWORK_TYPE);
            int iBa = Ba();
            m0 m0VarD6 = uVarC6.d();
            m0VarD6.f315416d |= 8;
            m0VarD6.f315420h = iBa;
            m0VarD6.onChanged();
            uVarC6.i(m0VarD6);
            Map mapB = checkResourceUpdateHandler.b();
            if (mapB != null && (setEntrySet = mapB.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        ny2.u uVarC7 = builder.c();
                        uVarC7.h((String) entry.getKey());
                        m0 m0VarD7 = uVarC7.d();
                        Object value2 = entry.getValue();
                        kotlin.jvm.internal.o.e(value2, "null cannot be cast to non-null type kotlin.String");
                        m0VarD7.g((String) value2);
                        uVarC7.i(m0VarD7);
                    } else if (value instanceof Double) {
                        ny2.u uVarC8 = builder.c();
                        uVarC8.h((String) entry.getKey());
                        m0 m0VarD8 = uVarC8.d();
                        Object value3 = entry.getValue();
                        kotlin.jvm.internal.o.e(value3, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue = ((Double) value3).doubleValue();
                        m0VarD8.f315416d |= 2;
                        m0VarD8.f315418f = dDoubleValue;
                        m0VarD8.onChanged();
                        uVarC8.i(m0VarD8);
                    } else if (value instanceof Integer) {
                        ny2.u uVarC9 = builder.c();
                        uVarC9.h((String) entry.getKey());
                        m0 m0VarD9 = uVarC9.d();
                        Object value4 = entry.getValue();
                        kotlin.jvm.internal.o.e(value4, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue = ((Long) value4).longValue();
                        m0VarD9.f315416d |= 1;
                        m0VarD9.f315417e = jLongValue;
                        m0VarD9.onChanged();
                        uVarC9.i(m0VarD9);
                    }
                }
            }
            List<y20.m> list = checkResourceRequestInfo.f428772c;
            if (list != null) {
                for (y20.m mVar : list) {
                    ny2.o oVar = (ny2.o) builder.e().d(ny2.p.f315458h);
                    String str3 = mVar.f428768a;
                    oVar.getClass();
                    str3.getClass();
                    oVar.f315429d |= 1;
                    oVar.f315430e = str3;
                    oVar.onChanged();
                    oVar.f315429d |= 2;
                    oVar.f315431f = mVar.f428769b;
                    oVar.onChanged();
                }
            }
            ny2.m mVarBuildPartial = builder.buildPartial();
            if (!mVarBuildPartial.isInitialized()) {
                throw com.google.protobuf.a.newUninitializedMessageException((k8) mVarBuildPartial);
            }
            ResourceRequestInfo resourceRequestInfoNewBuilder = ResourceRequestInfo.newBuilder();
            resourceRequestInfoNewBuilder.setAppReq(new com.tencent.mm.protobuf.g(mVarBuildPartial.toByteString().q()));
            resourceRequestInfoNewBuilder.setScene(ResourceRequestScene.kNormal);
            ResourceRequestInfo resourceRequestInfoBuild = resourceRequestInfoNewBuilder.build();
            NetworkManager networkManager = this.f307774p;
            kotlin.jvm.internal.o.d(networkManager);
            long jGenTaskId = networkManager.genTaskId();
            this.f307771m.put(Long.valueOf(jGenTaskId), new r(ph5.b0.c(str), 0, System.currentTimeMillis(), null));
            this.f307772n.put(Long.valueOf(jGenTaskId), checkResourceUpdateHandler);
            NetworkManager networkManager2 = this.f307774p;
            if (networkManager2 != null) {
                networkManager2.requestCheckResourceAsync(resourceRequestInfoBuild, new s(this, jGenTaskId));
            }
        }
    }

    public final void ma(com.google.protobuf.y yVar, ResourceRequestScene resourceRequestScene, r rVar, y20.j jVar) {
        ResourceRequestInfo resourceRequestInfoNewBuilder = ResourceRequestInfo.newBuilder();
        resourceRequestInfoNewBuilder.setAppReq(new com.tencent.mm.protobuf.g(yVar.q()));
        resourceRequestInfoNewBuilder.setScene(resourceRequestScene);
        ResourceRequestInfo resourceRequestInfoBuild = resourceRequestInfoNewBuilder.build();
        NetworkManager networkManager = this.f307774p;
        kotlin.jvm.internal.o.d(networkManager);
        long jGenTaskId = networkManager.genTaskId();
        this.f307771m.put(Long.valueOf(jGenTaskId), rVar);
        this.f307772n.put(Long.valueOf(jGenTaskId), jVar);
        NetworkManager networkManager2 = this.f307774p;
        if (networkManager2 != null) {
            networkManager2.requestCheckResourceAsync(resourceRequestInfoBuild, new t(this, jGenTaskId));
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.ILinkFeatureService", "onAccountReleased!", null);
        super.onAccountReleased(context);
        synchronized (this.f307770i) {
            NetworkManager networkManager = this.f307774p;
            if (networkManager != null) {
                networkManager.manualDestroy();
                this.f307774p = null;
            }
        }
        f0 f0Var = f0.f307728a;
        m2.j("MicroMsg.ILinkInitMgr", "logout: " + f0.f307729b, null);
        if (f0.f307729b && a3.q()) {
            m2.j("MicroMsg.ILinkInitMgr", "logout: real logout", null);
            CloudSession cloudSession = f0.f307733f;
            if (cloudSession != null) {
                cloudSession.logoutAsync(d0.f307724a);
            }
        }
        synchronized (f0.f307730c) {
            if (f0.f307729b) {
                m2.j("MicroMsg.ILinkInitMgr", "unInitILink", null);
                ((s95.o) n0.c(s95.o.class)).V0();
                ((t50.t) ((t50.q) n0.c(t50.q.class))).getClass();
                m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "unInit ret:" + g0.f140784c.UnInit(), null);
                CloudSession cloudSession2 = f0.f307733f;
                kotlin.jvm.internal.o.d(cloudSession2);
                cloudSession2.manualDestroy();
                f0.f307733f = null;
                IlinkContext.getInstance().uninit();
                com.tencent.mm.app.x.INSTANCE.p(f0.f307735h);
                ((com.tencent.mm.plugin.ilink.net_change.a) ((oh5.n) f0.f307734g).getValue()).b();
                f0.f307729b = false;
            }
        }
        y0.e(f0.f307731d, null, 1, null);
        f0.f307731d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
    }

    public void sa() {
        f0 f0Var = f0.f307728a;
        f0Var.getClass();
        synchronized (f0.f307730c) {
            if (!f0.f307729b) {
                f0Var.a();
                f0.f307729b = true;
            }
        }
    }

    public final void ya() {
        synchronized (this.f307770i) {
            NetworkManager networkManager = this.f307774p;
            if (networkManager == null && networkManager == null) {
                m2.j("MicroMsg.ILinkFeatureService", "initNetworkManager!", null);
                f0.f307728a.getClass();
                CloudSession cloudSession = f0.f307733f;
                kotlin.jvm.internal.o.d(cloudSession);
                NetworkManager networkManagerNewNetworkManager = cloudSession.newNetworkManager();
                this.f307774p = networkManagerNewNetworkManager;
                if (networkManagerNewNetworkManager != null) {
                    networkManagerNewNetworkManager.subscribeReceiveAppMessageEvent("ILinkFeatureService.initNetworkManager", new u(this));
                }
            }
        }
    }
}

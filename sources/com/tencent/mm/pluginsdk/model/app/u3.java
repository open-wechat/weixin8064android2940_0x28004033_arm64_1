package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.cf3;
import wq4.df3;
import wq4.e47;
import wq4.s65;

/* loaded from: classes9.dex */
public class u3 extends p3 {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f178862e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f178863f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f178864g;

    /* renamed from: h, reason: collision with root package name */
    public final int f178865h;

    public u3(int i16, int i17, int i18, String str, LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "offset: " + i17 + ", limit = " + i18 + ", lang = " + str + "installedApp list size: " + linkedList.size(), null);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "install id:[%s]", (String) it.next());
        }
        this.f178865h = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new cf3();
        lVar.f66575b = new df3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getsuggestionapplist";
        lVar.f66577d = 409;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178777d = oVarA;
        cf3 cf3Var = (cf3) oVarA.f66620a.f66594a;
        cf3Var.f396357d = i16;
        cf3Var.f396358e = i17;
        cf3Var.f396359f = i18;
        cf3Var.f396360g = str;
        LinkedList linkedList2 = new LinkedList();
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            if (!x8.K0(str2)) {
                linkedList2.add(yy0.j1.i(str2));
            }
        }
        cf3Var.f396361h = linkedList2.size();
        cf3Var.f396362i = linkedList2;
        this.f178862e = new LinkedList();
        this.f178863f = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        this.f178864g = linkedList3;
        linkedList3.addAll(linkedList);
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public void a(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "buf is null", null);
            return;
        }
        try {
            this.f178777d.f66621b.fromProtoBuf(bArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetSuggestionAppList", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public int b() {
        return 4;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public byte[] c() {
        try {
            return ((com.tencent.mm.modelbase.m) this.f178777d.getReqObj()).toProtoBuf();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetSuggestionAppList", e16, "", new Object[0]);
            return null;
        }
    }

    public final void d(m mVar, wq4.l2 l2Var) {
        mVar.I0(l2Var.f403670f);
        mVar.G0(l2Var.f403671g);
        mVar.M = l2Var.f403674m;
        mVar.A = true;
        mVar.field_appName = l2Var.f403672h;
        mVar.field_appIconUrl = l2Var.f403673i;
        mVar.J0(l2Var.f403676o);
        mVar.f250670p0 = l2Var.f403678q;
        mVar.A = true;
        f(mVar, l2Var.f403677p);
    }

    public final void e(m mVar, s65 s65Var) {
        mVar.I0(s65Var.f409629h);
        mVar.field_appIconUrl = s65Var.f409627f;
        mVar.I = s65Var.f409631m;
        mVar.field_appName = s65Var.f409626e;
        mVar.M = s65Var.f409634p;
        mVar.A = true;
        mVar.field_appType = s65Var.f409638t;
        mVar.G0(s65Var.f409639u);
        mVar.field_packageName = s65Var.f409640v;
        mVar.J0(s65Var.f409643y);
        if (!x8.K0(s65Var.f409643y)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "google play download url is : %s, download flag is %d", s65Var.f409643y, Integer.valueOf(s65Var.D));
            mVar.F0(s65Var.D);
        }
        mVar.R = s65Var.f409644z;
        mVar.S = s65Var.A;
        mVar.A = true;
        f(mVar, s65Var.B);
        if (x8.K0(mVar.field_appType)) {
            return;
        }
        if (mVar.field_appType.startsWith("1") || mVar.field_appType.startsWith("6")) {
            if (!mVar.field_appType.endsWith(",")) {
                mVar.field_appType += ",";
            }
            mVar.field_appType = "," + mVar.field_appType;
        }
    }

    public final void f(m mVar, e47 e47Var) {
        String str = mVar.field_appId;
        if (e47Var != null) {
            mVar.F0(e47Var.f397922d);
            mVar.W = e47Var.f397923e;
            mVar.X = e47Var.f397924f;
            mVar.U = e47Var.f397925g;
            mVar.V = e47Var.f397926h;
            mVar.Y = e47Var.f397927i;
            mVar.Z = e47Var.f397928m;
            mVar.A = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "get yyb download infos:[%d],[%s],[%s],[%s],[%s],[%s],[%d]", Integer.valueOf(e47Var.f397922d), e47Var.f397923e, e47Var.f397924f, e47Var.f397925g, e47Var.f397926h, e47Var.f397927i, Integer.valueOf(e47Var.f397928m));
        }
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        boolean zInsert;
        boolean zUpdate;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "errType = " + i17 + ", errCode = " + i18, null);
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "errType = " + i17 + ", errCode = " + i18, null);
            return;
        }
        df3 df3Var = (df3) this.f178777d.f66621b.f66604a;
        if (df3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "resp == null", null);
            return;
        }
        ((cs.a) rd3.e.a()).getClass();
        z zVarSa = qd3.p.sa();
        LinkedList linkedList = df3Var.f397339e;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                s65 s65Var = (s65) it.next();
                if (x8.K0(s65Var.f409625d)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "error appinfo, the appid is null", null);
                } else {
                    m mVarG = w.g(s65Var.f409625d);
                    int i19 = this.f178865h;
                    boolean z16 = true;
                    if (mVarG != null) {
                        e(mVarG, s65Var);
                        if (i19 == 3) {
                            mVarG.field_status = 5;
                            if (x8.K0(mVarG.S) || x8.K0(mVarG.R)) {
                                Object[] objArr = new Object[2];
                                objArr[0] = Boolean.valueOf(mVarG.S != null);
                                objArr[1] = Boolean.valueOf(mVarG.R != null);
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "wrong suggestion params1, has IntroUrl %s, has IconUrl %s", objArr);
                                zUpdate = false;
                                z16 = false;
                            } else {
                                zUpdate = zVarSa.update(mVarG, new String[0]);
                            }
                        } else {
                            zUpdate = zVarSa.update(mVarG, new String[0]);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "update appinfo: AppID = %s, ret = %s, needAddToList = %s", s65Var.f409625d, Boolean.valueOf(zUpdate), Boolean.valueOf(z16));
                    } else {
                        mVarG = new m();
                        mVarG.field_appId = s65Var.f409625d;
                        e(mVarG, s65Var);
                        if (i19 == 3) {
                            mVarG.field_status = 5;
                            if (x8.K0(mVarG.S) || x8.K0(mVarG.R)) {
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = Boolean.valueOf(mVarG.S != null);
                                objArr2[1] = Boolean.valueOf(mVarG.R != null);
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetSuggestionAppList", "wrong suggestion params2, has IntroUrl %s, has IconUrl %s", objArr2);
                                zInsert = false;
                                z16 = false;
                            } else {
                                zInsert = zVarSa.insert(mVarG);
                            }
                        } else {
                            zInsert = zVarSa.insert(mVarG);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetSuggestionAppList", "insert appinfo: AppID = %s, ret = %s, needAddToList = %s", s65Var.f409625d, Boolean.valueOf(zInsert), Boolean.valueOf(z16));
                    }
                    if (z16 && !this.f178864g.contains(s65Var.f409625d)) {
                        LinkedList linkedList2 = this.f178862e;
                        if (!linkedList2.contains(mVarG)) {
                            linkedList2.add(mVarG);
                        }
                    }
                }
            }
        }
        LinkedList linkedList3 = df3Var.f397342h;
        if (linkedList3 == null || linkedList3.size() <= 0) {
            return;
        }
        Iterator it5 = linkedList3.iterator();
        while (it5.hasNext()) {
            wq4.l2 l2Var = (wq4.l2) it5.next();
            m mVarG2 = w.g(l2Var.f403668d);
            if (mVarG2 != null) {
                d(mVarG2, l2Var);
                zVarSa.update(mVarG2, new String[0]);
            } else {
                mVarG2 = new m();
                mVarG2.field_appId = l2Var.f403668d;
                d(mVarG2, l2Var);
                zVarSa.insert(mVarG2);
            }
            this.f178863f.add(mVarG2);
        }
    }
}

package com.tencent.mm.plugin.webview.model;

import java.util.LinkedList;
import wq4.gj5;
import wq4.hj5;

/* loaded from: classes6.dex */
public class n1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f172959d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f172960e;

    /* renamed from: f */
    public long f172961f;

    /* renamed from: g */
    public final LinkedList f172962g;

    public n1(int i16, String str, String str2, String str3, LinkedList linkedList, int i17, String str4, com.tencent.mm.protobuf.g gVar, String str5, int i18, com.tencent.mm.protobuf.g gVar2, Boolean bool, boolean z16) {
        String str6 = str5;
        this.f172961f = 0L;
        LinkedList linkedList2 = new LinkedList();
        this.f172962g = linkedList2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gj5();
        lVar.f66575b = new hj5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/sdk_oauth_authorize_confirm";
        lVar.f66577d = 1346;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172959d = oVarA;
        gj5 gj5Var = (gj5) oVarA.f66620a.f66594a;
        gj5Var.f399973d = i16;
        gj5Var.f399975f = str;
        gj5Var.f399974e = linkedList;
        gj5Var.f399976g = str2;
        gj5Var.f399977h = str3;
        gj5Var.f399978i = i17;
        gj5Var.f399979m = str4;
        gj5Var.f399984r = gVar2;
        gj5Var.f399985s = bool.booleanValue();
        gj5Var.f399986t = z16;
        this.f172961f = System.currentTimeMillis();
        gj5Var.f399981o = gVar;
        if (linkedList != null) {
            linkedList2.addAll(linkedList);
        }
        if (str6 != null) {
            gj5Var.f399982p = str6;
        }
        gj5Var.f399983q = i18;
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = str3;
        objArr[2] = Integer.valueOf(gVar != null ? gVar.f181696a.length : 0);
        objArr[3] = str6 == null ? "" : str6;
        objArr[4] = Integer.valueOf(i18);
        objArr[5] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSDKOauthAuthorizeConfirm", "do sdk confirm appId=%s, packageName=%s, oauthContextBuffer size=%d, token=%s, authenticationResult=%d, isOption1=%b", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172961f = System.currentTimeMillis();
        this.f172960e = u0Var;
        return dispatch(sVar, this.f172959d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1346;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f172960e.onSceneEnd(i17, i18, str, this);
        vk4.b.INSTANCE.b(4, (int) (System.currentTimeMillis() - this.f172961f), i18);
    }

    public n1(int i16, String str, String str2, String str3, LinkedList linkedList, int i17, String str4, com.tencent.mm.protobuf.g gVar, String str5, int i18, boolean z16) {
        this(i16, str, str2, str3, linkedList, i17, str4, gVar, str5, i18, null, Boolean.FALSE, z16);
    }
}

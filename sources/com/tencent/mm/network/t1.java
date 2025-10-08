package com.tencent.mm.network;

import com.tencent.mars.Mars;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.sdk.platformtools.f8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class t1 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f68000h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f68001i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ HashMap f68002j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int[] f68003k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g1 f68004l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(g1 g1Var, long j16, Object obj, HashMap map, int[] iArr, HashMap map2, int[] iArr2) {
        super(j16, obj);
        this.f68004l = g1Var;
        this.f68000h = map;
        this.f68001i = iArr;
        this.f68002j = map2;
        this.f68003k = iArr2;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        com.tencent.mm.booter.s sVar;
        int[] iArr = this.f68001i;
        HashMap map = this.f68000h;
        try {
            MMLogic.saveAuthLongList(map, iArr);
        } catch (Throwable unused) {
            MMLogic.saveAuthLongList(map, iArr);
        }
        int[] iArr2 = this.f68003k;
        HashMap map2 = this.f68002j;
        MMLogic.saveAuthShortList(map2, iArr2);
        if (vs4.c.a() && (sVar = ((vg0.c) rg0.j1.p().a()).f381494g) != null) {
            Iterator it = map2.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Debugger", "setIDCHostInfo host:%s", entry.getKey());
                if (((String) entry.getKey()).equals("szshort.weixin.qq.com")) {
                    sVar.f60657f = "SZ";
                    break;
                }
                if (((String) entry.getKey()).equals("cashort.weixin.qq.com")) {
                    sVar.f60657f = "US";
                    break;
                }
                if (((String) entry.getKey()).equals("sgshort.wechat.com")) {
                    sVar.f60657f = "SG";
                    break;
                }
                if (((String) entry.getKey()).equals("shshort.weixin.qq.com") || ((String) entry.getKey()).equals("short.weixin.qq.com")) {
                    break;
                }
                sVar.f60657f = "";
            }
            sVar.f60657f = "SH";
            sVar.f(sVar.f60657f);
        }
        Mars.onNetworkChange();
        return null;
    }
}

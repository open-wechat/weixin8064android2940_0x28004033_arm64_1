package com.tencent.mm.ui.chatting.viewitems;

import java.util.Map;

/* loaded from: classes7.dex */
public class s5 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public int f192368b;

    /* renamed from: c, reason: collision with root package name */
    public String f192369c;

    /* renamed from: d, reason: collision with root package name */
    public String f192370d;

    /* renamed from: e, reason: collision with root package name */
    public int f192371e;

    /* renamed from: f, reason: collision with root package name */
    public String f192372f;

    @Override // rn0.h
    public rn0.h a() {
        return new s5();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        if (qVar.f347435i == 671088689) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgDownloader", "values: %s", map.toString());
            this.f192368b = com.tencent.mm.sdk.platformtools.x8.O(f(map, "state"), 0);
            this.f192369c = f(map, "appid");
            this.f192370d = f(map, "appname");
            this.f192371e = com.tencent.mm.sdk.platformtools.x8.O(f(map, "appsize"), 0);
            this.f192372f = f(map, "iconurl");
        }
    }

    public final String f(Map map, String str) {
        String str2 = (String) map.get(".msg.appmsg.downloaderapp." + str);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str2 == null ? "" : str2;
    }
}

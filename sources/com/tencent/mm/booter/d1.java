package com.tencent.mm.booter;

import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f60412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f60413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(int i16, long j16, String str) {
        super(1);
        this.f60411d = i16;
        this.f60412e = j16;
        this.f60413f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        a1 it = (a1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = this.f60411d;
        int i17 = it.f60390c;
        if (i17 == i16) {
            StringBuilder sb6 = new StringBuilder("disorderFixUp late report: syncNum=");
            sb6.append(this.f60412e);
            sb6.append(", from=");
            String str = this.f60413f;
            sb6.append(str);
            sb6.append(", fixUp=");
            sb6.append(it);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", sb6.toString(), null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("bgn", Integer.valueOf(i17));
            long j16 = it.f60388a;
            linkedHashMap.put("bgn", Long.valueOf(j16));
            long j17 = it.f60389b;
            linkedHashMap.put("end", Long.valueOf(j17));
            linkedHashMap.put("handledList", it.a());
            StringBuilder sb7 = new StringBuilder();
            sb7.append(j17);
            sb7.append('-');
            sb7.append(j16);
            String[] strArr = {str, sb7.toString(), String.valueOf(j17 - j16), String.valueOf(i17)};
            z16 = true;
            zn.a.a(1, "notifyDisorderLate", null, linkedHashMap, strArr);
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}

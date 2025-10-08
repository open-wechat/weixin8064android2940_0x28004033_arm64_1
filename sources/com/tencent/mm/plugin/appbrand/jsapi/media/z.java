package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class z implements ue.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f77305a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77306b;

    public z(e65.b bVar, ArrayList arrayList) {
        this.f77305a = bVar;
        this.f77306b = arrayList;
    }

    @Override // ue.o
    public final void b(String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        int length = iArr.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            e65.b bVar = this.f77305a;
            if (i16 >= length) {
                bVar.c(Boolean.TRUE);
                return;
            }
            int i18 = i17 + 1;
            if (iArr[i16] != 0) {
                bVar.a(new IllegalAccessException("fail:system permission denied"));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "interrupt pipeline, " + ((String) this.f77306b.get(i17)) + " denied by user", null);
                return;
            }
            i16++;
            i17 = i18;
        }
    }
}

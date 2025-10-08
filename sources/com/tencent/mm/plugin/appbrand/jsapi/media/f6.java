package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;

/* loaded from: classes8.dex */
public class f6 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ String[] f76958a;

    /* renamed from: b */
    public final /* synthetic */ g6 f76959b;

    public f6(g6 g6Var, String[] strArr) {
        this.f76959b = g6Var;
        this.f76958a = strArr;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        int i18 = 0;
        if (this.f76959b.f76975g != i16) {
            return false;
        }
        while (true) {
            String[] strArr = this.f76958a;
            if (i18 >= strArr.length) {
                return true;
            }
            try {
                com.tencent.mm.vfs.w6.h(strArr[i18]);
            } catch (Exception unused) {
            }
            i18++;
        }
    }
}

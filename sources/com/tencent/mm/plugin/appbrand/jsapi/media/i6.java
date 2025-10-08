package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;

/* loaded from: classes8.dex */
public class i6 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ l6 f77029a;

    public i6(l6 l6Var) {
        this.f77029a = l6Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        String[] strArr;
        l6 l6Var = this.f77029a;
        if (l6Var.f77076g != i16) {
            return false;
        }
        if (l6Var.f77077h.isEmpty()) {
            return true;
        }
        synchronized (this.f77029a.f77079m) {
            strArr = (String[]) this.f77029a.f77077h.toArray(new String[0]);
        }
        for (String str : strArr) {
            try {
                com.tencent.mm.vfs.w6.h(str);
            } catch (Exception unused) {
            }
        }
        return true;
    }
}

package com.tencent.mm.modelstat;

import com.tencent.mm.sdk.platformtools.f3;
import rg0.j1;

/* loaded from: classes7.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f67474d;

    /* renamed from: e */
    public final /* synthetic */ int f67475e;

    /* renamed from: f */
    public final /* synthetic */ int f67476f;

    /* renamed from: g */
    public final /* synthetic */ boolean f67477g;

    /* renamed from: h */
    public final /* synthetic */ w f67478h;

    public z(w wVar, int i16, int i17, String str, int i18, String str2, boolean z16) {
        this.f67478h = wVar;
        this.f67474d = i16;
        this.f67475e = i17;
        this.f67476f = i18;
        this.f67477g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f67478h.getClass();
        if (j1.b().m()) {
            int i16 = this.f67474d;
            int i17 = this.f67475e;
            int i18 = this.f67476f;
            boolean z16 = this.f67477g;
            if (i16 == 4) {
                if (z16) {
                    e0.b(i18, 0L, i17);
                    return;
                } else {
                    e0.a(i18, 0L, i17);
                    return;
                }
            }
            if (i16 != 5) {
                if (i16 != 8) {
                    return;
                }
                f3.a("dns_failed_report");
            } else if (z16) {
                e0.b(0L, i18, i17);
            } else {
                e0.a(0L, i18, i17);
            }
        }
    }

    public String toString() {
        return super.toString() + "|report";
    }
}

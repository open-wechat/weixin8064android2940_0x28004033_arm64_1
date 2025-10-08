package com.tencent.mm.modelstat;

import nt0.w1;
import rg0.j1;
import yy0.k1;

/* loaded from: classes6.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f67472e;

    public y(w wVar, int i16, String str) {
        this.f67471d = i16;
        this.f67472e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f67472e;
        int i16 = this.f67471d;
        if (i16 == 1) {
            ot4.d.c(new k1(j1.u().e() + str, w1.s(), false, 20003), "StackReportUploader_uploadFileDirect", 1);
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            ot4.d.c(new k1(str, w1.s(), false, 20003), "StackReportUploader_uploadFileDirect", 1);
        } else {
            ot4.d.c(new k1(j1.u().h() + str, w1.s(), false, 20003), "StackReportUploader_uploadFileDirect", 1);
        }
    }

    public String toString() {
        return super.toString() + "|onPreAddMessage";
    }
}

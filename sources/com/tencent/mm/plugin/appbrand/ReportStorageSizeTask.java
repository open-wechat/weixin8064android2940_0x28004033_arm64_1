package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
public class ReportStorageSizeTask extends MainProcessTask {
    public static final Parcelable.Creator<ReportStorageSizeTask> CREATOR = new fd();

    /* renamed from: f, reason: collision with root package name */
    public String f70549f;

    public static void x(ReportStorageSizeTask reportStorageSizeTask) {
        Integer numValueOf;
        long jZ;
        reportStorageSizeTask.getClass();
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa = com.tencent.mm.plugin.appbrand.app.h9.fa();
        if (nVarFa == null) {
            return;
        }
        int iA = com.tencent.mm.plugin.appbrand.appstorage.o.f71886a.a(reportStorageSizeTask.f70549f);
        if (iA != 1) {
            vd.a aVar = (vd.a) uc.f.a(vd.a.class);
            String str = reportStorageSizeTask.f70549f;
            numValueOf = Integer.valueOf(((com.tencent.mm.plugin.appbrand.luggage.customize.b) aVar).b(str, iA, t11.a.f360227a.a(str, rg0.j1.b().h())).A(reportStorageSizeTask.f70549f));
        } else {
            numValueOf = Integer.valueOf(nVarFa.A(reportStorageSizeTask.f70549f));
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[6];
        String str2 = reportStorageSizeTask.f70549f;
        objArr[0] = str2;
        objArr[1] = "";
        objArr[2] = "";
        objArr[3] = numValueOf;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(AppBrandLocalMediaObjectManager.e(str2));
        com.tencent.mm.vfs.r6[] r6VarArrF = null;
        com.tencent.mm.vfs.r6[] r6VarArrF2 = (r6Var.m() && r6Var.w()) ? r6Var.F(new com.tencent.mm.plugin.appbrand.appstorage.v()) : null;
        long jZ2 = 0;
        if (r6VarArrF2 == null || r6VarArrF2.length <= 0) {
            jZ = 0;
        } else {
            jZ = 0;
            for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrF2) {
                jZ += r6Var2.z();
            }
        }
        objArr[4] = Long.valueOf(jZ);
        com.tencent.mm.vfs.r6 r6Var3 = new com.tencent.mm.vfs.r6(AppBrandLocalMediaObjectManager.e(reportStorageSizeTask.f70549f));
        if (r6Var3.m() && r6Var3.w()) {
            r6VarArrF = r6Var3.F(new com.tencent.mm.plugin.appbrand.appstorage.u());
        }
        if (r6VarArrF != null && r6VarArrF.length > 0) {
            for (com.tencent.mm.vfs.r6 r6Var4 : r6VarArrF) {
                jZ2 += r6Var4.z();
            }
        }
        objArr[5] = Long.valueOf(jZ2);
        g0Var.c(14073, objArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f70549f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ((rd5.t0) rd5.t0.f344539d).g(new ed(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f70549f);
    }

    public void y(String str) {
        this.f70549f = str;
        d();
    }
}

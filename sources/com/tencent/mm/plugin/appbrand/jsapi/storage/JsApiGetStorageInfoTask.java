package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class JsApiGetStorageInfoTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetStorageInfoTask> CREATOR = new u();

    /* renamed from: f, reason: collision with root package name */
    public String f78446f;

    /* renamed from: g, reason: collision with root package name */
    public int f78447g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f78448h;

    /* renamed from: i, reason: collision with root package name */
    public int f78449i;

    /* renamed from: m, reason: collision with root package name */
    public int f78450m;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f78451n;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78446f = parcel.readString();
        this.f78447g = parcel.readInt();
        this.f78448h = parcel.createStringArrayList();
        this.f78449i = parcel.readInt();
        this.f78450m = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f78451n;
        if (runnable != null) {
            ((r) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa;
        Object[] objArrP;
        if (uc.f.a(vd.a.class) == null) {
            nVarFa = null;
        } else {
            ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).getClass();
            nVarFa = h9.fa();
        }
        if (nVarFa == null) {
            c();
            return;
        }
        synchronized (com.tencent.mm.plugin.appbrand.appstorage.n.class) {
            objArrP = nVarFa.p(this.f78447g, this.f78446f);
        }
        this.f78448h = (ArrayList) objArrP[0];
        this.f78449i = (int) Math.ceil(((Integer) objArrP[1]).doubleValue() / 1000.0d);
        this.f78450m = (int) Math.ceil(((Integer) objArrP[2]).doubleValue() / 1000.0d);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78446f);
        parcel.writeInt(this.f78447g);
        parcel.writeStringList(this.f78448h);
        parcel.writeInt(this.f78449i);
        parcel.writeInt(this.f78450m);
    }
}

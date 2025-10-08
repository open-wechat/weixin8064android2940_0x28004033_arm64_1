package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
class JsApiGetStorageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetStorageTask> CREATOR = new w();

    /* renamed from: f, reason: collision with root package name */
    public String f78452f;

    /* renamed from: g, reason: collision with root package name */
    public int f78453g;

    /* renamed from: h, reason: collision with root package name */
    public Runnable f78454h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f78455i;

    /* renamed from: m, reason: collision with root package name */
    public int f78456m;

    /* renamed from: n, reason: collision with root package name */
    public int f78457n;

    /* renamed from: o, reason: collision with root package name */
    public int f78458o;

    /* renamed from: p, reason: collision with root package name */
    public String f78459p;

    /* renamed from: q, reason: collision with root package name */
    public String f78460q;

    /* renamed from: r, reason: collision with root package name */
    public String f78461r;

    /* renamed from: s, reason: collision with root package name */
    public String f78462s;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78452f = parcel.readString();
        this.f78453g = parcel.readInt();
        this.f78455i = parcel.readByte() != 0;
        this.f78456m = parcel.readInt();
        this.f78457n = parcel.readInt();
        this.f78458o = parcel.readInt();
        this.f78459p = parcel.readString();
        this.f78460q = parcel.readString();
        this.f78461r = parcel.readString();
        this.f78462s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (this.f78455i) {
            try {
                try {
                    x(m0.c(this.f78462s));
                } catch (Exception e16) {
                    m2.e("MicroMsg.JsApiGetStorageTask", e16.getMessage(), null);
                }
            } finally {
                m0.b(this.f78462s);
            }
        }
        Runnable runnable = this.f78454h;
        if (runnable != null) {
            ((o) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws Throwable {
        if (((vd.a) uc.f.a(vd.a.class)) == null) {
            c();
            return;
        }
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).getClass();
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa = h9.fa();
        if (nVarFa == null) {
            c();
            return;
        }
        Object[] objArrN = nVarFa.n(this.f78453g, this.f78452f, this.f78459p);
        if (((n1) objArrN[0]) == n1.NONE) {
            String str = (String) objArrN[1];
            String str2 = (String) objArrN[2];
            if (m0.a(str, str2) > 102400) {
                this.f78457n = m0.a(str);
                this.f78458o = m0.a(str2);
                try {
                    m0.e(this.f78462s, str, str2);
                } catch (Exception e16) {
                    m2.e("MicroMsg.JsApiGetStorageTask", e16.getMessage(), null);
                }
                this.f78455i = true;
            } else {
                this.f78455i = false;
                this.f78460q = str;
                this.f78461r = str2;
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78452f);
        parcel.writeInt(this.f78453g);
        parcel.writeByte(this.f78455i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f78456m);
        parcel.writeInt(this.f78457n);
        parcel.writeInt(this.f78458o);
        parcel.writeString(this.f78459p);
        parcel.writeString(this.f78460q);
        parcel.writeString(this.f78461r);
        parcel.writeString(this.f78462s);
    }

    public final void x(String str) {
        int length = str.length();
        int i16 = this.f78457n;
        if (length != this.f78458o + i16) {
            return;
        }
        this.f78460q = str.substring(0, i16);
        int i17 = this.f78457n;
        this.f78461r = str.substring(i17, this.f78458o + i17);
    }
}

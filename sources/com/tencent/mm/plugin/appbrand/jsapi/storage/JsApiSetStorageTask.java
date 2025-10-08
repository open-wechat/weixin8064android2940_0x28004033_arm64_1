package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
class JsApiSetStorageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiSetStorageTask> CREATOR = new l0();

    /* renamed from: f, reason: collision with root package name */
    public String f78466f;

    /* renamed from: g, reason: collision with root package name */
    public int f78467g;

    /* renamed from: h, reason: collision with root package name */
    public Runnable f78468h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f78469i;

    /* renamed from: m, reason: collision with root package name */
    public int f78470m;

    /* renamed from: n, reason: collision with root package name */
    public int f78471n;

    /* renamed from: o, reason: collision with root package name */
    public int f78472o;

    /* renamed from: p, reason: collision with root package name */
    public String f78473p;

    /* renamed from: q, reason: collision with root package name */
    public String f78474q;

    /* renamed from: r, reason: collision with root package name */
    public String f78475r;

    /* renamed from: s, reason: collision with root package name */
    public String f78476s = Process.myPid() + String.valueOf(super.hashCode());

    /* renamed from: t, reason: collision with root package name */
    public String f78477t;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78466f = parcel.readString();
        this.f78467g = parcel.readInt();
        this.f78469i = parcel.readByte() != 0;
        this.f78470m = parcel.readInt();
        this.f78471n = parcel.readInt();
        this.f78472o = parcel.readInt();
        this.f78473p = parcel.readString();
        this.f78474q = parcel.readString();
        this.f78475r = parcel.readString();
        this.f78477t = parcel.readString();
        this.f78476s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f78468h;
        if (runnable != null) {
            ((h0) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa;
        n1 n1VarL;
        if (this.f78469i) {
            try {
                try {
                    x(m0.c(this.f78476s));
                } catch (Exception e16) {
                    m2.e("MicroMsg.JsApiSetStorageTask", e16.getMessage(), null);
                }
            } finally {
                m0.b(this.f78476s);
            }
        }
        if (uc.f.a(vd.a.class) == null) {
            nVarFa = null;
        } else {
            ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).getClass();
            nVarFa = h9.fa();
        }
        if (nVarFa == null) {
            this.f78477t = "fail:internal error get DB fail";
            this.f78473p = null;
            this.f78474q = null;
            this.f78475r = null;
            c();
            return;
        }
        synchronized (com.tencent.mm.plugin.appbrand.appstorage.n.class) {
            n1VarL = nVarFa.l(this.f78467g, this.f78466f, this.f78473p, this.f78474q, this.f78475r);
        }
        this.f78477t = m0.d(n1VarL);
        this.f78473p = null;
        this.f78474q = null;
        this.f78475r = null;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78466f);
        parcel.writeInt(this.f78467g);
        parcel.writeByte(this.f78469i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f78470m);
        parcel.writeInt(this.f78471n);
        parcel.writeInt(this.f78472o);
        parcel.writeString(this.f78473p);
        parcel.writeString(this.f78474q);
        parcel.writeString(this.f78475r);
        parcel.writeString(this.f78477t);
        parcel.writeString(this.f78476s);
    }

    public final void x(String str) {
        int length = str.length();
        int i16 = this.f78470m;
        if (length != this.f78471n + i16 + this.f78472o) {
            return;
        }
        this.f78473p = str.substring(0, i16);
        int i17 = this.f78470m;
        this.f78474q = str.substring(i17, this.f78471n + i17);
        int i18 = this.f78470m;
        int i19 = this.f78471n;
        this.f78475r = str.substring(i18 + i19, i18 + i19 + this.f78472o);
    }

    public void y(String str, String str2, String str3) throws Throwable {
        if (m0.a(str, str2, str3) <= 102400) {
            this.f78469i = false;
            this.f78473p = str;
            this.f78474q = str2;
            this.f78475r = str3;
            return;
        }
        this.f78470m = m0.a(str);
        this.f78471n = m0.a(str2);
        this.f78472o = m0.a(str3);
        try {
            m0.e(this.f78476s, str, str2, str3);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiSetStorageTask", e16.getMessage(), null);
        }
        this.f78469i = true;
    }
}

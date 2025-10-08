package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class WepkgDownloadProcessTask extends BaseWepkgProcessTask {
    public static final Parcelable.Creator<WepkgDownloadProcessTask> CREATOR = new r();

    /* renamed from: h */
    public int f178135h;

    /* renamed from: i */
    public String f178136i;

    /* renamed from: m */
    public String f178137m;

    /* renamed from: n */
    public String f178138n;

    /* renamed from: o */
    public long f178139o;

    /* renamed from: p */
    public String f178140p;

    /* renamed from: q */
    public String f178141q;

    /* renamed from: r */
    public int f178142r;

    /* renamed from: s */
    public String f178143s;

    /* renamed from: t */
    public WePkgDownloader$IWepkgUpdateCallback$RetCode f178144t;

    /* renamed from: u */
    public Runnable f178145u;

    public /* synthetic */ WepkgDownloadProcessTask(Parcel parcel, q qVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f178145u;
        if (runnable != null) {
            ((d0) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        q qVar = new q(this);
        if (this.f178135h == 1) {
            em4.i.a().c(this.f178136i, qVar);
            return;
        }
        em4.i iVarA = em4.i.a();
        int i16 = this.f178135h;
        String str = this.f178136i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = this.f178137m;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f178138n;
        if (str3 == null) {
            str3 = "";
        }
        long j16 = this.f178139o;
        String str4 = this.f178140p;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.f178141q;
        if (str5 == null) {
            str5 = "";
        }
        iVarA.f(i16, str, "", str2, str3, j16, str4, "", str5, this.f178142r, qVar);
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void x(Parcel parcel) {
        this.f178135h = parcel.readInt();
        this.f178136i = parcel.readString();
        this.f178137m = parcel.readString();
        this.f178138n = parcel.readString();
        this.f178139o = parcel.readLong();
        this.f178140p = parcel.readString();
        this.f178141q = parcel.readString();
        this.f178142r = parcel.readInt();
        this.f178143s = parcel.readString();
        this.f178144t = (WePkgDownloader$IWepkgUpdateCallback$RetCode) parcel.readParcelable(WePkgDownloader$IWepkgUpdateCallback$RetCode.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void y(Parcel parcel, int i16) {
        parcel.writeInt(this.f178135h);
        parcel.writeString(this.f178136i);
        parcel.writeString(this.f178137m);
        parcel.writeString(this.f178138n);
        parcel.writeLong(this.f178139o);
        parcel.writeString(this.f178140p);
        parcel.writeString(this.f178141q);
        parcel.writeInt(this.f178142r);
        parcel.writeString(this.f178143s);
        parcel.writeParcelable(this.f178144t, i16);
    }

    public WepkgDownloadProcessTask() {
    }

    private WepkgDownloadProcessTask(Parcel parcel) {
        q(parcel);
    }
}

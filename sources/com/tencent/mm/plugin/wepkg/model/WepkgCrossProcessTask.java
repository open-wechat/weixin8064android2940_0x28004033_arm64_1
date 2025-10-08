package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class WepkgCrossProcessTask extends BaseWepkgProcessTask {
    public static final Parcelable.Creator<WepkgCrossProcessTask> CREATOR = new p();

    /* renamed from: h */
    public int f178127h;

    /* renamed from: i */
    public WepkgVersion f178128i;

    /* renamed from: m */
    public List f178129m;

    /* renamed from: n */
    public final WePkgDiffInfo f178130n;

    /* renamed from: o */
    public WepkgPreloadFile f178131o;

    /* renamed from: p */
    public List f178132p;

    /* renamed from: q */
    public String f178133q;

    /* renamed from: r */
    public Runnable f178134r;

    public /* synthetic */ WepkgCrossProcessTask(Parcel parcel, p pVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f178134r;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:401:0x0395  */
    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w() {
        /*
            Method dump skipped, instructions count: 1856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask.w():void");
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void x(Parcel parcel) {
        this.f178127h = parcel.readInt();
        this.f178128i = (WepkgVersion) parcel.readParcelable(WepkgVersion.class.getClassLoader());
        if (this.f178129m == null) {
            this.f178129m = new ArrayList();
        }
        parcel.readList(this.f178129m, WepkgVersion.class.getClassLoader());
        this.f178131o = (WepkgPreloadFile) parcel.readParcelable(WepkgPreloadFile.class.getClassLoader());
        if (this.f178132p == null) {
            this.f178132p = new ArrayList();
        }
        parcel.readList(this.f178132p, WepkgPreloadFile.class.getClassLoader());
        this.f178133q = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void y(Parcel parcel, int i16) {
        parcel.writeInt(this.f178127h);
        parcel.writeParcelable(this.f178128i, i16);
        if (this.f178129m == null) {
            this.f178129m = new ArrayList();
        }
        parcel.writeList(this.f178129m);
        parcel.writeParcelable(this.f178131o, i16);
        if (this.f178132p == null) {
            this.f178132p = new ArrayList();
        }
        parcel.writeList(this.f178132p);
        parcel.writeString(this.f178133q);
    }

    public WepkgCrossProcessTask() {
        this.f178127h = -1;
        this.f178128i = new WepkgVersion();
        this.f178129m = new ArrayList();
        this.f178130n = new WePkgDiffInfo();
        this.f178131o = new WepkgPreloadFile();
        this.f178132p = new ArrayList();
    }

    private WepkgCrossProcessTask(Parcel parcel) {
        q(parcel);
    }
}

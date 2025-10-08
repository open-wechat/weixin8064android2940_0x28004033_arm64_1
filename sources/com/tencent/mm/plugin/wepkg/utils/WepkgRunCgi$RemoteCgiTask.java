package com.tencent.mm.plugin.wepkg.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import java.util.HashSet;

/* loaded from: classes12.dex */
final class WepkgRunCgi$RemoteCgiTask extends MainProcessTask implements h3 {
    public static final Parcelable.Creator<WepkgRunCgi$RemoteCgiTask> CREATOR = new j();

    /* renamed from: f, reason: collision with root package name */
    public int f178268f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f178269g;

    /* renamed from: h, reason: collision with root package name */
    public int f178270h;

    /* renamed from: i, reason: collision with root package name */
    public String f178271i;

    /* renamed from: m, reason: collision with root package name */
    public o f178272m;

    /* renamed from: n, reason: collision with root package name */
    public o f178273n;

    /* renamed from: o, reason: collision with root package name */
    public i f178274o;

    public WepkgRunCgi$RemoteCgiTask() {
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        x(i16, i17, str, oVar);
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        int i16 = parcel.readInt();
        this.f178268f = i16;
        if (i16 == 1) {
            this.f178273n = k.b(parcel);
        } else {
            if (i16 != 2) {
                return;
            }
            this.f178269g = parcel.readInt();
            this.f178270h = parcel.readInt();
            this.f178271i = parcel.readString();
            this.f178272m = k.b(parcel);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        ((HashSet) n.f178287c).remove(this);
        i iVar = this.f178274o;
        if (iVar != null) {
            iVar.a(this.f178269g, this.f178270h, this.f178271i, this.f178272m);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        c3.d(this.f178273n, this, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f178268f);
        int i17 = this.f178268f;
        if (i17 == 1) {
            k.a(this.f178273n, parcel);
        } else {
            if (i17 != 2) {
                return;
            }
            parcel.writeInt(this.f178269g);
            parcel.writeInt(this.f178270h);
            parcel.writeString(this.f178271i);
            k.a(this.f178272m, parcel);
        }
    }

    public void x(int i16, int i17, String str, o oVar) {
        this.f178269g = i16;
        this.f178270h = i17;
        this.f178271i = str;
        this.f178272m = oVar;
        this.f178268f = 2;
        c();
    }

    public WepkgRunCgi$RemoteCgiTask(Parcel parcel) {
        q(parcel);
    }
}

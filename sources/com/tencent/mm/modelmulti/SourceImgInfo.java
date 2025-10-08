package com.tencent.mm.modelmulti;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.storage.i8;
import dv0.w1;
import dv0.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import un4.b;
import un4.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/modelmulti/SourceImgInfo;", "Landroid/os/Parcelable;", "dv0/w1", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class SourceImgInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f67117d;

    /* renamed from: e, reason: collision with root package name */
    public final int f67118e;

    /* renamed from: f, reason: collision with root package name */
    public static final w1 f67116f = new w1(null);
    public static final Parcelable.Creator<SourceImgInfo> CREATOR = new x1();

    public SourceImgInfo(String imgSourceUrl, int i16) {
        o.g(imgSourceUrl, "imgSourceUrl");
        this.f67117d = imgSourceUrl;
        this.f67118e = i16;
    }

    public static final SourceImgInfo a(i8 msgInfo) {
        SourceImgInfo sourceImgInfoA;
        w1 w1Var = f67116f;
        o.g(msgInfo, "msgInfo");
        String strJ = msgInfo.j();
        if (strJ == null || strJ.length() == 0) {
            sourceImgInfoA = null;
        } else {
            j jVar = new j();
            jVar.fromXml(strJ);
            sourceImgInfoA = w1Var.a(jVar);
        }
        if (sourceImgInfoA != null) {
            return sourceImgInfoA;
        }
        String str = msgInfo.G;
        if (str == null) {
            return null;
        }
        if (!(str.length() > 0)) {
            return null;
        }
        b bVar = new b();
        bVar.fromXml(str);
        return w1Var.a(bVar.r());
    }

    public final j b() {
        j jVar = new j();
        jVar.p(this.f67117d);
        jVar.o(this.f67118e);
        return jVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceImgInfo)) {
            return false;
        }
        SourceImgInfo sourceImgInfo = (SourceImgInfo) obj;
        return o.b(this.f67117d, sourceImgInfo.f67117d) && this.f67118e == sourceImgInfo.f67118e;
    }

    public int hashCode() {
        return (this.f67117d.hashCode() * 31) + Integer.hashCode(this.f67118e);
    }

    public String toString() {
        return "SourceImgInfo(imgSourceUrl=" + this.f67117d + ", bizType=" + this.f67118e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f67117d);
        out.writeInt(this.f67118e);
    }
}

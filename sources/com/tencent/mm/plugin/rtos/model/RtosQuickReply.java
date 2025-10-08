package com.tencent.mm.plugin.rtos.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pm3.e;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/rtos/model/RtosQuickReply;", "Landroid/os/Parcelable;", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class RtosQuickReply implements Parcelable {
    public static final Parcelable.Creator<RtosQuickReply> CREATOR = new e();

    /* renamed from: d */
    public final int f149248d;

    /* renamed from: e */
    public final String f149249e;

    public RtosQuickReply(int i16, String msg) {
        o.g(msg, "msg");
        this.f149248d = i16;
        this.f149249e = msg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RtosQuickReply)) {
            return false;
        }
        RtosQuickReply rtosQuickReply = (RtosQuickReply) obj;
        return this.f149248d == rtosQuickReply.f149248d && o.b(this.f149249e, rtosQuickReply.f149249e);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f149248d) * 31) + this.f149249e.hashCode();
    }

    public String toString() {
        return "RtosQuickReply(index=" + this.f149248d + ", msg=" + this.f149249e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f149248d);
        out.writeString(this.f149249e);
    }
}

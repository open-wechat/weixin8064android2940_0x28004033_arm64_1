package com.tencent.mm.plugin.rtos.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pm3.f;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/rtos/model/RtosQuickReplyList;", "Landroid/os/Parcelable;", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class RtosQuickReplyList implements Parcelable {
    public static final Parcelable.Creator<RtosQuickReplyList> CREATOR = new f();

    /* renamed from: d */
    public final ArrayList f149250d;

    public RtosQuickReplyList(ArrayList list) {
        o.g(list, "list");
        this.f149250d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RtosQuickReplyList) && o.b(this.f149250d, ((RtosQuickReplyList) obj).f149250d);
    }

    public int hashCode() {
        return this.f149250d.hashCode();
    }

    public String toString() {
        return "RtosQuickReplyList(list=" + this.f149250d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        ArrayList arrayList = this.f149250d;
        out.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((RtosQuickReply) it.next()).writeToParcel(out, i16);
        }
    }
}

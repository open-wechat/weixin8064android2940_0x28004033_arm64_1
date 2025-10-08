package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/skyline/nativeview/SkylineNativeViewManager$InnerMotionEvent", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class SkylineNativeViewManager$InnerMotionEvent implements Parcelable {
    public static final Parcelable.Creator<SkylineNativeViewManager$InnerMotionEvent> CREATOR = new u();

    /* renamed from: d */
    public final int f83686d;

    /* renamed from: e */
    public final int f83687e;

    /* renamed from: f */
    public final long f83688f;

    /* renamed from: g */
    public final List f83689g;

    /* renamed from: h */
    public final List f83690h;

    /* renamed from: i */
    public final List f83691i;

    public SkylineNativeViewManager$InnerMotionEvent(int i16, int i17, long j16, List pointerIds, List x16, List y16) {
        kotlin.jvm.internal.o.g(pointerIds, "pointerIds");
        kotlin.jvm.internal.o.g(x16, "x");
        kotlin.jvm.internal.o.g(y16, "y");
        this.f83686d = i16;
        this.f83687e = i17;
        this.f83688f = j16;
        this.f83689g = pointerIds;
        this.f83690h = x16;
        this.f83691i = y16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkylineNativeViewManager$InnerMotionEvent)) {
            return false;
        }
        SkylineNativeViewManager$InnerMotionEvent skylineNativeViewManager$InnerMotionEvent = (SkylineNativeViewManager$InnerMotionEvent) obj;
        return this.f83686d == skylineNativeViewManager$InnerMotionEvent.f83686d && this.f83687e == skylineNativeViewManager$InnerMotionEvent.f83687e && this.f83688f == skylineNativeViewManager$InnerMotionEvent.f83688f && kotlin.jvm.internal.o.b(this.f83689g, skylineNativeViewManager$InnerMotionEvent.f83689g) && kotlin.jvm.internal.o.b(this.f83690h, skylineNativeViewManager$InnerMotionEvent.f83690h) && kotlin.jvm.internal.o.b(this.f83691i, skylineNativeViewManager$InnerMotionEvent.f83691i);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f83686d) * 31) + Integer.hashCode(this.f83687e)) * 31) + Long.hashCode(this.f83688f)) * 31) + this.f83689g.hashCode()) * 31) + this.f83690h.hashCode()) * 31) + this.f83691i.hashCode();
    }

    public String toString() {
        return "InnerMotionEvent(action=" + this.f83686d + ", actionIndex=" + this.f83687e + ", time=" + this.f83688f + ", pointerIds=" + this.f83689g + ", x=" + this.f83690h + ", y=" + this.f83691i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f83686d);
        out.writeInt(this.f83687e);
        out.writeLong(this.f83688f);
        List list = this.f83689g;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeInt(((Number) it.next()).intValue());
        }
        List list2 = this.f83690h;
        out.writeInt(list2.size());
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            out.writeFloat(((Number) it5.next()).floatValue());
        }
        List list3 = this.f83691i;
        out.writeInt(list3.size());
        Iterator it6 = list3.iterator();
        while (it6.hasNext()) {
            out.writeFloat(((Number) it6.next()).floatValue());
        }
    }
}

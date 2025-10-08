package com.tencent.mm.plugin.magicbrush.base;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l23.e0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/base/MBJsEventBase;", "Landroid/os/Parcelable;", "mb-commons_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class MBJsEventBase implements Parcelable {
    public static final Parcelable.Creator<MBJsEventBase> CREATOR = new e0();

    /* renamed from: d, reason: collision with root package name */
    public final String f139165d;

    /* renamed from: e, reason: collision with root package name */
    public String f139166e;

    public MBJsEventBase(String name, String data) {
        o.g(name, "name");
        o.g(data, "data");
        this.f139165d = name;
        this.f139166e = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f139165d);
        out.writeString(this.f139166e);
    }

    public /* synthetic */ MBJsEventBase(String str, String str2, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? "" : str2);
    }
}

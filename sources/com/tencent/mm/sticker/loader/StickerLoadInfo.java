package com.tencent.mm.sticker.loader;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pu4.j;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/sticker/loader/StickerLoadInfo;", "Landroid/os/Parcelable;", "plugin-sticker_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerLoadInfo implements Parcelable {
    public static final Parcelable.Creator<StickerLoadInfo> CREATOR = new j();

    /* renamed from: d, reason: collision with root package name */
    public final int f183205d;

    /* renamed from: h, reason: collision with root package name */
    public int f183209h;

    /* renamed from: m, reason: collision with root package name */
    public int f183211m;

    /* renamed from: e, reason: collision with root package name */
    public String f183206e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f183207f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f183208g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f183210i = "";

    public StickerLoadInfo(int i16) {
        this.f183205d = i16;
    }

    public final String a() {
        if (this.f183205d == 0) {
            return this.f183206e;
        }
        String strA = z2.a(this.f183210i);
        o.d(strA);
        return strA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f183205d);
        dest.writeString(this.f183206e);
        dest.writeString(this.f183207f);
        dest.writeString(this.f183208g);
        dest.writeInt(this.f183209h);
        dest.writeString(this.f183210i);
        dest.writeInt(this.f183211m);
    }
}

package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
class WhiteListFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<WhiteListFileSystem> CREATOR;

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199448e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f199449f;

    static {
        Pattern.compile("^[0-9a-f]{32}");
        CREATOR = new n8();
    }

    public WhiteListFileSystem(Parcel parcel) {
        e8.a(parcel, WhiteListFileSystem.class, 1);
        this.f199448e = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199449f = parcel.createStringArray();
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return (q2) this.f199448e.b(map);
    }

    public String toString() {
        return "whiteList <- " + this.f199448e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, WhiteListFileSystem.class, 1);
        parcel.writeParcelable(this.f199448e, i16);
        parcel.writeStringArray(this.f199449f);
    }
}

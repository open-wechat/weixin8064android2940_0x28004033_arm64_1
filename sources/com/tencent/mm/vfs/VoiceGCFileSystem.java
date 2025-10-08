package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class VoiceGCFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<VoiceGCFileSystem> CREATOR = new i8();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f199446f;

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199447e;

    public VoiceGCFileSystem(FileSystem fileSystem) {
        this.f199447e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new k8(this, (q2) this.f199447e.b(map));
    }

    public String toString() {
        return "voiceGC <- " + this.f199447e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, VoiceGCFileSystem.class, 1);
        parcel.writeParcelable(this.f199447e, i16);
    }

    public VoiceGCFileSystem(Parcel parcel) {
        e8.a(parcel, VoiceGCFileSystem.class, 1);
        this.f199447e = (FileSystem) parcel.readParcelable(VoiceGCFileSystem.class.getClassLoader());
    }
}

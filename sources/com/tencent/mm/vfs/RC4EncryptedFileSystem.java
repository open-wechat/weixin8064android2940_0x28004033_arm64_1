package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes10.dex */
public class RC4EncryptedFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<RC4EncryptedFileSystem> CREATOR = new v4();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199432e;

    /* renamed from: f, reason: collision with root package name */
    public final v2 f199433f;

    /* renamed from: g, reason: collision with root package name */
    public final String f199434g;

    public RC4EncryptedFileSystem(FileSystem fileSystem, String str) {
        v2 v2Var = b3.F;
        this.f199433f = v2Var;
        if (v2Var == null) {
            throw new RuntimeException("Set global generator by calling setKeyGenerator(...) before initializing FileSystem objects.");
        }
        this.f199432e = fileSystem;
        this.f199434g = str;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        ((r7) this.f199433f).getClass();
        SecretKeySpec secretKeySpec = null;
        if (map.get("account") != null) {
            StringBuilder sb6 = new StringBuilder("KeyGen.generate: ");
            String str = this.f199434g;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("VFS.Debug", sb6.toString(), null);
            secretKeySpec = new SecretKeySpec(rj.k.h(((com.tencent.mm.sdk.platformtools.a3.q() ? rg0.j1.b().j() : new rj.v(rg0.m.i()).toString()) + str).getBytes()), "RC4");
        }
        if (secretKeySpec != null) {
            return new w4(this, (q2) this.f199432e.b(map), secretKeySpec);
        }
        throw new RuntimeException("Cannot generate key.");
    }

    @Override // com.tencent.mm.vfs.AbstractFileSystem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "rc4 <- " + this.f199432e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, RC4EncryptedFileSystem.class, 3);
        parcel.writeParcelable(this.f199432e, i16);
        parcel.writeString(this.f199434g);
    }

    public RC4EncryptedFileSystem(Parcel parcel, v4 v4Var) {
        e8.a(parcel, RC4EncryptedFileSystem.class, 3);
        v2 v2Var = b3.F;
        this.f199433f = v2Var;
        if (v2Var != null) {
            this.f199432e = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
            this.f199434g = parcel.readString();
            return;
        }
        throw new RuntimeException("Set global generator by calling setGlobalKeyGenerator(...) before initializing FileSystem objects.");
    }
}

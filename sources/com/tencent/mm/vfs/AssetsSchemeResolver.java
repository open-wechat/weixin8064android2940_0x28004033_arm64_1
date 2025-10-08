package com.tencent.mm.vfs;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.tencent.stubs.logger.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes10.dex */
public final class AssetsSchemeResolver extends SingletonSchemeResolver {
    public static final l CREATOR = new l(null);

    /* renamed from: d, reason: collision with root package name */
    public final AssetsFileSystem f199378d = new AssetsFileSystem(a3.f199467a.f199499d);

    public static final class AssetsFileSystem extends a implements FileSystem {
        public static final Parcelable.Creator<AssetsFileSystem> CREATOR = null;

        /* renamed from: e, reason: collision with root package name */
        public final AssetManager f199379e;

        public AssetsFileSystem(Context context) {
            this.f199379e = context.getAssets();
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean B(String str) throws IOException {
            try {
                a(str).close();
                return true;
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // com.tencent.mm.vfs.a
        public long D(String str, q2 q2Var, String str2, boolean z16) throws IOException {
            throw new IOException("Not implemented");
        }

        @Override // com.tencent.mm.vfs.q2
        public InputStream a(String str) throws FileNotFoundException {
            try {
                return this.f199379e.open(str);
            } catch (IOException e16) {
                if (e16 instanceof FileNotFoundException) {
                    throw ((FileNotFoundException) e16);
                }
                throw new FileNotFoundException(e16.getMessage());
            }
        }

        @Override // com.tencent.mm.vfs.a0
        public Object b(Map map) {
            return this;
        }

        @Override // com.tencent.mm.vfs.q2
        public OutputStream c(String str, boolean z16) throws FileNotFoundException {
            throw new FileNotFoundException("Cannot open files for writing on read-only filesystems");
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean d(String str, boolean z16) {
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean e(String str) {
            return false;
        }

        @Override // com.tencent.mm.vfs.q2
        public o2 g(String str) {
            return null;
        }

        @Override // com.tencent.mm.vfs.q2
        public Iterable list(String str) throws IOException {
            String strK = e8.k(str, true, false);
            try {
                String[] list = this.f199379e.list(strK);
                if (list == null) {
                    return null;
                }
                return new j65.l(Arrays.asList(list), new k(this, strK.isEmpty() ? strK : strK.concat("/")), null, false);
            } catch (IOException e16) {
                Log.e("VFS.AssetsFileSystem", e16, "Cannot list: " + strK);
                return null;
            }
        }

        @Override // com.tencent.mm.vfs.q2
        public x1 m(String str) throws IOException {
            try {
                InputStream inputStreamA = a(str);
                int iAvailable = inputStreamA.available();
                inputStreamA.close();
                int iLastIndexOf = str.lastIndexOf(47);
                return new x1(this, str, iLastIndexOf < 0 ? str : str.substring(iLastIndexOf + 1), iAvailable, 0L, 0L, false);
            } catch (IOException unused) {
                return null;
            }
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean o(String str, long j16) {
            return false;
        }

        @Override // com.tencent.mm.vfs.q2
        public int p() {
            return 12;
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean t(String str) {
            return false;
        }

        @Override // com.tencent.mm.vfs.a
        public String toString() {
            return "assets";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.tencent.mm.vfs.q2
        public FileSystem x() {
            return this;
        }

        @Override // com.tencent.mm.vfs.q2
        public Iterable y(String str) throws IOException {
            String strK = e8.k(str, true, false);
            try {
                String[] list = this.f199379e.list(strK);
                if (list == null) {
                    return null;
                }
                return Arrays.asList(list);
            } catch (IOException e16) {
                Log.e("VFS.AssetsFileSystem", e16, "Cannot list: " + strK);
                return null;
            }
        }

        @Override // com.tencent.mm.vfs.q2
        public String z(String str, boolean z16) {
            return null;
        }
    }

    public AssetsSchemeResolver(j jVar) {
    }

    @Override // com.tencent.mm.vfs.s5
    public Pair a(m5 m5Var, z7 z7Var) {
        String str = z7Var.f199965f;
        return Pair.create(this.f199378d, str == null ? "" : e8.k(str, true, true));
    }
}

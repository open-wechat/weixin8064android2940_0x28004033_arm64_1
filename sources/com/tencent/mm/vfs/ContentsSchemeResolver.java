package com.tencent.mm.vfs;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: classes10.dex */
public final class ContentsSchemeResolver extends SingletonSchemeResolver {
    public static final c0 CREATOR = new c0(null);

    /* renamed from: d, reason: collision with root package name */
    public final ContentProviderFileSystem f199386d = new ContentProviderFileSystem(a3.f199467a.f199499d);

    public static final class ContentProviderFileSystem extends a implements FileSystem {
        public static final Parcelable.Creator<ContentProviderFileSystem> CREATOR = null;

        /* renamed from: e, reason: collision with root package name */
        public final ContentResolver f199387e;

        public ContentProviderFileSystem(Context context) {
            this.f199387e = context.getContentResolver();
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean B(String str) {
            return m(str) != null;
        }

        @Override // com.tencent.mm.vfs.q2
        public InputStream a(String str) throws FileNotFoundException {
            try {
                InputStream inputStreamOpenInputStream = this.f199387e.openInputStream(Uri.parse(str));
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                throw new FileNotFoundException("ContentResolver returns null");
            } catch (RuntimeException e16) {
                throw ((FileNotFoundException) new FileNotFoundException(str + " cannot be opened: " + e16.getMessage()).initCause(e16));
            }
        }

        @Override // com.tencent.mm.vfs.a0
        public Object b(Map map) {
            return this;
        }

        @Override // com.tencent.mm.vfs.q2
        public OutputStream c(String str, boolean z16) throws FileNotFoundException {
            try {
                OutputStream outputStreamOpenOutputStream = this.f199387e.openOutputStream(Uri.parse(str), z16 ? "wa" : "w");
                if (outputStreamOpenOutputStream != null) {
                    return outputStreamOpenOutputStream;
                }
                throw new FileNotFoundException("ContentResolver returns null");
            } catch (RuntimeException e16) {
                throw ((FileNotFoundException) new FileNotFoundException(str + " cannot be opened: " + e16.getMessage()).initCause(e16));
            }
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
            try {
                return this.f199387e.delete(Uri.parse(str), null, null) >= 1;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        @Override // com.tencent.mm.vfs.q2
        public o2 g(String str) {
            return new o2();
        }

        @Override // com.tencent.mm.vfs.q2
        public Iterable list(String str) {
            return null;
        }

        @Override // com.tencent.mm.vfs.q2
        public x1 m(String str) throws Throwable {
            Cursor cursorQuery;
            Cursor cursor = null;
            try {
                cursorQuery = this.f199387e.query(Uri.parse(str), null, null, null, null);
                if (cursorQuery == null) {
                    e8.c(cursorQuery);
                    return null;
                }
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    int columnIndex2 = cursorQuery.getColumnIndex("_size");
                    if (!cursorQuery.moveToFirst()) {
                        e8.c(cursorQuery);
                        return null;
                    }
                    x1 x1Var = new x1(this, str, cursorQuery.getString(columnIndex), cursorQuery.getLong(columnIndex2), 0L, 0L, false);
                    e8.c(cursorQuery);
                    return x1Var;
                } catch (RuntimeException unused) {
                    e8.c(cursorQuery);
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    cursor = cursorQuery;
                    e8.c(cursor);
                    throw th;
                }
            } catch (RuntimeException unused2) {
                cursorQuery = null;
            } catch (Throwable th7) {
                th = th7;
            }
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean o(String str, long j16) {
            return false;
        }

        @Override // com.tencent.mm.vfs.q2
        public int p() {
            return 1;
        }

        @Override // com.tencent.mm.vfs.q2
        public boolean t(String str) {
            return false;
        }

        @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
        public ParcelFileDescriptor w(String str, String str2) throws FileNotFoundException {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f199387e.openFileDescriptor(Uri.parse(str), str2);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    return parcelFileDescriptorOpenFileDescriptor;
                }
                throw new FileNotFoundException("ContentResolver returns null");
            } catch (RuntimeException e16) {
                throw ((FileNotFoundException) new FileNotFoundException(str + " cannot be opened: " + e16.getMessage()).initCause(e16));
            }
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
        public Iterable y(String str) {
            return null;
        }

        @Override // com.tencent.mm.vfs.q2
        public String z(String str, boolean z16) {
            return null;
        }
    }

    public ContentsSchemeResolver(b0 b0Var) {
    }

    @Override // com.tencent.mm.vfs.s5
    public Pair a(m5 m5Var, z7 z7Var) {
        StringBuilder sb6 = new StringBuilder();
        String str = z7Var.f199963d;
        if (str != null) {
            sb6.append(str);
            sb6.append(':');
        }
        String str2 = z7Var.f199964e;
        if (str2 != null) {
            sb6.append("//");
            sb6.append(str2);
        }
        String str3 = z7Var.f199965f;
        if (str3 != null) {
            sb6.append(str3);
        }
        return Pair.create(this.f199386d, sb6.toString());
    }
}

package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import ie0.a;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes11.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new BitmapTeleporterCreator();
    private byte _hellAccFlag_;
    private final int zzac;
    private final int zzal;
    private ParcelFileDescriptor zznb;
    private Bitmap zznc;
    private boolean zznd;
    private File zzne;

    public BitmapTeleporter(int i16, ParcelFileDescriptor parcelFileDescriptor, int i17) {
        this.zzal = i16;
        this.zznb = parcelFileDescriptor;
        this.zzac = i17;
        this.zznc = null;
        this.zznd = false;
    }

    private static void zza(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private final FileOutputStream zzcj() throws IOException {
        File file = this.zzne;
        if (file == null) {
            throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
        }
        try {
            File fileCreateTempFile = File.createTempFile("teleporter", ".tmp", file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                this.zznb = ParcelFileDescriptor.open(fileCreateTempFile, 268435456);
                fileCreateTempFile.delete();
                return fileOutputStream;
            } catch (FileNotFoundException unused) {
                throw new IllegalStateException("Temporary file is somehow already deleted");
            }
        } catch (IOException e16) {
            throw new IllegalStateException("Could not create temporary file", e16);
        }
    }

    public Bitmap get() throws IOException {
        if (!this.zznd) {
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zznb));
            try {
                try {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    int i16 = dataInputStream.readInt();
                    int i17 = dataInputStream.readInt();
                    Bitmap.Config configValueOf = Bitmap.Config.valueOf(dataInputStream.readUTF());
                    dataInputStream.read(bArr);
                    zza(dataInputStream);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(configValueOf);
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/google/android/gms/common/data/BitmapTeleporter", "get", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    a.e(obj, bitmapCreateBitmap, "com/google/android/gms/common/data/BitmapTeleporter", "get", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
                    this.zznc = bitmapCreateBitmap;
                    this.zznd = true;
                } catch (IOException e16) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e16);
                }
            } catch (Throwable th6) {
                zza(dataInputStream);
                throw th6;
            }
        }
        return this.zznc;
    }

    public void release() throws IOException {
        if (this.zznd) {
            return;
        }
        try {
            this.zznb.close();
        } catch (IOException unused) {
        }
    }

    public void setTempDir(File file) {
        if (file == null) {
            throw new NullPointerException("Cannot set null temp directory");
        }
        this.zzne = file;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) throws IOException {
        if (this.zznb == null) {
            Bitmap bitmap = this.zznc;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(zzcj()));
            try {
                try {
                    dataOutputStream.writeInt(bArrArray.length);
                    dataOutputStream.writeInt(bitmap.getWidth());
                    dataOutputStream.writeInt(bitmap.getHeight());
                    dataOutputStream.writeUTF(bitmap.getConfig().toString());
                    dataOutputStream.write(bArrArray);
                } catch (IOException e16) {
                    throw new IllegalStateException("Could not write into unlinked file", e16);
                }
            } finally {
                zza(dataOutputStream);
            }
        }
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zzal);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zznb, i16 | 1, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzac);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        this.zznb = null;
    }

    public BitmapTeleporter(Bitmap bitmap) {
        this.zzal = 1;
        this.zznb = null;
        this.zzac = 0;
        this.zznc = bitmap;
        this.zznd = true;
    }
}

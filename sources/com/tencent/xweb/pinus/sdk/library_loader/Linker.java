package com.tencent.xweb.pinus.sdk.library_loader;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.SystemClock;
import com.tencent.cso.CsoLoader;
import gg5.w3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class Linker {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static final boolean DEBUG = true;
    public static final String EXTRA_LINKER_SHARED_RELROS = "org.chromium.base.android.linker.shared_relros";
    protected static final String LINKER_JNI_LIBRARY = "xweb_linker";
    private static final String TAG = "Linker";
    protected static final Object sLock = new Object();
    private static Linker sSingleton;
    private byte _hellAccFlag_;
    protected LibInfo mLibInfo;
    protected boolean mWaitForSharedRelros;
    protected boolean mInBrowserProcess = true;
    protected long mBaseLoadAddress = -1;
    protected int mState = 0;

    public static Linker getInstance() {
        Linker linker;
        synchronized (sLock) {
            if (sSingleton == null) {
                sSingleton = new LegacyLinker();
            }
            linker = sSingleton;
        }
        return linker;
    }

    public static long getRandomBaseLoadAddress() {
        long jNativeGetRandomBaseLoadAddress = nativeGetRandomBaseLoadAddress();
        w3.f(TAG, String.format("Random native base load address: 0x%x", Long.valueOf(jNativeGetRandomBaseLoadAddress)));
        return jNativeGetRandomBaseLoadAddress;
    }

    private void loadLinkerJniLibraryLocked() {
        w3.f(TAG, String.format("Loading lib%s.so", LINKER_JNI_LIBRARY));
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(LINKER_JNI_LIBRARY);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/xweb/pinus/sdk/library_loader/Linker", "loadLinkerJniLibraryLocked", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/xweb/pinus/sdk/library_loader/Linker", "loadLinkerJniLibraryLocked", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    private static native long nativeGetRandomBaseLoadAddress();

    private void setupBaseLoadAddressLocked() {
        if (this.mBaseLoadAddress == -1) {
            long randomBaseLoadAddress = getRandomBaseLoadAddress();
            this.mBaseLoadAddress = randomBaseLoadAddress;
            if (randomBaseLoadAddress == 0) {
                w3.g(TAG, "Disabling shared RELROs due address space pressure");
                this.mWaitForSharedRelros = false;
            }
        }
    }

    public abstract int createMemroyFile(String str);

    public final void disableSharedRelros() {
        w3.f(TAG, "disableSharedRelros() called");
        synchronized (sLock) {
            this.mInBrowserProcess = false;
            ensureInitializedLocked();
            this.mWaitForSharedRelros = false;
        }
    }

    public final void ensureInitializedLocked() {
        if (this.mState != 0) {
            return;
        }
        loadLinkerJniLibraryLocked();
        if (this.mInBrowserProcess) {
            setupBaseLoadAddressLocked();
        }
        this.mState = 1;
    }

    public final long getBaseLoadAddress() {
        long j16;
        synchronized (sLock) {
            ensureInitializedLocked();
            setupBaseLoadAddressLocked();
            w3.f(TAG, String.format("getBaseLoadAddress() returns 0x%x", Long.valueOf(this.mBaseLoadAddress)));
            j16 = this.mBaseLoadAddress;
        }
        return j16;
    }

    public final Bundle getSharedRelros() {
        synchronized (sLock) {
            if (this.mState != 2) {
                w3.f(TAG, "getSharedRelros() = null");
                return null;
            }
            LibInfo libInfo = this.mLibInfo;
            libInfo.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("libinfo", libInfo);
            w3.f(TAG, String.format("getSharedRelros() = %s", bundle.toString()));
            return bundle;
        }
    }

    public final void initServiceProcess(long j16) {
        w3.f(TAG, String.format("initServiceProcess(0x%x) called", Long.valueOf(j16)));
        synchronized (sLock) {
            ensureInitializedLocked();
            this.mInBrowserProcess = false;
            this.mWaitForSharedRelros = true;
            this.mBaseLoadAddress = j16;
        }
    }

    public final void loadLibrary(String str, boolean z16) {
        w3.f(TAG, String.format("loadLibrary: %s", str));
        synchronized (sLock) {
            loadLibraryImplLocked(str, z16);
        }
    }

    public final void loadLibraryByFd(String str, boolean z16, int i16, boolean z17) {
        w3.f(TAG, String.format("loadLibrary: %s, fd: %d", str, Integer.valueOf(i16)));
        synchronized (sLock) {
            loadLibraryByFdImplLocked(str, z16, i16, z17);
        }
    }

    public abstract void loadLibraryByFdImplLocked(String str, boolean z16, int i16, boolean z17);

    public abstract void loadLibraryImplLocked(String str, boolean z16);

    public final void provideSharedRelros(Bundle bundle) {
        w3.f(TAG, String.format("provideSharedRelros() called with %s", bundle));
        Object obj = sLock;
        synchronized (obj) {
            this.mLibInfo = (LibInfo) bundle.getParcelable("libinfo");
            obj.notifyAll();
        }
    }

    public void setApkFilePath(String str) {
    }

    public final void waitForSharedRelrosLocked() {
        w3.f(TAG, "waitForSharedRelros() called");
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (this.mLibInfo == null) {
            try {
                sLock.wait();
            } catch (InterruptedException unused) {
            }
        }
        w3.f(TAG, String.format("Time to wait for shared RELRO: %d ms", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)));
    }

    public static class LibInfo implements Parcelable {
        public static final Parcelable.Creator<LibInfo> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public String f204445d;

        /* renamed from: e, reason: collision with root package name */
        public final long f204446e;

        /* renamed from: f, reason: collision with root package name */
        public final long f204447f;

        /* renamed from: g, reason: collision with root package name */
        public final long f204448g;

        /* renamed from: h, reason: collision with root package name */
        public final long f204449h;

        /* renamed from: i, reason: collision with root package name */
        public int f204450i;

        public LibInfo() {
            this.f204450i = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) throws IOException {
            parcel.writeString(this.f204445d);
            parcel.writeLong(this.f204446e);
            parcel.writeLong(this.f204447f);
            parcel.writeLong(this.f204448g);
            parcel.writeLong(this.f204449h);
            parcel.writeInt(this.f204450i >= 0 ? 1 : 0);
            int i17 = this.f204450i;
            if (i17 >= 0) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i17);
                    parcelFileDescriptorFromFd.writeToParcel(parcel, 0);
                    parcelFileDescriptorFromFd.close();
                } catch (IOException e16) {
                    w3.d(Linker.TAG, "Can't write LibInfo file descriptor to parcel", e16);
                }
            }
        }

        public LibInfo(Parcel parcel) {
            this.f204450i = -1;
            this.f204445d = parcel.readString();
            this.f204446e = parcel.readLong();
            this.f204447f = parcel.readLong();
            this.f204448g = parcel.readLong();
            this.f204449h = parcel.readLong();
            if (parcel.readInt() != 0) {
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
                if (parcelFileDescriptor != null) {
                    this.f204450i = parcelFileDescriptor.detachFd();
                    return;
                }
                return;
            }
            this.f204450i = -1;
        }
    }
}

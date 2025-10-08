package com.tencent.mm.plugin.facedetect;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mars.Mars;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes13.dex */
public class FaceProNative {
    public static final int ROTFLIPHOR = 3;
    public static final int ROTFLIPLEFT = 4;
    public static final int ROTFLIPRIGHT = 5;
    public static final int ROTLEFT = 1;
    public static final int ROTRIGHT = 2;
    public static final int ROTSTABLE = 0;
    private static final String TAG = "MicroMsg.FaceProNative";
    private static final long TIMEOUT_CHECKER = 3600000;
    private static String[] cachedStr;
    public static volatile boolean hasDetectInit;
    private static long lastCheckTime;
    private long nativePtr;

    /* renamed from: com.tencent.mm.plugin.facedetect.FaceProNative$1 */
    public class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (FaceProNative.hasDetectInit) {
                return;
            }
            e.aa();
            int iNativeFacedetectInitBin = FaceProNative.nativeFacedetectInitBin(w6.O(s0.g(), 0, -1));
            if (iNativeFacedetectInitBin == -1) {
                m2.s(FaceProNative.TAG, "detectFaceCnt init failed: %s", s0.g());
            } else {
                m2.j(FaceProNative.TAG, "detectFaceCnt init:%d, %s", Integer.valueOf(iNativeFacedetectInitBin), s0.g());
                FaceProNative.hasDetectInit = true;
            }
        }
    }

    /* loaded from: classes12.dex */
    public static class FaceResult implements Parcelable {
        public static final Parcelable.Creator<FaceResult> CREATOR = new Parcelable.Creator<FaceResult>() { // from class: com.tencent.mm.plugin.facedetect.FaceProNative.FaceResult.1
            @Override // android.os.Parcelable.Creator
            public FaceResult createFromParcel(Parcel parcel) {
                return new FaceResult(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public FaceResult[] newArray(int i16) {
                return new FaceResult[i16];
            }
        };
        public byte[] data;
        public int result;
        public byte[] sidedata;

        /* renamed from: com.tencent.mm.plugin.facedetect.FaceProNative$FaceResult$1 */
        public class AnonymousClass1 implements Parcelable.Creator<FaceResult> {
            @Override // android.os.Parcelable.Creator
            public FaceResult createFromParcel(Parcel parcel) {
                return new FaceResult(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public FaceResult[] newArray(int i16) {
                return new FaceResult[i16];
            }
        }

        public FaceResult() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb6 = new StringBuilder("FaceResult{result=");
            sb6.append(this.result);
            sb6.append(", sidedataLen=");
            byte[] bArr = this.sidedata;
            sb6.append(bArr == null ? 0 : bArr.length);
            sb6.append(", dataLen=");
            byte[] bArr2 = this.data;
            sb6.append(bArr2 != null ? bArr2.length : 0);
            sb6.append('}');
            return sb6.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.result);
            parcel.writeByteArray(this.data);
            parcel.writeByteArray(this.sidedata);
        }

        public FaceResult(Parcel parcel) {
            this.result = parcel.readInt();
            this.data = parcel.createByteArray();
            this.sidedata = parcel.createByteArray();
        }
    }

    /* loaded from: classes8.dex */
    public static class FaceStatus implements Parcelable {
        public static final Parcelable.Creator<FaceStatus> CREATOR = new Parcelable.Creator<FaceStatus>() { // from class: com.tencent.mm.plugin.facedetect.FaceProNative.FaceStatus.1
            @Override // android.os.Parcelable.Creator
            public FaceStatus createFromParcel(Parcel parcel) {
                return new FaceStatus(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public FaceStatus[] newArray(int i16) {
                return new FaceStatus[i16];
            }
        };
        public Rect facerect;
        public float pitch;
        public int result;
        public float roll;
        public float[] xys;
        public float yaw;

        /* renamed from: com.tencent.mm.plugin.facedetect.FaceProNative$FaceStatus$1 */
        public class AnonymousClass1 implements Parcelable.Creator<FaceStatus> {
            @Override // android.os.Parcelable.Creator
            public FaceStatus createFromParcel(Parcel parcel) {
                return new FaceStatus(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public FaceStatus[] newArray(int i16) {
                return new FaceStatus[i16];
            }
        }

        public FaceStatus() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "FaceStatus{result=" + this.result + ", facerect=" + this.facerect + ", pitch=" + this.pitch + ", yaw=" + this.yaw + ", roll=" + this.roll + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.result);
            parcel.writeParcelable(this.facerect, i16);
            parcel.writeFloatArray(this.xys);
            parcel.writeFloat(this.pitch);
            parcel.writeFloat(this.yaw);
            parcel.writeFloat(this.roll);
        }

        public FaceStatus(Parcel parcel) {
            this.result = parcel.readInt();
            this.facerect = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
            this.xys = parcel.createFloatArray();
            this.pitch = parcel.readFloat();
            this.yaw = parcel.readFloat();
            this.roll = parcel.readFloat();
        }
    }

    static {
        tryLoadLibrary();
        cachedStr = null;
        lastCheckTime = -1L;
    }

    public FaceProNative() {
        e.aa();
        tryLoadLibrary();
        NativeConstructor();
    }

    private native void NativeConstructor();

    private native void NativeDestructor();

    public static native String addVerifyData2Jpg(String str, String str2, String str3);

    public static native int checkByNative();

    public static void checkInitDetectFace() {
        synchronized (FaceProNative.class) {
            m2.o(TAG, "checkInitDetectFace, hasDetectInit: %s", Boolean.valueOf(hasDetectInit));
            x3.h(new Runnable() { // from class: com.tencent.mm.plugin.facedetect.FaceProNative.1
                @Override // java.lang.Runnable
                public void run() {
                    if (FaceProNative.hasDetectInit) {
                        return;
                    }
                    e.aa();
                    int iNativeFacedetectInitBin = FaceProNative.nativeFacedetectInitBin(w6.O(s0.g(), 0, -1));
                    if (iNativeFacedetectInitBin == -1) {
                        m2.s(FaceProNative.TAG, "detectFaceCnt init failed: %s", s0.g());
                    } else {
                        m2.j(FaceProNative.TAG, "detectFaceCnt init:%d, %s", Integer.valueOf(iNativeFacedetectInitBin), s0.g());
                        FaceProNative.hasDetectInit = true;
                    }
                }
            });
        }
    }

    public static int detectFaceCnt(String str) {
        return 0;
    }

    public static native int engineVersion();

    public static String[] getDynamicValue(String str) {
        if (System.currentTimeMillis() - lastCheckTime >= TIMEOUT_CHECKER) {
            lastCheckTime = System.currentTimeMillis();
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str);
            if (!x8.K0(strD)) {
                try {
                    JSONArray jSONArray = new JSONArray(strD);
                    ArrayList arrayList = new ArrayList(5);
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        arrayList.add(jSONArray.getString(i16));
                    }
                    String[] strArr = new String[length];
                    cachedStr = strArr;
                    arrayList.toArray(strArr);
                } catch (JSONException e16) {
                    m2.n(TAG, e16, "hy: array resolve failed", new Object[0]);
                }
            }
        }
        return cachedStr;
    }

    public static native String getVAScanResult();

    public static native int nativeFacedetectInitBin(byte[] bArr);

    public static native void nativeFacedetectRelease();

    public static native int nativeFacedetectWithBitmap(Object obj);

    public static native boolean nativeInit();

    private static void tryLoadLibrary() {
        e.aa();
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("wechatvoicereco");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga(Mars.libMarsXlog);
    }

    public void destroy() {
        e.aa();
        NativeDestructor();
    }

    public native FaceStatus engineFaceProcess(byte[] bArr, int i16, int i17, int i18, int i19, int i26);

    public native int[] engineGetAllMotions();

    public native int engineGetCurrMotion();

    public native String engineGetCurrMotionData();

    public native int engineGroupChange();

    public native int engineInit(String str, byte[] bArr, String str2, String str3);

    public native int engineNextMotion();

    public native int engineRelease();

    public native int engineReleaseCurrMotion();

    public native FaceResult engineReleaseOut();

    public native int engineSetVoiceData(byte[] bArr);

    public native int engineStartRecord();

    public void finalize() throws Throwable {
        super.finalize();
        e.aa();
        NativeDestructor();
    }
}

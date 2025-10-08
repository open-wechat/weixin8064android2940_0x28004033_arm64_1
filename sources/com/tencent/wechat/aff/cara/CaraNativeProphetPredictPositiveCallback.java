package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraProphetProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeProphetPredictPositiveCallback extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeProphetPredictPositiveCallback(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeProphetPredictPositiveCallback(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeProphetPredictPositiveCallback(CaraNativeProphetPredictPositiveCallbackBase caraNativeProphetPredictPositiveCallbackBase) {
        this.zidlCreateName = "cara.CaraNativeProphetPredictPositiveCallback@Attach";
        jniCreateCaraNativeProphetPredictPositiveCallback("cara.CaraNativeProphetPredictPositiveCallback@Attach", this.zidlSvrIdentity, caraNativeProphetPredictPositiveCallbackBase);
    }

    public static CaraNativeProphetPredictPositiveCallback buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeProphetPredictPositiveCallback(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeProphetPredictPositiveCallback(String str, String str2, Object obj);

    private native void jniinvoke(long j16, byte[] bArr);

    public void invoke(CaraProphetProto.CaraPredictionPositive caraPredictionPositive) {
        jniinvoke(this.nativeHandler, caraPredictionPositive.toByteArray());
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public CaraNativeProphetPredictPositiveCallback(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeProphetPredictPositiveCallback(str, str2, null);
    }
}

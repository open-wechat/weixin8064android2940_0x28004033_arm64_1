package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes14.dex */
public class CaraCppFinderPublishProphet extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppFinderPublishProphet(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppFinderPublishProphet(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppFinderPublishProphet(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppFinderPublishProphet(str, str2, null);
    }

    public static CaraCppFinderPublishProphet buildZidlObjForHolder(String str, String str2) {
        return new CaraCppFinderPublishProphet(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppFinderPublishProphet(String str, String str2, Object obj);

    private native void jnipredict(long j16, String str, String[] strArr, String[] strArr2);

    private native void jnireportThatConsume(long j16, String str, boolean[] zArr);

    private native void jnireportThatExpose(long j16, String str, String[] strArr, boolean[] zArr);

    private native void jnireportThatPreload(long j16, String str, boolean[] zArr);

    public void predict(String str, CaraNativeFinderPublishProphetContext caraNativeFinderPublishProphetContext, CaraNativeProphetPredictPositiveCallback caraNativeProphetPredictPositiveCallback) {
        jnipredict(this.nativeHandler, str, ZidlUtil.javaObjToJni(caraNativeFinderPublishProphetContext), ZidlUtil.javaObjToJni(caraNativeProphetPredictPositiveCallback));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatConsume(String str, Optional<Boolean> optional) {
        jnireportThatConsume(this.nativeHandler, str, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public void reportThatExpose(String str, CaraNativeFinderPublishProphetContext caraNativeFinderPublishProphetContext, Optional<Boolean> optional) {
        jnireportThatExpose(this.nativeHandler, str, ZidlUtil.javaObjToJni(caraNativeFinderPublishProphetContext), ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public void reportThatPreload(String str, Optional<Boolean> optional) {
        jnireportThatPreload(this.nativeHandler, str, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public CaraCppFinderPublishProphet() {
        this.zidlCreateName = "cara.CaraCppFinderPublishProphet@Create";
        jniCreateCaraCppFinderPublishProphet("cara.CaraCppFinderPublishProphet@Create", this.zidlSvrIdentity, null);
    }
}

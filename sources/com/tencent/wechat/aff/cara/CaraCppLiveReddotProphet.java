package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes14.dex */
public class CaraCppLiveReddotProphet extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppLiveReddotProphet(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppLiveReddotProphet(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppLiveReddotProphet(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppLiveReddotProphet(str, str2, null);
    }

    public static CaraCppLiveReddotProphet buildZidlObjForHolder(String str, String str2) {
        return new CaraCppLiveReddotProphet(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppLiveReddotProphet(String str, String str2, Object obj);

    private native void jnipredict(long j16, String str, String[] strArr, String[] strArr2);

    private native void jnireportThatPreload(long j16, String str, boolean[] zArr);

    private native void jnireportThatReddotConsume(long j16, String str, boolean[] zArr);

    private native void jnireportThatReddotExpose(long j16, String str, boolean[] zArr, String[] strArr);

    public void predict(String str, CaraNativeLiveReddotProphetContext caraNativeLiveReddotProphetContext, CaraNativeProphetPredictPositiveCallback caraNativeProphetPredictPositiveCallback) {
        jnipredict(this.nativeHandler, str, ZidlUtil.javaObjToJni(caraNativeLiveReddotProphetContext), ZidlUtil.javaObjToJni(caraNativeProphetPredictPositiveCallback));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatPreload(String str, Optional<Boolean> optional) {
        jnireportThatPreload(this.nativeHandler, str, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public void reportThatReddotConsume(String str, Optional<Boolean> optional) {
        jnireportThatReddotConsume(this.nativeHandler, str, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public void reportThatReddotExpose(String str, Optional<Boolean> optional, CaraNativeLiveReddotProphetContext caraNativeLiveReddotProphetContext) {
        jnireportThatReddotExpose(this.nativeHandler, str, ZidlUtil.booleanJavaToJniOptional(optional), ZidlUtil.javaObjToJni(caraNativeLiveReddotProphetContext));
    }

    public CaraCppLiveReddotProphet() {
        this.zidlCreateName = "cara.CaraCppLiveReddotProphet@Create";
        jniCreateCaraCppLiveReddotProphet("cara.CaraCppLiveReddotProphet@Create", this.zidlSvrIdentity, null);
    }
}

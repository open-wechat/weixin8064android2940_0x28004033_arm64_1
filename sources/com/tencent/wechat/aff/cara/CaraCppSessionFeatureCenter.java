package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes14.dex */
public class CaraCppSessionFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppSessionFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppSessionFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppSessionFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppSessionFeatureCenter(str, str2, null);
    }

    public static CaraCppSessionFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraCppSessionFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppSessionFeatureCenter(String str, String str2, Object obj);

    private native void jnireportThatConsumeSession(long j16, String[] strArr);

    private native void jnireportThatSend(long j16, String[] strArr);

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatConsumeSession(CaraNativeConsumeSession caraNativeConsumeSession) {
        jnireportThatConsumeSession(this.nativeHandler, ZidlUtil.javaObjToJni(caraNativeConsumeSession));
    }

    public void reportThatSend(CaraNativeContact caraNativeContact) {
        jnireportThatSend(this.nativeHandler, ZidlUtil.javaObjToJni(caraNativeContact));
    }

    public CaraCppSessionFeatureCenter() {
        this.zidlCreateName = "cara.CaraCppSessionFeatureCenter@Create";
        jniCreateCaraCppSessionFeatureCenter("cara.CaraCppSessionFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

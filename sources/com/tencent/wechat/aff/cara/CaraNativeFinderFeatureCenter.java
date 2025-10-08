package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraFeatureProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeFinderFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeFinderFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeFinderFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeFinderFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeFinderFeatureCenter(str, str2, null);
    }

    public static CaraNativeFinderFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeFinderFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeFinderFeatureCenter(String str, String str2, Object obj);

    private native int jniauthIconType(long j16);

    private native int jnifansCount(long j16);

    private native boolean jnihasFinderAccount(long j16);

    private native boolean jniisRealName(long j16);

    private native int jnipostFeedCount(long j16);

    private native boolean jniwxPayAuthorization(long j16);

    public CaraFeatureProto.CaraFinderContactAuthType authIconType() {
        return CaraFeatureProto.CaraFinderContactAuthType.forNumber(jniauthIconType(this.nativeHandler));
    }

    public int fansCount() {
        return jnifansCount(this.nativeHandler);
    }

    public boolean hasFinderAccount() {
        return jnihasFinderAccount(this.nativeHandler);
    }

    public boolean isRealName() {
        return jniisRealName(this.nativeHandler);
    }

    public int postFeedCount() {
        return jnipostFeedCount(this.nativeHandler);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public boolean wxPayAuthorization() {
        return jniwxPayAuthorization(this.nativeHandler);
    }

    public CaraNativeFinderFeatureCenter() {
        this.zidlCreateName = "cara.CaraNativeFinderFeatureCenter@Create";
        jniCreateCaraNativeFinderFeatureCenter("cara.CaraNativeFinderFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

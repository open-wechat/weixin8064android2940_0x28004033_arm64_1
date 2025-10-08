package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraFeatureProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeLiveFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeLiveFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeLiveFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeLiveFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeLiveFeatureCenter(str, str2, null);
    }

    public static CaraNativeLiveFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeLiveFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeLiveFeatureCenter(String str, String str2, Object obj);

    private native int jnicurrentNetworkQuality(long j16);

    public CaraFeatureProto.CaraLiveNetworkQuality currentNetworkQuality() {
        return CaraFeatureProto.CaraLiveNetworkQuality.forNumber(jnicurrentNetworkQuality(this.nativeHandler));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public CaraNativeLiveFeatureCenter() {
        this.zidlCreateName = "cara.CaraNativeLiveFeatureCenter@Create";
        jniCreateCaraNativeLiveFeatureCenter("cara.CaraNativeLiveFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

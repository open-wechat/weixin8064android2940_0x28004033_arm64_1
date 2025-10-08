package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeSessionFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeSessionFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeSessionFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeSessionFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeSessionFeatureCenter(str, str2, null);
    }

    public static CaraNativeSessionFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeSessionFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeSessionFeatureCenter(String str, String str2, Object obj);

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public CaraNativeSessionFeatureCenter() {
        this.zidlCreateName = "cara.CaraNativeSessionFeatureCenter@Create";
        jniCreateCaraNativeSessionFeatureCenter("cara.CaraNativeSessionFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

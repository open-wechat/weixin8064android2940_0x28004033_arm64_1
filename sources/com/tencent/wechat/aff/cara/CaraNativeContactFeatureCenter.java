package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes14.dex */
public class CaraNativeContactFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeContactFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeContactFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeContactFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeContactFeatureCenter(str, str2, null);
    }

    public static CaraNativeContactFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeContactFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeContactFeatureCenter(String str, String str2, Object obj);

    private native String[] jnigetContactByUsername(long j16, String str);

    public Optional<CaraNativeContact> getContactByUsername(String str) {
        return ZidlUtil.jniToJavaObjOptional(jnigetContactByUsername(this.nativeHandler, str), new CaraNativeContactFeatureCenter$$a());
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public CaraNativeContactFeatureCenter() {
        this.zidlCreateName = "cara.CaraNativeContactFeatureCenter@Create";
        jniCreateCaraNativeContactFeatureCenter("cara.CaraNativeContactFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

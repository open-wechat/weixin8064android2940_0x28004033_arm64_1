package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeConsumeSession extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeConsumeSession(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeConsumeSession(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeConsumeSession(CaraNativeConsumeSessionBase caraNativeConsumeSessionBase) {
        this.zidlCreateName = "cara.CaraNativeConsumeSession@Attach";
        jniCreateCaraNativeConsumeSession("cara.CaraNativeConsumeSession@Attach", this.zidlSvrIdentity, caraNativeConsumeSessionBase);
    }

    public static CaraNativeConsumeSession buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeConsumeSession(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeConsumeSession(String str, String str2, Object obj);

    private native float jnistayTimeInterval(long j16);

    private native String jniusername(long j16);

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public float stayTimeInterval() {
        return jnistayTimeInterval(this.nativeHandler);
    }

    public String username() {
        return jniusername(this.nativeHandler);
    }

    public CaraNativeConsumeSession(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeConsumeSession(str, str2, null);
    }
}

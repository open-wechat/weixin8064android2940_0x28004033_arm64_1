package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeLiveCellProphetContext extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeLiveCellProphetContext(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeLiveCellProphetContext(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeLiveCellProphetContext(CaraNativeLiveCellProphetContextBase caraNativeLiveCellProphetContextBase) {
        this.zidlCreateName = "cara.CaraNativeLiveCellProphetContext@Attach";
        jniCreateCaraNativeLiveCellProphetContext("cara.CaraNativeLiveCellProphetContext@Attach", this.zidlSvrIdentity, caraNativeLiveCellProphetContextBase);
    }

    public static CaraNativeLiveCellProphetContext buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeLiveCellProphetContext(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeLiveCellProphetContext(String str, String str2, Object obj);

    private native boolean jniisHomePageLoaded(long j16);

    private native boolean jniisInHomePage(long j16);

    private native float jnipredictProbThreshold(long j16);

    public boolean isHomePageLoaded() {
        return jniisHomePageLoaded(this.nativeHandler);
    }

    public boolean isInHomePage() {
        return jniisInHomePage(this.nativeHandler);
    }

    public float predictProbThreshold() {
        return jnipredictProbThreshold(this.nativeHandler);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public CaraNativeLiveCellProphetContext(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeLiveCellProphetContext(str, str2, null);
    }
}

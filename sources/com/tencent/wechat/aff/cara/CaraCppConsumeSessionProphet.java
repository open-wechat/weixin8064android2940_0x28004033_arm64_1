package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class CaraCppConsumeSessionProphet extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppConsumeSessionProphet(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppConsumeSessionProphet(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppConsumeSessionProphet(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppConsumeSessionProphet(str, str2, null);
    }

    public static CaraCppConsumeSessionProphet buildZidlObjForHolder(String str, String str2) {
        return new CaraCppConsumeSessionProphet(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppConsumeSessionProphet(String str, String str2, Object obj);

    private native void jnireportThatConsumeSession(long j16, String[] strArr);

    private native void jnireportThatLoadSessions(long j16, String[] strArr);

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

    public void reportThatLoadSessions(ArrayList<String> arrayList) {
        jnireportThatLoadSessions(this.nativeHandler, ZidlUtil.stringListToArray(arrayList));
    }

    public CaraCppConsumeSessionProphet() {
        this.zidlCreateName = "cara.CaraCppConsumeSessionProphet@Create";
        jniCreateCaraCppConsumeSessionProphet("cara.CaraCppConsumeSessionProphet@Create", this.zidlSvrIdentity, null);
    }
}

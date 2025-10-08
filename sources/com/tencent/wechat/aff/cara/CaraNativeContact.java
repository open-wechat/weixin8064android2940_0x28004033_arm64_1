package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeContact extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeContact(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeContact(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeContact(CaraNativeContactBase caraNativeContactBase) {
        this.zidlCreateName = "cara.CaraNativeContact@Attach";
        jniCreateCaraNativeContact("cara.CaraNativeContact@Attach", this.zidlSvrIdentity, caraNativeContactBase);
    }

    public static CaraNativeContact buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeContact(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeContact(String str, String str2, Object obj);

    private native String jnigetDisplayName(long j16);

    private native boolean jniisGroup(long j16);

    private native boolean jniisMinimized(long j16);

    private native boolean jniisMute(long j16);

    private native boolean jniisOpenIM(long j16);

    private native boolean jniisPrivate(long j16);

    private native boolean jniisSessionStickyOnTop(long j16);

    private native String jniusername(long j16);

    public String getDisplayName() {
        return jnigetDisplayName(this.nativeHandler);
    }

    public boolean isGroup() {
        return jniisGroup(this.nativeHandler);
    }

    public boolean isMinimized() {
        return jniisMinimized(this.nativeHandler);
    }

    public boolean isMute() {
        return jniisMute(this.nativeHandler);
    }

    public boolean isOpenIM() {
        return jniisOpenIM(this.nativeHandler);
    }

    public boolean isPrivate() {
        return jniisPrivate(this.nativeHandler);
    }

    public boolean isSessionStickyOnTop() {
        return jniisSessionStickyOnTop(this.nativeHandler);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public String username() {
        return jniusername(this.nativeHandler);
    }

    public CaraNativeContact(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeContact(str, str2, null);
    }
}

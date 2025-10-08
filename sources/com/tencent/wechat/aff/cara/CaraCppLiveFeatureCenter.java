package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraFeatureProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes10.dex */
public class CaraCppLiveFeatureCenter extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppLiveFeatureCenter(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppLiveFeatureCenter(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppLiveFeatureCenter(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppLiveFeatureCenter(str, str2, null);
    }

    public static CaraCppLiveFeatureCenter buildZidlObjForHolder(String str, String str2) {
        return new CaraCppLiveFeatureCenter(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppLiveFeatureCenter(String str, String str2, Object obj);

    private native void jnireportThatCellConsume(long j16);

    private native void jnireportThatCellExpose(long j16);

    private native void jnireportThatReddotConsume(long j16, String str, String str2, float[] fArr);

    private native void jnireportThatReddotExpose(long j16, String str, String str2, float[] fArr);

    private native void jnisetUserActiveLevel(long j16, int i16);

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatCellConsume() {
        jnireportThatCellConsume(this.nativeHandler);
    }

    public void reportThatCellExpose() {
        jnireportThatCellExpose(this.nativeHandler);
    }

    public void reportThatReddotConsume(String str, String str2, Optional<Float> optional) {
        jnireportThatReddotConsume(this.nativeHandler, str, str2, ZidlUtil.floatJavaToJniOptional(optional));
    }

    public void reportThatReddotExpose(String str, String str2, Optional<Float> optional) {
        jnireportThatReddotExpose(this.nativeHandler, str, str2, ZidlUtil.floatJavaToJniOptional(optional));
    }

    public void setUserActiveLevel(CaraFeatureProto.CaraLiveUserActiveLevel caraLiveUserActiveLevel) {
        jnisetUserActiveLevel(this.nativeHandler, caraLiveUserActiveLevel.getNumber());
    }

    public CaraCppLiveFeatureCenter() {
        this.zidlCreateName = "cara.CaraCppLiveFeatureCenter@Create";
        jniCreateCaraCppLiveFeatureCenter("cara.CaraCppLiveFeatureCenter@Create", this.zidlSvrIdentity, null);
    }
}

package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraFeatureProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;

/* loaded from: classes14.dex */
public class CaraNativeJoinLiveQualityProphetContext extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraNativeJoinLiveQualityProphetContext(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraNativeJoinLiveQualityProphetContext(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraNativeJoinLiveQualityProphetContext(CaraNativeJoinLiveQualityProphetContextBase caraNativeJoinLiveQualityProphetContextBase) {
        this.zidlCreateName = "cara.CaraNativeJoinLiveQualityProphetContext@Attach";
        jniCreateCaraNativeJoinLiveQualityProphetContext("cara.CaraNativeJoinLiveQualityProphetContext@Attach", this.zidlSvrIdentity, caraNativeJoinLiveQualityProphetContextBase);
    }

    public static CaraNativeJoinLiveQualityProphetContext buildZidlObjForHolder(String str, String str2) {
        return new CaraNativeJoinLiveQualityProphetContext(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraNativeJoinLiveQualityProphetContext(String str, String str2, Object obj);

    private native String jniliveID(long j16);

    private native int jninetworkQuality(long j16);

    private native int jniscene(long j16);

    private native int jnivideoQuality(long j16);

    public String liveID() {
        return jniliveID(this.nativeHandler);
    }

    public CaraFeatureProto.CaraLiveNetworkQuality networkQuality() {
        return CaraFeatureProto.CaraLiveNetworkQuality.forNumber(jninetworkQuality(this.nativeHandler));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public int scene() {
        return jniscene(this.nativeHandler);
    }

    public CaraFeatureProto.CaraLiveVideoQuality videoQuality() {
        return CaraFeatureProto.CaraLiveVideoQuality.forNumber(jnivideoQuality(this.nativeHandler));
    }

    public CaraNativeJoinLiveQualityProphetContext(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraNativeJoinLiveQualityProphetContext(str, str2, null);
    }
}

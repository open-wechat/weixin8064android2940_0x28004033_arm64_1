package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraProphetProto;
import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes14.dex */
public class CaraCppJoinLiveQualityProphet extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppJoinLiveQualityProphet(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppJoinLiveQualityProphet(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppJoinLiveQualityProphet(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppJoinLiveQualityProphet(str, str2, null);
    }

    public static CaraCppJoinLiveQualityProphet buildZidlObjForHolder(String str, String str2) {
        return new CaraCppJoinLiveQualityProphet(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppJoinLiveQualityProphet(String str, String str2, Object obj);

    private native byte[] jnigetPrediction(long j16);

    private native void jnireportThatJoinLive(long j16, boolean[] zArr, String[] strArr);

    private native void jnireportThatLiveRoomLag(long j16, boolean[] zArr, String[] strArr);

    private native void jnistartPredict(long j16);

    private native void jnistopPredict(long j16);

    public Optional<CaraProphetProto.CaraPredictionPositive> getPrediction() {
        return ZidlUtil.messageJniToJavaOptional(CaraProphetProto.CaraPredictionPositive.getDefaultInstance(), jnigetPrediction(this.nativeHandler));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatJoinLive(Optional<Boolean> optional, CaraNativeJoinLiveQualityProphetContext caraNativeJoinLiveQualityProphetContext) {
        jnireportThatJoinLive(this.nativeHandler, ZidlUtil.booleanJavaToJniOptional(optional), ZidlUtil.javaObjToJni(caraNativeJoinLiveQualityProphetContext));
    }

    public void reportThatLiveRoomLag(Optional<Boolean> optional, CaraNativeJoinLiveQualityProphetContext caraNativeJoinLiveQualityProphetContext) {
        jnireportThatLiveRoomLag(this.nativeHandler, ZidlUtil.booleanJavaToJniOptional(optional), ZidlUtil.javaObjToJni(caraNativeJoinLiveQualityProphetContext));
    }

    public void startPredict() {
        jnistartPredict(this.nativeHandler);
    }

    public void stopPredict() {
        jnistopPredict(this.nativeHandler);
    }

    public CaraCppJoinLiveQualityProphet() {
        this.zidlCreateName = "cara.CaraCppJoinLiveQualityProphet@Create";
        jniCreateCaraCppJoinLiveQualityProphet("cara.CaraCppJoinLiveQualityProphet@Create", this.zidlSvrIdentity, null);
    }
}

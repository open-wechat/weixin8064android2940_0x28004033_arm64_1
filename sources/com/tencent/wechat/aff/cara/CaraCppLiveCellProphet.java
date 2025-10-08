package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.DestructorThread;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Optional;

/* loaded from: classes14.dex */
public class CaraCppLiveCellProphet extends ZidlBaseCaller {
    private Destructor destructor;

    public static class Destructor extends DestructorThread.Destructor {
        long nativeHandler;
        public String zidlIdentity;
        public String zidlSvrIdentity;

        public Destructor(Object obj, long j16) {
            super(obj);
        }

        public static native void jniDestroyCaraCppLiveCellProphet(long j16, String str, String str2);

        @Override // com.tencent.wechat.zidl2.DestructorThread.Destructor
        public void destruct() {
            jniDestroyCaraCppLiveCellProphet(this.nativeHandler, this.zidlIdentity, this.zidlSvrIdentity);
        }
    }

    public CaraCppLiveCellProphet(ZidlBaseCaller.ObjConstructorKey objConstructorKey, String str, String str2) {
        this.zidlCreateName = str;
        this.zidlSvrIdentity = str2;
        jniCreateCaraCppLiveCellProphet(str, str2, null);
    }

    public static CaraCppLiveCellProphet buildZidlObjForHolder(String str, String str2) {
        return new CaraCppLiveCellProphet(new ZidlBaseCaller.ObjConstructorKey(), str, str2);
    }

    private native void jniCreateCaraCppLiveCellProphet(String str, String str2, Object obj);

    private native void jnipredict(long j16, String[] strArr, String[] strArr2);

    private native void jnireportThatCellConsume(long j16, boolean[] zArr);

    private native void jnireportThatCellExpose(long j16, boolean[] zArr, String[] strArr);

    private native void jnireportThatPreload(long j16, boolean[] zArr);

    public void predict(CaraNativeLiveCellProphetContext caraNativeLiveCellProphetContext, CaraNativeProphetPredictPositiveCallback caraNativeProphetPredictPositiveCallback) {
        jnipredict(this.nativeHandler, ZidlUtil.javaObjToJni(caraNativeLiveCellProphetContext), ZidlUtil.javaObjToJni(caraNativeProphetPredictPositiveCallback));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseCaller
    public void readyForLifeCycle() {
        Destructor destructor = new Destructor(this, this.nativeHandler);
        this.destructor = destructor;
        destructor.nativeHandler = this.nativeHandler;
        destructor.zidlIdentity = this.zidlIdentity;
        destructor.zidlSvrIdentity = this.zidlSvrIdentity;
    }

    public void reportThatCellConsume(Optional<Boolean> optional) {
        jnireportThatCellConsume(this.nativeHandler, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public void reportThatCellExpose(Optional<Boolean> optional, CaraNativeLiveCellProphetContext caraNativeLiveCellProphetContext) {
        jnireportThatCellExpose(this.nativeHandler, ZidlUtil.booleanJavaToJniOptional(optional), ZidlUtil.javaObjToJni(caraNativeLiveCellProphetContext));
    }

    public void reportThatPreload(Optional<Boolean> optional) {
        jnireportThatPreload(this.nativeHandler, ZidlUtil.booleanJavaToJniOptional(optional));
    }

    public CaraCppLiveCellProphet() {
        this.zidlCreateName = "cara.CaraCppLiveCellProphet@Create";
        jniCreateCaraCppLiveCellProphet("cara.CaraCppLiveCellProphet@Create", this.zidlSvrIdentity, null);
    }
}

package com.tencent.ilink;

import com.tencent.ilink.base.IlinkLogConfig;
import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class IlinkLogManager extends ZidlBaseCaller {
    private static IlinkLogManager instance = new IlinkLogManager();
    ZIDL_AbazarEPK jniCaller = new ZIDL_AbazarEPK();

    public interface FilterLogEvent {
        void event(int i16, String str, String str2, String str3, int i17, String str4, long j16, long j17, long j18);
    }

    public interface WriteLogEvent {
        void event(int i16, String str, String str2, String str3, int i17, String str4, long j16, long j17, long j18);
    }

    private IlinkLogManager() {
        this.zidlCreateName = "ilink.IlinkLogManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("ilink2", "ilink2");
        this.jniCaller.ZIDL_AbazarEPC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public static IlinkLogManager buildZidlObjForHolder(String str, String str2, long j16) {
        return getInstance();
    }

    public static IlinkLogManager getInstance() {
        return instance;
    }

    public void close() {
        this.jniCaller.ZIDL_E(this.nativeHandler);
    }

    public void flush() {
        this.jniCaller.ZIDL_D(this.nativeHandler);
    }

    public void init(IlinkLogConfig ilinkLogConfig) {
        this.jniCaller.ZIDL_A(this.nativeHandler, ilinkLogConfig.toByteArrayOrNull());
    }

    public void open(String str, byte[] bArr) {
        this.jniCaller.ZIDL_B(this.nativeHandler, str, bArr);
    }

    public void subscribeFilterLogEvent(String str, FilterLogEvent filterLogEvent) {
        this.jniCaller.subscribeFilterLogEvent(str, filterLogEvent);
    }

    public void subscribeWriteLogEvent(String str, WriteLogEvent writeLogEvent) {
        this.jniCaller.subscribeWriteLogEvent(str, writeLogEvent);
    }

    public void unsubscribeFilterLogEvent(String str) {
        this.jniCaller.unsubscribeFilterLogEvent(str);
    }

    public void unsubscribeWriteLogEvent(String str) {
        this.jniCaller.unsubscribeWriteLogEvent(str);
    }

    public void write(int i16, String str, String str2, String str3, int i17, String str4, long j16, long j17, long j18) {
        this.jniCaller.ZIDL_C(this.nativeHandler, i16, str, str2, str3, i17, str4, j16, j17, j18);
    }
}

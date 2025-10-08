package com.tencent.mm.plugin.exdevice.jni;

/* loaded from: classes10.dex */
public final class Java2CExDevice {
    private static final String TAG = "Java2CExDevice";

    public static class AccessoryCmd {
        public long channelID;
        public int reqCmdID;
        public int respCmdID;
    }

    public static class LongWrapper {
        public long value;
    }

    private static native void cancelWCLanDeviceTask(int i16);

    public static void cancelWCLanDeviceTaskV2(int i16) {
        if (init()) {
            cancelWCLanDeviceTask(i16);
        }
    }

    private static native void closeBluetoothAccessoryLib();

    public static void closeBluetoothAccessoryLibV2() {
        if (init()) {
            closeBluetoothAccessoryLib();
        }
    }

    private static native int connectWCLanDevice(byte[] bArr, boolean z16);

    public static int connectWCLanDeviceV2(byte[] bArr, boolean z16) {
        if (init()) {
            return connectWCLanDevice(bArr, z16);
        }
        return -1;
    }

    private static native int createChannel(long j16, LongWrapper longWrapper);

    public static int createChannelV2(long j16, LongWrapper longWrapper) {
        if (init()) {
            return createChannel(j16, longWrapper);
        }
        return -1;
    }

    private static native void destroyChannel(long j16);

    public static void destroyChannelV2(long j16) {
        if (init()) {
            destroyChannel(j16);
        }
    }

    private static native int disconnectWCLanDevice(byte[] bArr);

    public static int disconnectWCLanDeviceV2(byte[] bArr) {
        if (init()) {
            return disconnectWCLanDevice(bArr);
        }
        return -1;
    }

    private static native int getWCLanDeviceService(byte[] bArr, byte[] bArr2);

    public static int getWCLanDeviceServiceV2(byte[] bArr, byte[] bArr2) {
        if (init()) {
            return getWCLanDeviceService(bArr, bArr2);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0071 A[Catch: all -> 0x00ea, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:57:0x003c, B:59:0x004d, B:61:0x006b, B:64:0x0071), top: B:85:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean init() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.jni.Java2CExDevice.init():boolean");
    }

    public static native void initBluetoothAccessoryLib();

    private static native void initWCLanDeviceLib();

    public static void initWCLanDeviceLibV2() {
        if (init()) {
            initWCLanDeviceLib();
        }
    }

    private static native void onBluetoothConnected(long j16);

    public static void onBluetoothConnectedV2(long j16) {
        if (init()) {
            onBluetoothConnected(j16);
        }
    }

    private static native void onBluetoothDisconnected(long j16);

    public static void onBluetoothDisconnectedV2(long j16) {
        if (init()) {
            onBluetoothDisconnected(j16);
        }
    }

    private static native void onBluetoothError(long j16, int i16);

    public static void onBluetoothErrorV2(long j16, int i16) {
        if (init()) {
            onBluetoothError(j16, i16);
        }
    }

    private static native void onBluetoothRecvData(long j16, byte[] bArr);

    public static void onBluetoothRecvDataV2(long j16, byte[] bArr) {
        if (init()) {
            onBluetoothRecvData(j16, bArr);
        }
    }

    private static native void onBluetoothSendDataCompleted(long j16);

    public static void onBluetoothSendDataCompletedV2(long j16) {
        if (init()) {
            onBluetoothSendDataCompleted(j16);
        }
    }

    private static native void onBluetoothSessionCreated(long j16, long j17, long j18);

    public static void onBluetoothSessionCreatedV2(long j16, long j17, long j18) {
        if (init()) {
            onBluetoothSessionCreated(j16, j17, j18);
        }
    }

    public static native void onCreate();

    private static native int readFileDataFromWCLanDevice(byte[] bArr, byte[] bArr2);

    public static int readFileDataFromWCLanDeviceV2(byte[] bArr, byte[] bArr2) {
        if (init()) {
            return readFileDataFromWCLanDevice(bArr, bArr2);
        }
        return -1;
    }

    private static native void releaseWCLanDeviceLib();

    public static void releaseWCLanDeviceLibV2() {
        if (init()) {
            releaseWCLanDeviceLib();
        }
    }

    private static native int sendFileToWCLanDevice(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static int sendFileToWCLanDeviceV2(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (init()) {
            return sendFileToWCLanDevice(bArr, bArr2, bArr3);
        }
        return -1;
    }

    private static native void setChannelSessionKey(long j16, byte[] bArr);

    public static void setChannelSessionKeyV2(long j16, byte[] bArr) {
        if (init()) {
            setChannelSessionKey(j16, bArr);
        }
    }

    private static native int startAirKiss(String str, String str2, byte[] bArr, long j16);

    public static int startAirKissV2(String str, String str2, byte[] bArr, long j16) {
        if (init()) {
            return startAirKiss(str, str2, bArr, j16);
        }
        return -1;
    }

    private static native int startAirKissWithInter(String str, String str2, byte[] bArr, long j16, int i16, int i17);

    public static int startAirKissWithInterV2(String str, String str2, byte[] bArr, long j16, int i16, int i17) {
        if (init()) {
            return startAirKissWithInter(str, str2, bArr, j16, i16, i17);
        }
        return -1;
    }

    private static native int startChannelService(long j16);

    public static int startChannelServiceV2(long j16) {
        if (init()) {
            return startChannelService(j16);
        }
        return -1;
    }

    private static native void startScanWCLanDevice(byte[] bArr, int i16);

    public static void startScanWCLanDeviceV2(byte[] bArr, int i16) {
        if (init()) {
            startScanWCLanDevice(bArr, i16);
        }
    }

    private static native int startTask(long j16, short s16, AccessoryCmd accessoryCmd, byte[] bArr);

    public static int startTaskV2(long j16, short s16, AccessoryCmd accessoryCmd, byte[] bArr) {
        if (init()) {
            return startTask(j16, s16, accessoryCmd, bArr);
        }
        return -1;
    }

    private static native void stopAirKiss();

    public static void stopAirKissV2() {
        if (init()) {
            stopAirKiss();
        }
    }

    private static native void stopChannelService(long j16);

    public static void stopChannelServiceV2(long j16) {
        if (init()) {
            stopChannelService(j16);
        }
    }

    private static native void stopScanWCLanDevice();

    public static void stopScanWCLanDeviceV2() {
        if (init()) {
            stopScanWCLanDevice();
        }
    }

    private static native void stopTask(long j16);

    public static void stopTaskV2(long j16) {
        if (init()) {
            stopTask(j16);
        }
    }

    private static native int useWCLanDeviceService(byte[] bArr, byte[] bArr2);

    public static int useWCLanDeviceServiceV2(byte[] bArr, byte[] bArr2) {
        if (init()) {
            return useWCLanDeviceService(bArr, bArr2);
        }
        return -1;
    }

    private static native int writeFileDataToWCLanDevice(byte[] bArr, byte[] bArr2);

    public static int writeFileDataToWCLanDeviceV2(byte[] bArr, byte[] bArr2) {
        if (init()) {
            return writeFileDataToWCLanDevice(bArr, bArr2);
        }
        return -1;
    }
}

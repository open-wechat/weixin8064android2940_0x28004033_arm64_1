package tq4;

import com.tencent.mm.pointers.PByteArray;

/* loaded from: classes11.dex */
public abstract class og {
    private static final String TAG = "MicroMsg.MMBase.Req";
    private com.tencent.mm.network.i cgiVerifyKeys;
    private lg mReqPackControl;
    private byte[] passKey;
    private boolean bShortSupport = true;
    private boolean useECDH = false;
    private boolean useAxSession = false;
    private long bufferSize = 0;
    private int iUin = 0;
    private int iClientVersion = 0;
    private byte[] sessionKey = new byte[0];
    private String sDeviceType = "";
    private String sDeviceID = "";
    private int iSceneStatus = 0;
    private bi rsaInfo = new bi("", "", 0);
    private int routeInfo = 0;
    private long ecdhEngine = 0;

    public long getBufferSize() {
        return this.bufferSize;
    }

    public String getCgiVerifyPrivateKey() {
        com.tencent.mm.network.i iVar = this.cgiVerifyKeys;
        return iVar != null ? iVar.f67905a : "";
    }

    public String getCgiVerifyPublicKey() {
        com.tencent.mm.network.i iVar = this.cgiVerifyKeys;
        return iVar != null ? iVar.f67906b : "";
    }

    public int getClientVersion() {
        return this.iClientVersion;
    }

    public int getCmdId() {
        return 0;
    }

    public String getDeviceID() {
        return this.sDeviceID;
    }

    public String getDeviceType() {
        return this.sDeviceType;
    }

    public long getECDHEngine() {
        return this.ecdhEngine;
    }

    public byte[] getPassKey() {
        return this.passKey;
    }

    public lg getReqPackControl() {
        return this.mReqPackControl;
    }

    public int getRouteInfo() {
        return this.routeInfo;
    }

    public bi getRsaInfo() {
        return this.rsaInfo;
    }

    public int getSceneStatus() {
        return this.iSceneStatus;
    }

    public byte[] getSessionKey() {
        return this.sessionKey;
    }

    public boolean getShortSupport() {
        return this.bShortSupport;
    }

    public int getUin() {
        return this.iUin;
    }

    public boolean isAxAuth() {
        return false;
    }

    public boolean isRawData() {
        return false;
    }

    public boolean packToNetMsg(PByteArray pByteArray) {
        return false;
    }

    public void setBufferSize(long j16) {
        this.bufferSize = j16;
    }

    public void setCGiVerifyKey(com.tencent.mm.network.i iVar) {
        this.cgiVerifyKeys = iVar;
    }

    public void setClientVersion(int i16) {
        this.iClientVersion = i16;
    }

    public void setDeviceID(String str) {
        this.sDeviceID = str;
    }

    public void setDeviceType(String str) {
        this.sDeviceType = str;
    }

    public void setEcdhEngine(long j16) {
        this.ecdhEngine = j16;
    }

    public void setPassKey(byte[] bArr) {
        this.passKey = bArr;
    }

    public void setReqPackControl(lg lgVar) {
        this.mReqPackControl = lgVar;
    }

    public void setRouteInfo(int i16) {
        this.routeInfo = i16;
    }

    public void setRsaInfo(bi biVar) {
        this.rsaInfo = biVar;
        Integer numValueOf = Integer.valueOf(getCmdId());
        Boolean boolValueOf = Boolean.valueOf(pf.f366649a);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths setRsaInfo cgi[%s], USE_ECDH[%b], stack[%s]", numValueOf, boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (pf.f366649a) {
            setUseECDH(true);
        }
    }

    public void setSceneStatus(int i16) {
        this.iSceneStatus = i16;
    }

    public void setSessionKey(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        this.sessionKey = bArr;
    }

    public void setShortSupport(boolean z16) {
        this.bShortSupport = z16;
    }

    public void setUin(int i16) {
        this.iUin = i16;
    }

    public void setUseAxsession(boolean z16) {
        this.useAxSession = z16;
    }

    public void setUseECDH(boolean z16) {
        this.useECDH = z16;
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(getCmdId());
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths setUseECDH[%s]  cgi[%s], stack[%s]", boolValueOf, numValueOf, new com.tencent.mm.sdk.platformtools.c4());
    }

    public boolean useAxSession() {
        return this.useAxSession;
    }

    public boolean useECDH() {
        return this.useECDH;
    }
}

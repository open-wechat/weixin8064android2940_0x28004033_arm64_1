package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import tq4.wh;
import tq4.yh;

/* loaded from: classes11.dex */
public abstract class t extends Binder implements v {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f67997d = 0;

    public t() {
        attachInterface(this, "com.tencent.mm.network.IDispatcher_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, final Parcel parcel, Parcel parcel2, int i17) {
        boolean z16;
        z2 z2Var;
        IInterface iInterfaceQueryLocalInterface;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IDispatcher_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IDispatcher_AIDL");
            return true;
        }
        o0 m0Var = null;
        b0 zVar = null;
        b0 zVar2 = null;
        c1 a1Var = null;
        e0 c0Var = null;
        y wVar = null;
        f1 d1Var = null;
        cx0.c aVar = null;
        yh whVar = null;
        switch (i16) {
            case 1:
                z0 z0VarC = w0.c(parcel.readStrongBinder());
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.tencent.mm.network.IOnGYNetEnd_AIDL");
                    m0Var = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof o0)) ? new m0(strongBinder) : (o0) iInterfaceQueryLocalInterface2;
                }
                int iE = ((g1) this).E(z0VarC, m0Var, parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iE);
                return true;
            case 2:
                ((g1) this).W0(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 3:
                AccInfo accInfo = ((g1) this).f67861n;
                parcel2.writeNoException();
                parcel2.writeStrongInterface(accInfo);
                return true;
            case 4:
                ((g1) this).reset();
                parcel2.writeNoException();
                return true;
            case 5:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.tencent.mm.protocal.MMSyncCheckCoder_AIDL");
                    whVar = (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof yh)) ? new wh(strongBinder2) : (yh) iInterfaceQueryLocalInterface3;
                }
                ((g1) this).Ce(whVar);
                parcel2.writeNoException();
                return true;
            case 6:
                ((g1) this).Y0(parcel.readString(), parcel.readString(), parcel.createIntArray(), parcel.createIntArray());
                parcel2.writeNoException();
                return true;
            case 7:
                String[] iPsString = MMLogic.getIPsString(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeStringArray(iPsString);
                return true;
            case 8:
                String networkServerIp = MMLogic.getNetworkServerIp();
                parcel2.writeNoException();
                parcel2.writeString(networkServerIp);
                return true;
            case 9:
                ((g1) this).J(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 10:
                ((g1) this).g0(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                ((g1) this).j0(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                ((g1) this).k();
                parcel2.writeNoException();
                return true;
            case 13:
                boolean zW = ((g1) this).W();
                parcel2.writeNoException();
                parcel2.writeInt(zW ? 1 : 0);
                return true;
            case 14:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder3.queryLocalInterface("com.tencent.mm.network.connpool.IConnPoolMoniter_AIDL");
                    aVar = (iInterfaceQueryLocalInterface4 == null || !(iInterfaceQueryLocalInterface4 instanceof cx0.c)) ? new cx0.a(strongBinder3) : (cx0.c) iInterfaceQueryLocalInterface4;
                }
                ((g1) this).K(aVar);
                parcel2.writeNoException();
                return true;
            case 15:
                ((g1) this).v(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
                x2 x2VarI = u2.i();
                parcel2.writeNoException();
                parcel2.writeStrongInterface(x2VarI);
                return true;
            case 17:
                String string = parcel.readString();
                ArrayList arrayList = new ArrayList();
                int hostByName = MMLogic.getHostByName(string, arrayList);
                parcel2.writeNoException();
                parcel2.writeInt(hostByName);
                parcel2.writeStringList(arrayList);
                return true;
            case 18:
                z16 = parcel.readInt() != 0;
                ArrayList arrayList2 = new ArrayList();
                int snsIpsForScene = MMLogic.getSnsIpsForScene(arrayList2, z16);
                parcel2.writeNoException();
                parcel2.writeInt(snsIpsForScene);
                parcel2.writeStringList(arrayList2);
                return true;
            case 19:
                String string2 = parcel.readString();
                z16 = parcel.readInt() != 0;
                ArrayList arrayList3 = new ArrayList();
                int snsIpsForSceneWithHostName = MMLogic.getSnsIpsForSceneWithHostName(arrayList3, string2, z16);
                parcel2.writeNoException();
                parcel2.writeInt(snsIpsForSceneWithHostName);
                parcel2.writeStringList(arrayList3);
                return true;
            case 20:
                String string3 = parcel.readString();
                int i18 = parcel.readInt();
                int i19 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList();
                int iCombineGetHostIps = MMLogic.combineGetHostIps(string3, i18, i19, arrayList4);
                parcel2.writeNoException();
                parcel2.writeInt(iCombineGetHostIps);
                parcel2.writeStringList(arrayList4);
                return true;
            case 21:
                MMLogic.reportFailIp(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 22:
                ((g1) this).a0(parcel.createStringArray(), parcel.createStringArray(), parcel.createIntArray());
                parcel2.writeNoException();
                return true;
            case 23:
                String[] strArrCreateStringArray = parcel.createStringArray();
                String[] strArrCreateStringArray2 = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                g1 g1Var = (g1) this;
                g1Var.f67859i.lock(g1Var.f67860m, "MMAutoAuth.addHostInfo");
                new k1(g1Var, 1000L, null, strArrCreateStringArray, strArrCreateStringArray2, iArrCreateIntArray).a(g1Var.f67867t);
                parcel2.writeNoException();
                return true;
            case 24:
                int iO0 = ((g1) this).O0(parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iO0);
                return true;
            case 25:
                int iY = ((g1) this).y(parcel.createIntArray(), parcel.readInt() != 0, parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iY);
                return true;
            case 26:
                int iF0 = ((g1) this).F0(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iF0);
                return true;
            case 27:
                com.tencent.mm.sdk.platformtools.m2.b();
                parcel2.writeNoException();
                return true;
            case 28:
                StnLogic.makesureLongLinkConnected();
                parcel2.writeNoException();
                return true;
            case 29:
                String ispId = MMLogic.getIspId();
                parcel2.writeNoException();
                parcel2.writeString(ispId);
                return true;
            case 30:
                int i26 = parcel.readInt();
                byte[] bArrCreateByteArray = parcel.createByteArray();
                synchronized (z2.class) {
                    if (z2.f68053b == null) {
                        z2.f68053b = new z2();
                    }
                    z2Var = z2.f68053b;
                }
                synchronized (z2Var) {
                    s.e.a(z2Var.f68054a.get(Integer.valueOf(i26)));
                    Object[] objArr = new Object[4];
                    objArr[0] = Integer.valueOf(i26);
                    objArr[1] = null;
                    int length = -1;
                    objArr[2] = Integer.valueOf(bArrCreateByteArray == null ? -1 : bArrCreateByteArray.length);
                    boolean z17 = x8.f182599a;
                    objArr[3] = new c4();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostPushEventHandler", "postEvent event:%s cb:%s data:%s [%s]", objArr);
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = Integer.valueOf(i26);
                    objArr2[1] = null;
                    if (bArrCreateByteArray != null) {
                        length = bArrCreateByteArray.length;
                    }
                    objArr2[2] = Integer.valueOf(length);
                    objArr2[3] = new c4();
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PostPushEventHandler", "postEvent cb == null  event:%s cb:%s data:%s [%s]", objArr2);
                }
                parcel2.writeNoException();
                parcel2.writeInt(-3);
                return true;
            case 31:
                StnLogic.setSignallingStrategy(parcel.readLong(), parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 32:
                StnLogic.keepSignalling();
                parcel2.writeNoException();
                return true;
            case 33:
                StnLogic.stopSignalling();
                parcel2.writeNoException();
                return true;
            case 34:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null && (iInterfaceQueryLocalInterface = strongBinder4.queryLocalInterface("com.tencent.mm.network.IOnReportKV_AIDL")) != null && (iInterfaceQueryLocalInterface instanceof t0)) {
                }
                u2.k().f68024i.getClass();
                parcel2.writeNoException();
                return true;
            case 35:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.tencent.mm.network.IWorkerCallback_AIDL");
                    d1Var = (iInterfaceQueryLocalInterface5 == null || !(iInterfaceQueryLocalInterface5 instanceof f1)) ? new d1(strongBinder5) : (f1) iInterfaceQueryLocalInterface5;
                }
                ((g1) this).f67869v = d1Var;
                parcel2.writeNoException();
                return true;
            case 36:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.tencent.mm.network.IIpxxCallback_AIDL");
                    wVar = (iInterfaceQueryLocalInterface6 == null || !(iInterfaceQueryLocalInterface6 instanceof y)) ? new w(strongBinder6) : (y) iInterfaceQueryLocalInterface6;
                }
                ((g1) this).f67870w = wVar;
                parcel2.writeNoException();
                return true;
            case 37:
                ((g1) this).D(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 38:
                ((g1) this).x(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 39:
                ((g1) this).i1(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 40:
                MMLogic.setMmtlsCtrlInfo(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 41:
                StnLogic.startNetworkAnalysis();
                parcel2.writeNoException();
                return true;
            case 42:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.tencent.mm.network.INetworkDiagnoseCallback_AIDL");
                    c0Var = (iInterfaceQueryLocalInterface7 == null || !(iInterfaceQueryLocalInterface7 instanceof e0)) ? new c0(strongBinder7) : (e0) iInterfaceQueryLocalInterface7;
                }
                ((g1) this).f67872y = c0Var;
                parcel2.writeNoException();
                return true;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                g1.B = parcel.readString();
                parcel2.writeNoException();
                return true;
            case 44:
                MMLogic.reportV6Status(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 45:
                MMLogic.forceUseV6(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 46:
                MMLogic.switchProcessActiveState(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 47:
                MMLogic.setDebugHost(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 48:
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                AccInfo accInfo2 = ((g1) this).f67861n;
                if (accInfo2 != null) {
                    accInfo2.D0(string4, string5);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "accinfo is empty", null);
                }
                parcel2.writeNoException();
                return true;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                String[] strArrF = ((g1) this).F();
                parcel2.writeNoException();
                parcel2.writeStringArray(strArrF);
                return true;
            case 50:
                MMLogic.clearMMtlsForbidenHostAndPsk();
                parcel2.writeNoException();
                return true;
            case 51:
                int mMtlsRegion = MMLogic.getMMtlsRegion();
                parcel2.writeNoException();
                parcel2.writeInt(mMtlsRegion);
                return true;
            case 52:
                String[] strArrE0 = ((g1) this).E0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStringArray(strArrE0);
                return true;
            case 53:
                MMLogic.setMMtlsRegion(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 54:
                MMLogic.setNetIdAndIsp(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 55:
                MMLogic.simpleTestCommand(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 56:
                int iAckActionNotify = MMLogic.ackActionNotify(parcel.readString(), parcel.readLong(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iAckActionNotify);
                return true;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                String string6 = parcel.readString();
                int i27 = parcel.readInt();
                int i28 = parcel.readInt();
                int i29 = parcel.readInt();
                int i36 = parcel.readInt();
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                byte[] bArrCreateByteArray3 = parcel.createByteArray();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.tencent.mm.network.ISpeedTestCallback_AIDL");
                    a1Var = (iInterfaceQueryLocalInterface8 == null || !(iInterfaceQueryLocalInterface8 instanceof c1)) ? new a1(strongBinder8) : (c1) iInterfaceQueryLocalInterface8;
                }
                int iDoLiveSpeedTest = MMLogic.doLiveSpeedTest(string6, i27, i28, i29, i36, bArrCreateByteArray2, bArrCreateByteArray3, a1Var);
                parcel2.writeNoException();
                parcel2.writeInt(iDoLiveSpeedTest);
                return true;
            case 58:
                long marsTimestamp = MMLogic.getMarsTimestamp();
                parcel2.writeNoException();
                parcel2.writeLong(marsTimestamp);
                return true;
            case a9.CTRL_INDEX /* 59 */:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.tencent.mm.network.IMMNetCommonCallback_AIDL");
                    zVar2 = (iInterfaceQueryLocalInterface9 == null || !(iInterfaceQueryLocalInterface9 instanceof b0)) ? new z(strongBinder9) : (b0) iInterfaceQueryLocalInterface9;
                }
                MMLogic.addMMNetCommonCallback(zVar2);
                parcel2.writeNoException();
                return true;
            case 60:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.tencent.mm.network.IMMNetCommonCallback_AIDL");
                    zVar = (iInterfaceQueryLocalInterface10 == null || !(iInterfaceQueryLocalInterface10 instanceof b0)) ? new z(strongBinder10) : (b0) iInterfaceQueryLocalInterface10;
                }
                MMLogic.removeMMNetCommonCallback(zVar);
                parcel2.writeNoException();
                return true;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                MMLogic.setCgiDebugIP(parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 62:
                byte[] bArrH = ((g1) this).H(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrH);
                return true;
            case 63:
                int i37 = parcel.readInt();
                final HashMap map = i37 >= 0 ? new HashMap() : null;
                IntStream.range(0, i37).forEach(new IntConsumer() { // from class: com.tencent.mm.network.t$$a
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i38) {
                        Parcel parcel3 = parcel;
                        map.put(parcel3.readString(), parcel3.readString());
                    }
                });
                boolean z18 = parcel.readInt() != 0;
                g1 g1Var2 = (g1) this;
                if (map != null && map.size() != 0) {
                    new o1(g1Var2, 1000L, null, map, z18).a(g1Var2.f67867t);
                }
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}

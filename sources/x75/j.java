package x75;

import bv4.n0;
import com.tencent.mm.plugin.voip.model.t1;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.voipmp.AudioDevice;
import com.tencent.pigeon.voipmp.AudioRouteInfo;
import i90.p0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import jt.r0;
import jt.s0;
import kotlin.jvm.internal.o;
import ph5.d0;
import up3.t;
import wk5.i0;

/* loaded from: classes13.dex */
public final class j extends w75.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k85.a audioFeature) {
        super(audioFeature);
        o.g(audioFeature, "audioFeature");
    }

    public final void a() {
        boolean zCa = ((t) ((p0) n0.c(p0.class))).Ca();
        int iFa = ((t) ((p0) n0.c(p0.class))).fa();
        int iGa = ((t) ((p0) n0.c(p0.class))).ga();
        m2.j("MicroMsg.MMILinkVoIPAudioApiImpl", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            f0.f167272b.C(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX, ByteBuffer.allocateDirect(8).order(ByteOrder.LITTLE_ENDIAN).put(bArr), 8);
            m2.j("MicroMsg.MMILinkVoIPAudioApiImpl", "WaveHAid, params:%d,%d,%d,%d,%d,%d,%d,%d, size:%d, buffer:%d,%d", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5]), Byte.valueOf(bArr[6]), Byte.valueOf(bArr[7]), 8, Byte.valueOf(byteBufferWrap.get()), Byte.valueOf(byteBufferWrap.get()));
        }
    }

    public final void b(long j16) {
        m2.j("MicroMsg.MMILinkVoIPAudioApiImpl", "putModelMd5() called with: sampleRate = " + j16, null);
        StringBuilder sb6 = new StringBuilder();
        t1 t1Var = t1.f166754a;
        t1Var.c(sb6, 112, j16 <= 16000 ? 3 : 4);
        if (sb6.length() > 0) {
            String string = sb6.toString();
            o.f(string, "toString(...)");
            byte[] bArrK = i0.k(string);
            f0 f0Var = f0.f167272b;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrK.length);
            byteBufferAllocateDirect.put(bArrK);
            f0Var.C(951, byteBufferAllocateDirect, bArrK.length);
        }
        StringBuilder sb7 = new StringBuilder();
        t1Var.c(sb7, 112, 13);
        if (sb7.length() > 0) {
            String string2 = sb7.toString();
            o.f(string2, "toString(...)");
            byte[] bArrK2 = i0.k(string2);
            f0 f0Var2 = f0.f167272b;
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArrK2.length);
            byteBufferAllocateDirect2.put(bArrK2);
            f0Var2.C(970, byteBufferAllocateDirect2, bArrK2.length);
        }
        if (j16 <= 16000) {
            StringBuilder sb8 = new StringBuilder();
            t1Var.c(sb8, 112, 7);
            if (sb8.length() > 0) {
                String string3 = sb8.toString();
                o.f(string3, "toString(...)");
                byte[] bArrK3 = i0.k(string3);
                f0 f0Var3 = f0.f167272b;
                ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(bArrK3.length);
                byteBufferAllocateDirect3.put(bArrK3);
                f0Var3.C(952, byteBufferAllocateDirect3, bArrK3.length);
            }
        }
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public AudioRouteInfo initAudioRouteInfo(AudioRouteInfo device) {
        o.g(device, "device");
        r0 r0VarSa = ((jk.g) ((s0) n0.c(s0.class))).sa(device.getDeviceType().ordinal() + 1);
        AudioDevice audioDevice = AudioDevice.values()[r0VarSa.f284104a - 1];
        String str = r0VarSa.f284105b;
        if (str == null) {
            str = "";
        }
        return new AudioRouteInfo(audioDevice, str);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public List queryAudioRouteInfos() {
        List<r0> listOb = ((jk.g) ((s0) n0.c(s0.class))).ob();
        ArrayList arrayList = new ArrayList(d0.q(listOb, 10));
        for (r0 r0Var : listOb) {
            AudioDevice audioDevice = AudioDevice.values()[r0Var.f284104a - 1];
            String str = r0Var.f284105b;
            if (str == null) {
                str = "";
            }
            arrayList.add(new AudioRouteInfo(audioDevice, str));
        }
        return ph5.n0.T0(arrayList);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public AudioRouteInfo queryCurrentAudioRouteInfo() {
        r0 r0VarFa = ((jk.g) ((s0) n0.c(s0.class))).fa();
        AudioDevice audioDevice = AudioDevice.values()[r0VarFa.f284104a - 1];
        String str = r0VarFa.f284105b;
        if (str == null) {
            str = "";
        }
        return new AudioRouteInfo(audioDevice, str);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean routeToDevice(AudioRouteInfo device, boolean z16) {
        o.g(device, "device");
        return false;
    }

    @Override // w75.g, com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean startPlay(boolean z16, long j16, long j17, long j18) {
        b(j16);
        a();
        super.startPlay(z16, j16, j17, j18);
        return true;
    }

    @Override // w75.g, com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean startPlayNew(boolean z16, long j16, long j17, long j18) {
        b(j16);
        a();
        super.startPlayNew(z16, j16, j17, j18);
        return true;
    }
}

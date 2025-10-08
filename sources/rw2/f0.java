package rw2;

import android.content.Context;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloudDef;
import ei0.v0;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.OptionalDataException;
import qb2.ab;
import qb2.nc;
import qw2.g1;
import rg0.j1;
import s00.x0;

/* loaded from: classes8.dex */
public final class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g0 f350322d;

    public f0(g0 g0Var) {
        this.f350322d = g0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        IOException e16;
        ObjectInputStream objectInputStream;
        this.f350322d.f350325e = false;
        byte[] bytes = ("MicroMsgGameLiveAudio" + j1.b().h()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        ObjectInputStream objectInputStream2 = null;
        m2.j("MicroMsg.GameLiveMainAudioMgrService", "try connect " + strG, null);
        LocalSocket localSocket = new LocalSocket();
        LocalSocketAddress localSocketAddress = new LocalSocketAddress(strG, LocalSocketAddress.Namespace.ABSTRACT);
        x0 x0Var = (x0) n0.c(x0.class);
        int i16 = 0;
        do {
            try {
                try {
                    localSocket.connect(localSocketAddress);
                    m2.j("MicroMsg.GameLiveMainAudioMgrService", "connected", null);
                    try {
                        objectInputStream = new ObjectInputStream(localSocket.getInputStream());
                        while (true) {
                            try {
                                Object unshared = objectInputStream.readUnshared();
                                kotlin.jvm.internal.o.e(unshared, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelive.audio.IPCData");
                                m0 m0Var = (m0) unshared;
                                byte[] bArr = m0Var.f350337d;
                                long j16 = m0Var.f350338e;
                                ((v4) x0Var).getClass();
                                v0 v0Var = nc.f334685c;
                                if (v0Var != null) {
                                    TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
                                    tRTCAudioFrame.data = bArr;
                                    tRTCAudioFrame.sampleRate = 44100;
                                    tRTCAudioFrame.channel = 2;
                                    tRTCAudioFrame.timestamp = j16;
                                    v0Var.R().mixExternalAudioFrame(tRTCAudioFrame);
                                }
                            } catch (IOException e17) {
                                e16 = e17;
                                if (e16 instanceof EOFException) {
                                    if (g0.f350323g && !this.f350322d.f350325e) {
                                        m2.e("MicroMsg.GameLiveMainAudioMgrService", "game crashed!", null);
                                        Context context = a3.f181960a;
                                        ((v4) x0Var).getClass();
                                        nc ncVar = nc.f334681a;
                                        ah0.v.V(new ab(true, context));
                                        ((j20.u) n0.c(j20.u.class)).sa(j20.j.f276136m);
                                        ((g1) n0.c(g1.class)).da(false);
                                    }
                                    m2.j("MicroMsg.GameLiveMainAudioMgrService", "zbqll:eof got, quit", null);
                                } else if (e16 instanceof OptionalDataException) {
                                    m2.j("MicroMsg.GameLiveMainAudioMgrService", "zbqll:optional data got, quit", null);
                                } else {
                                    m2.n("MicroMsg.GameLiveMainAudioMgrService", e16, "zbqll:read object io exception", new Object[0]);
                                }
                                if (objectInputStream != null) {
                                    objectInputStream.close();
                                }
                                localSocket.close();
                                m2.j("MicroMsg.GameLiveMainAudioMgrService", "audio task quit " + this.f350322d.f350325e, null);
                                if (this.f350322d.f350325e) {
                                    this.f350322d.f350324d.execute(this);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (IOException e18) {
                        e16 = e18;
                        objectInputStream = null;
                    } catch (Throwable th6) {
                        th = th6;
                        if (objectInputStream2 != null) {
                            objectInputStream2.close();
                        }
                        localSocket.close();
                        throw th;
                    }
                } catch (IOException e19) {
                    m2.n("MicroMsg.GameLiveMainAudioMgrService", e19, "connect io exception, retry", new Object[0]);
                    Thread.sleep(500L);
                    i16++;
                }
            } catch (Throwable th7) {
                th = th7;
                objectInputStream2 = localSocketAddress;
            }
        } while (i16 <= 1);
        m2.e("MicroMsg.GameLiveMainAudioMgrService", "connect fail", null);
    }
}

package gi0;

import ae2.i;
import ah0.v;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import com.tencent.trtc.TRTCStatistics;
import ei0.v0;
import ei0.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki0.c0;
import ki0.m;
import ki0.q;
import ki0.t;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.l;
import md2.k4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import qa2.s;
import qb2.nc;
import qh0.g;
import vh0.p;
import vi0.g0;
import vi0.m1;
import wk5.i0;
import zd2.p2;

/* loaded from: classes3.dex */
public class d extends TRTCCloudListener {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f247244a;

    public d(f fVar) {
        this.f247244a = new WeakReference(fVar);
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onAudioEffectFinished(int i16, int i17) {
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onAudioRouteChanged(int i16, int i17) {
        i iVar;
        i2 i2Var;
        m2.j("TRTCCloudListenerImpl", "onAudioRouteChanged: newRoute = " + i16 + " oldRoute = " + i17, null);
        if (((f) this.f247244a.get()) == null || g.f336980b == null) {
            return;
        }
        nc ncVar = nc.f334681a;
        ae2.g gVar = (ae2.g) ncVar.i(ae2.g.class);
        if (gVar != null && gVar.F3()) {
            ae2.e eVar = (ae2.e) ncVar.i(ae2.e.class);
            ae2.e eVar2 = eVar != null ? (ae2.e) eVar.business(ae2.e.class) : null;
            if (eVar2 != null) {
                eVar2.f2604o = false;
            }
            ae2.e eVar3 = (ae2.e) ncVar.i(ae2.e.class);
            if (eVar3 != null && (i2Var = eVar3.f2606q) != null) {
                ((g3) i2Var).i(Integer.valueOf(i16));
            }
            ae2.g gVar2 = (ae2.g) ncVar.i(ae2.g.class);
            if (gVar2 == null || (iVar = gVar2.f2613n) == null) {
                return;
            }
            zd2.a aVar = iVar.f2641o;
            zd2.a aVar2 = iVar.f2640n;
            zd2.a aVar3 = iVar.f2638l;
            zd2.a aVar4 = iVar.f2642p;
            zd2.a aVar5 = iVar.f2639m;
            if (i16 == 0) {
                aVar.c();
                zd2.a.b(aVar4, false, 1, null);
                zd2.a.b(aVar5, false, 1, null);
                zd2.a.b(aVar3, false, 1, null);
                zd2.a.b(aVar2, false, 1, null);
                return;
            }
            if (i16 == 1) {
                aVar4.c();
                zd2.a.b(aVar, false, 1, null);
                zd2.a.b(aVar5, false, 1, null);
                zd2.a.b(aVar3, false, 1, null);
                zd2.a.b(aVar2, false, 1, null);
                return;
            }
            if (i16 == 2) {
                aVar5.c();
                zd2.a.b(aVar4, false, 1, null);
                zd2.a.b(aVar5, false, 1, null);
                zd2.a.b(aVar3, false, 1, null);
                zd2.a.b(aVar2, false, 1, null);
                return;
            }
            if (i16 == 3) {
                aVar3.c();
                zd2.a.b(aVar4, false, 1, null);
                zd2.a.b(aVar5, false, 1, null);
                zd2.a.b(aVar, false, 1, null);
                zd2.a.b(aVar2, false, 1, null);
                return;
            }
            if (i16 != 4) {
                return;
            }
            aVar2.c();
            zd2.a.b(aVar4, false, 1, null);
            zd2.a.b(aVar5, false, 1, null);
            zd2.a.b(aVar3, false, 1, null);
            zd2.a.b(aVar, false, 1, null);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onConnectOtherRoom(String str, int i16, String str2) {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            m2.j("MicroMsg.LiveCore", "onConnectOtherRoom, userID:" + str + ", err:" + i16 + ", errMsg:$" + str2, null);
            if (i16 == 0) {
                Bundle bundle = new Bundle();
                bundle.putString("KEY_USERID", str);
                sh0.i iVar = v0Var.A;
                if (iVar != null) {
                    iVar.callback(8, bundle);
                }
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onConnectionLost() {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            m2.e("MicroMsg.LiveCore", "onConnectionLost", null);
            sh0.i iVar = ((v0) fVar).A;
            if (iVar != null) {
                iVar.callback(31, null);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onConnectionRecovery() {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            m2.j("MicroMsg.LiveCore", "onConnectionRecovery", null);
            sh0.i iVar = v0Var.A;
            if (iVar != null) {
                iVar.callback(32, null);
            }
            c0 c0VarS = v0Var.S();
            c0VarS.getClass();
            m2.j("TRTCRemoteUserManager", "onConnectionRecovery", null);
            q qVar = c0VarS.f289604w;
            if (qVar != null) {
                v.V(new m(qVar));
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onDisConnectOtherRoom(int i16, String str) {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            m2.j("MicroMsg.LiveCore", "onDisConnectOtherRoom, err:" + i16 + ", errMsg:" + str, null);
            if (i16 == 0) {
                Bundle bundle = new Bundle();
                sh0.i iVar = v0Var.A;
                if (iVar != null) {
                    iVar.callback(9, bundle);
                }
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onEnterRoom(long j16) {
        m2.j("TRTCCloudListenerImpl", "onEnterRoom: elapsed = " + j16, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.e(j16);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onError(int i16, String str, Bundle bundle) {
        m2.j("TRTCCloudListenerImpl", "onError: errCode = " + i16 + " errMsg = " + str, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.o(i16, str, bundle);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onExitRoom(int i16) {
        m2.j("TRTCCloudListenerImpl", "onExitRoom: reason = " + i16, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.a(i16);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onFirstVideoFrame(String str, int i16, int i17, int i18) {
        m2.j("TRTCCloudListenerImpl", "onFirstVideoFrame: userId = " + str + " streamType = " + i16 + " width = " + i17 + " height = " + i18, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.f(str, i16, i17, i18);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onNetworkQuality(TRTCCloudDef.TRTCQuality tRTCQuality, ArrayList arrayList) {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            int i16 = tRTCQuality != null ? tRTCQuality.quality : 0;
            if (i16 != 0) {
                i16 = i16 <= 2 ? 0 : i16 <= 4 ? 1 : i16 < 6 ? 2 : 3;
            }
            v0Var.Q = tRTCQuality != null ? tRTCQuality.quality : 0;
            p pVar = v0Var.D;
            int i17 = pVar.f381736j;
            if (i17 != 3 && i16 == 3) {
                v0Var.w(1);
            } else if (i17 == 3 && i16 != 3) {
                v0Var.k0(1);
            }
            if (pVar.f381736j != i16) {
                pVar.f381736j = i16;
                m2.j("MicroMsg.LiveCore", "onNetworkQuality, local:" + i16, null);
            }
            int i18 = w4.i(a3.f181960a);
            if (pVar.f381737k != i18) {
                pVar.f381737k = i18;
            }
            sh0.i iVar = v0Var.A;
            if (iVar != null) {
                sh0.i.a(iVar, 3, null, 2, null);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onRecvCustomCmdMsg(String str, int i16, int i17, byte[] bArr) {
        if (((f) this.f247244a.get()) != null) {
            m2.j("MicroMsg.LiveCore", "onRecvCustomCmdMsg userId:" + str, null);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onRecvSEIMsg(String str, byte[] bArr) {
        vh0.g gVar;
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            vh0.i iVar = v0Var.C;
            int i16 = (iVar == null || (gVar = iVar.f381704b) == null) ? 0 : gVar.f381694n;
            if (i16 > 0) {
                l.d(v0Var.X, null, null, new ei0.f(i16, bArr, v0Var, null), 3, null);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onRemoteUserEnterRoom(String str) throws JSONException {
        Object next;
        Object obj = null;
        m2.j("TRTCCloudListenerImpl", "onRemoteUserEnterRoom: userId = " + str, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            String debugText = "[sdk]onRemoteUserEnterRoom:" + str;
            o.g(debugText, "debugText");
            m2.j("MicroMsg.LiveCore", debugText, null);
            if (g.f336980b != null && k4.f304092a.B1()) {
                s sVar = s.f334078a;
                String str2 = str == null ? "" : str;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                String string = jSONObject.toString();
                o.f(string, "toString(...)");
                sVar.e(6, str2, i0.r(string, ",", ";", false));
                p2 p2Var = (p2) nc.f334681a.i(p2.class);
                if (p2Var != null) {
                    List list = p2Var.f443992v;
                    o.f(list, "<get-reportAudienceMicUserList>(...)");
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (o.b(((xd2.p) next).f422719a, str)) {
                                    break;
                                }
                            }
                        }
                    }
                    if (((xd2.p) next) != null) {
                        s.f334078a.e(4, str == null ? "" : str, "");
                    }
                    List list2 = p2Var.f443993w;
                    o.f(list2, "<get-reportAnchorMicUserList>(...)");
                    synchronized (list2) {
                        Iterator it5 = list2.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            Object next2 = it5.next();
                            if (o.b(((xd2.p) next2).f422719a, str)) {
                                obj = next2;
                                break;
                            }
                        }
                    }
                    if (((xd2.p) obj) != null) {
                        s.f334078a.e(2, str == null ? "" : str, "");
                    }
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("live_user_id", str);
            sh0.i iVar = v0Var.A;
            if (iVar != null) {
                iVar.callback(36, bundle);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onRemoteUserLeaveRoom(String str, int i16) {
        m2.j("TRTCCloudListenerImpl", "onRemoteUserLeaveRoom: userId = " + str + " reason = " + i16, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.k(str, i16);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onStatistics(TRTCStatistics tRTCStatistics) throws JSONException {
        String string;
        String string2;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList2;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics2;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList3;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics3;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList4;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics4;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList5;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics5;
        ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList6;
        TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics6;
        vh0.g gVar;
        vh0.g gVar2;
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            Bundle bundle = new Bundle();
            oh5.g gVar3 = m1.f382062a;
            if (tRTCStatistics != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appCpu", tRTCStatistics.appCpu);
                jSONObject.put("systemCpu", tRTCStatistics.systemCpu);
                jSONObject.put("rtt", tRTCStatistics.rtt);
                jSONObject.put("upLoss", tRTCStatistics.upLoss);
                jSONObject.put("downLoss", tRTCStatistics.downLoss);
                jSONObject.put("sendBytes", tRTCStatistics.sendBytes);
                jSONObject.put("receiveBytes", tRTCStatistics.receiveBytes);
                ArrayList<TRTCStatistics.TRTCLocalStatistics> arrayList7 = tRTCStatistics.localArray;
                JSONArray jSONArray = new JSONArray();
                if (arrayList7 != null) {
                    for (TRTCStatistics.TRTCLocalStatistics tRTCLocalStatistics7 : arrayList7) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("width", tRTCLocalStatistics7.width);
                        jSONObject2.put("height", tRTCLocalStatistics7.height);
                        jSONObject2.put("frameRate", tRTCLocalStatistics7.frameRate);
                        jSONObject2.put("videoBitrate", tRTCLocalStatistics7.videoBitrate);
                        jSONObject2.put("audioSampleRate", tRTCLocalStatistics7.audioSampleRate);
                        jSONObject2.put("audioBitrate", tRTCLocalStatistics7.audioBitrate);
                        jSONObject2.put("streamType", tRTCLocalStatistics7.streamType);
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("LocalStatistics", jSONArray);
                ArrayList<TRTCStatistics.TRTCRemoteStatistics> arrayList8 = tRTCStatistics.remoteArray;
                JSONArray jSONArray2 = new JSONArray();
                if (arrayList8 != null) {
                    for (Iterator it = arrayList8.iterator(); it.hasNext(); it = it) {
                        TRTCStatistics.TRTCRemoteStatistics tRTCRemoteStatistics = (TRTCStatistics.TRTCRemoteStatistics) it.next();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("userId", tRTCRemoteStatistics.userId);
                        jSONObject3.put("finalLoss", tRTCRemoteStatistics.finalLoss);
                        jSONObject3.put("width", tRTCRemoteStatistics.width);
                        jSONObject3.put("height", tRTCRemoteStatistics.height);
                        jSONObject3.put("frameRate", tRTCRemoteStatistics.frameRate);
                        jSONObject3.put("videoBitrate", tRTCRemoteStatistics.videoBitrate);
                        jSONObject3.put("audioSampleRate", tRTCRemoteStatistics.audioSampleRate);
                        jSONObject3.put("audioBitrate", tRTCRemoteStatistics.audioBitrate);
                        jSONObject3.put("streamType", tRTCRemoteStatistics.streamType);
                        jSONArray2.put(jSONObject3);
                    }
                }
                jSONObject.put("remoteStatistics", jSONArray2);
                string = jSONObject.toString();
            } else {
                string = null;
            }
            bundle.putString("DUMP_STATISTIC", string);
            vh0.i iVar = v0Var.C;
            bundle.putLong("NET_STATUS_LIVE_ID", (iVar == null || (gVar2 = iVar.f381704b) == null) ? 0L : gVar2.f381682b);
            bundle.putInt("NET_STATUS_ROLE", 0);
            bundle.putInt("NET_STATUS_MODE", 0);
            bundle.putLong("NET_STATUS_TIMESTAMP", System.currentTimeMillis());
            vh0.i iVar2 = v0Var.C;
            bundle.putLong("NET_STATUS_START_TIME", (iVar2 == null || (gVar = iVar2.f381704b) == null) ? 0L : gVar.f381693m);
            if (tRTCStatistics == null || (string2 = Integer.valueOf(tRTCStatistics.appCpu).toString()) == null) {
                string2 = "";
            }
            bundle.putString(TXLiveConstants.NET_STATUS_CPU_USAGE, string2);
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_WIDTH, (tRTCStatistics == null || (arrayList6 = tRTCStatistics.localArray) == null || (tRTCLocalStatistics6 = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList6)) == null) ? 0 : tRTCLocalStatistics6.width);
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_HEIGHT, (tRTCStatistics == null || (arrayList5 = tRTCStatistics.localArray) == null || (tRTCLocalStatistics5 = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList5)) == null) ? 0 : tRTCLocalStatistics5.height);
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_BITRATE, (tRTCStatistics == null || (arrayList4 = tRTCStatistics.localArray) == null || (tRTCLocalStatistics4 = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList4)) == null) ? 0 : tRTCLocalStatistics4.videoBitrate);
            bundle.putInt(TXLiveConstants.NET_STATUS_AUDIO_BITRATE, (tRTCStatistics == null || (arrayList3 = tRTCStatistics.localArray) == null || (tRTCLocalStatistics3 = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList3)) == null) ? 0 : tRTCLocalStatistics3.audioBitrate);
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_FPS, (tRTCStatistics == null || (arrayList2 = tRTCStatistics.localArray) == null || (tRTCLocalStatistics2 = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList2)) == null) ? 0 : tRTCLocalStatistics2.frameRate);
            bundle.putInt(TXLiveConstants.NET_STATUS_NET_SPEED, CdnLogic.getRecentAverageSpeed(2));
            bundle.putInt("NET_STATUS_AUDIO_STATE", (tRTCStatistics == null || (arrayList = tRTCStatistics.localArray) == null || (tRTCLocalStatistics = (TRTCStatistics.TRTCLocalStatistics) n0.X(arrayList)) == null) ? 0 : tRTCLocalStatistics.audioCaptureState);
            bundle.putInt("NET_STATUS_RTT", tRTCStatistics != null ? tRTCStatistics.rtt : 0);
            bundle.putInt("NET_STATUS_UP_LOSS", tRTCStatistics != null ? tRTCStatistics.upLoss : 0);
            bundle.putInt("NET_STATUS_DOWN_LOSS", tRTCStatistics != null ? tRTCStatistics.downLoss : 0);
            bundle.putLong("NET_STATUS_SEND_BYTES", tRTCStatistics != null ? tRTCStatistics.sendBytes : 0L);
            bundle.putLong("NET_STATUS_RECEIVE_BYTES", tRTCStatistics != null ? tRTCStatistics.receiveBytes : 0L);
            bundle.putInt("NET_STATUS_NET_TYPE", w4.i(a3.f181960a));
            bundle.putInt(TXLiveConstants.NET_STATUS_QUALITY_LEVEL, v0Var.Q);
            sh0.i iVar3 = v0Var.A;
            if (iVar3 != null) {
                iVar3.callback(12, bundle);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onSwitchRole(int i16, String str) {
        super.onSwitchRole(i16, str);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            m2.j("MicroMsg.LiveCore", "onSwitchRole, errCode:" + i16 + ", errCode:" + str, null);
            w0 w0Var = v0Var.f221515y0;
            if (w0Var != null) {
                e eVar = v0Var.f221491m;
                w0Var.E0(eVar != null ? eVar.f247247c : 0, i16, str);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onTryToReconnect() {
        if (((f) this.f247244a.get()) != null) {
            m2.e("MicroMsg.LiveCore", "onTryToReconnect", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    @Override // com.tencent.trtc.TRTCCloudListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onUserAudioAvailable(java.lang.String r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gi0.d.onUserAudioAvailable(java.lang.String, boolean):void");
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onUserSubStreamAvailable(String str, boolean z16) {
        m2.j("TRTCCloudListenerImpl", "onUserSubStreamAvailable: userId = " + str + " available = " + z16, null);
        if (((f) this.f247244a.get()) != null) {
            String debugText = "onUserSubStreamAvailable:" + str + ", available:" + z16;
            o.g(debugText, "debugText");
            m2.j("MicroMsg.LiveCore", debugText, null);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onUserVideoAvailable(String str, boolean z16) throws JSONException {
        m2.j("TRTCCloudListenerImpl", "onUserVideoAvailable: userId = " + str + " available = " + z16, null);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            g gVar = g.f336979a;
            if (g.f336980b != null) {
                s sVar = s.f334078a;
                String str2 = str == null ? "" : str;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", z16 ? 5 : 6);
                String string = jSONObject.toString();
                o.f(string, "toString(...)");
                sVar.e(6, str2, i0.r(string, ",", ";", false));
            }
            StringBuilder sb6 = new StringBuilder("onUserVideoAvailable uid:");
            sb6.append(str);
            sb6.append(" available:");
            sb6.append(z16);
            sb6.append(", isAnchor:");
            boolean z17 = v0Var.f221484d;
            sb6.append(z17);
            String debugText = sb6.toString();
            o.g(debugText, "debugText");
            m2.j("MicroMsg.LiveCore", debugText, null);
            if (!z16 || TextUtils.isEmpty(str)) {
                c0 c0VarS = v0Var.S();
                c0VarS.getClass();
                t tVarD = ki0.v.f289678a.d(str);
                if (tVarD != null) {
                    tVarD.f289672f = false;
                }
                if (gVar.e()) {
                    if (c0VarS.f289584c) {
                        c0VarS.m(str);
                    } else if (!str.equals(c0VarS.f289587f)) {
                        c0VarS.f289583b.stopRemoteView(str);
                    }
                    c0VarS.l(str, 0);
                }
                Bundle bundle = new Bundle();
                bundle.putString("live_user_id", str);
                sh0.i iVar = v0Var.A;
                if (iVar != null) {
                    iVar.callback(5, bundle);
                }
            } else {
                c0 c0VarS2 = v0Var.S();
                LivePreviewView livePreviewView = v0Var.f221505u;
                c0VarS2.j(str, 0, livePreviewView != null ? livePreviewView.c(str, 0) : null);
                Bundle bundle2 = new Bundle();
                bundle2.putString("live_user_id", str);
                sh0.i iVar2 = v0Var.A;
                if (iVar2 != null) {
                    iVar2.callback(0, bundle2);
                }
            }
            if (!z17) {
                x8.D0(v0Var.D.f381732f, str);
            }
            if (z17) {
                boolean z18 = z16 || gVar.e();
                int i16 = v0Var.T;
                if (i16 == 0) {
                    v0Var.S().n();
                    return;
                }
                if (i16 == 1 && z18) {
                    v0Var.H0(false);
                    return;
                }
                m2.s("MicroMsg.LiveCore", "invalid live scene: " + v0Var.T, null);
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onUserVoiceVolume(ArrayList arrayList, int i16) {
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            fVar.p(arrayList, i16);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener
    public void onWarning(int i16, String str, Bundle bundle) {
        m2.j("TRTCCloudListenerImpl", "onWarning: %d, warningMsg: %s", Integer.valueOf(i16), str);
        f fVar = (f) this.f247244a.get();
        if (fVar != null) {
            v0 v0Var = (v0) fVar;
            if (i16 == 1104) {
                if (bundle != null) {
                    bundle.getString(TXLiveConstants.EVT_DESCRIPTION);
                }
                int i17 = bundle != null ? bundle.getInt("type") : 0;
                boolean z16 = i17 == 1;
                String debugText = "TRTC codec change! type:[1104], enctype:" + i17 + ", msg:" + str;
                o.g(debugText, "debugText");
                m2.j("MicroMsg.LiveCoreError", debugText, null);
                if (v0Var.f221484d) {
                    c cVar = b.f247236a;
                    boolean z17 = cVar.d().f270181t;
                    boolean z18 = cVar.d().f270182u;
                    m2.j("MicroMsg.LiveCore", "TRTC codec change! hevcenable:" + z17 + ", force265Mixing:" + z18, null);
                    oh5.g gVar = m1.f382062a;
                    String id6 = String.valueOf(v0Var.hashCode());
                    o.g(id6, "id");
                    g0 g0Var = g0.f381988a;
                    String str2 = z.f182616a;
                    if (!z17 || z16 == z17) {
                        return;
                    }
                    cVar.d().f270181t = z16;
                    v0Var.L0();
                    if (z18) {
                        v0Var.S().n();
                    }
                }
            }
        }
    }
}

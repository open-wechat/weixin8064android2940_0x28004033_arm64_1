package com.tencent.mm.plugin.lite.jsapi.comms;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ik;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LiteAppJsApiGetBackgroundAudioState extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public static long f134983g;

    /* renamed from: h, reason: collision with root package name */
    public static final IListener f134984h;

    /* renamed from: i, reason: collision with root package name */
    public static final IListener f134985i;

    static {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f134984h = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiGetBackgroundAudioState.1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((LiteAppLifeCycleEvent) iEvent).f51815g.f214096a != 3) {
                    return false;
                }
                LiteAppJsApiGetBackgroundAudioState.f134983g = 0L;
                LiteAppJsApiGetBackgroundAudioState.f134985i.dead();
                dead();
                return false;
            }
        };
        f134985i = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiGetBackgroundAudioState.2
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
                if (LiteAppJsApiGetBackgroundAudioState.f134983g == 0) {
                    return false;
                }
                String str = musicPlayerEvent.f51857g.f213159e;
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetBackgroundAudioState", "backgroundAudioListener callback in, state:%s", str);
                ik ikVar = musicPlayerEvent.f51857g;
                boolean z16 = ikVar.f213160f;
                int i16 = (int) (ikVar.f213158d / 1000);
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetBackgroundAudioState", "is not from QQMusicPlayer, don't callback!", null);
                    return false;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("state", str);
                    jSONObject.put("duration", i16);
                    iv0.r rVar = ikVar.f213156b;
                    if (rVar != null) {
                        jSONObject.put("src", rVar.f272614n);
                        jSONObject.put("srcId", ikVar.f213156b.E);
                    }
                    jSONObject.put("errCode", ikVar.f213164j);
                    jSONObject.put("errMsg", TextUtils.isEmpty(ikVar.f213165k) ? "" : ikVar.f213165k);
                    iv0.r rVarB = iv0.m.b();
                    if (rVarB != null) {
                        String strAa = ((xb0.z3) ((yb0.h3) bv4.n0.c(yb0.h3.class))).aa(rVarB.f272608e);
                        if (!x8.K0(strAa)) {
                            jSONObject.put("audioId", strAa);
                        }
                    }
                    LiteAppCenter.publishGlobalEventToTopPage(LiteAppJsApiGetBackgroundAudioState.f134983g, "onBackgroundAudioStateChange", jSONObject);
                    return false;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetBackgroundAudioState", e16.getMessage(), null);
                    return false;
                }
            }
        };
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        iv0.r rVarB = iv0.m.b();
        iv0.o oVarA = iv0.m.a();
        if (rVarB == null || oVarA == null || oVarA.f272601c == 0) {
            HashMap map = new HashMap();
            map.put("paused", 1);
            this.f134947f.c(map);
            return;
        }
        if (!TextUtils.isEmpty(rVarB.f272620t) && !str.equals(rVarB.f272620t)) {
            this.f134947f.a("appId is different");
            return;
        }
        int i16 = oVarA.f272599a;
        int i17 = oVarA.f272600b;
        if ("stop".equals(oVarA.f272603e) || i16 < 0 || i17 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetBackgroundAudioState", "return parameter is invalid", null);
            this.f134947f.a("fail");
            return;
        }
        f134983g = this.f134946e.f335423a;
        IListener iListener = f134984h;
        iListener.dead();
        iListener.alive();
        IListener iListener2 = f134985i;
        iListener2.dead();
        iListener2.alive();
        int i18 = i16 / 1000;
        int i19 = i17 / 1000;
        int i26 = oVarA.f272601c;
        int i27 = i18 > 0 ? (oVarA.f272602d * i18) / 100 : 0;
        HashMap map2 = new HashMap();
        map2.put("duration", Integer.valueOf(i18));
        map2.put("currentTime", Integer.valueOf(i19));
        map2.put("paused", Integer.valueOf(i26 == 1 ? 0 : 1));
        map2.put("src", rVarB.f272614n);
        map2.put("buffered", Integer.valueOf(i27));
        map2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, rVarB.f272610g);
        map2.put("epname", rVarB.f272612i);
        map2.put("singer", rVarB.f272611h);
        map2.put("coverImgUrl", rVarB.f272613m);
        map2.put("isLive", 0);
        map2.put("startTime", Integer.valueOf(rVarB.D / 1000));
        map2.put("srcId", rVarB.E);
        String str2 = rVarB.F;
        if (str2 == null) {
            str2 = "";
        }
        map2.put("protocol", str2);
        map2.put("webUrl", rVarB.f272616p);
        map2.put("playState", oVarA.f272603e);
        map2.put("songLyric", rVarB.f272617q);
        map2.put("playbackRate", Double.valueOf(rVarB.K));
        this.f134947f.c(map2);
    }
}

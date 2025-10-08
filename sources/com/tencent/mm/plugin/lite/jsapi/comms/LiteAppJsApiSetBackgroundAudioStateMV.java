package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ik;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.rh4;

/* loaded from: classes.dex */
public class LiteAppJsApiSetBackgroundAudioStateMV extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public static long f134991g;

    /* renamed from: h, reason: collision with root package name */
    public static final IListener f134992h;

    /* renamed from: i, reason: collision with root package name */
    public static final IListener f134993i;

    static {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f134992h = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiSetBackgroundAudioStateMV.1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((LiteAppLifeCycleEvent) iEvent).f51815g.f214096a != 3) {
                    return false;
                }
                LiteAppJsApiSetBackgroundAudioStateMV.f134991g = 0L;
                LiteAppJsApiSetBackgroundAudioStateMV.f134993i.dead();
                dead();
                return false;
            }
        };
        f134993i = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiSetBackgroundAudioStateMV.2
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
                if (LiteAppJsApiSetBackgroundAudioStateMV.f134991g == 0) {
                    return false;
                }
                String str = musicPlayerEvent.f51857g.f213159e;
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "backgroundAudioListener callback in, state:%s", str);
                ik ikVar = musicPlayerEvent.f51857g;
                boolean z16 = ikVar.f213160f;
                int i16 = (int) (ikVar.f213158d / 1000);
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApidoSetBackgroundAudioStateMV", "is not from QQMusicPlayer, don't callback!", null);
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
                    LiteAppCenter.publishGlobalEventToTopPage(LiteAppJsApiSetBackgroundAudioStateMV.f134991g, "onBackgroundAudioStateChange", jSONObject);
                    return false;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApidoSetBackgroundAudioStateMV", e16.getMessage(), null);
                    return false;
                }
            }
        };
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strC;
        String str2;
        String str3;
        Object[] objArr;
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        f134991g = this.f134946e.f335423a;
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "appUuid: " + f134991g, null);
        IListener iListener = f134993i;
        iListener.dead();
        iListener.alive();
        IListener iListener2 = f134992h;
        iListener2.dead();
        iListener2.alive();
        String strOptString = jSONObject.optString("url");
        if (x8.K0(strOptString)) {
            strC = null;
        } else {
            ((xb0.f3) ((yb0.w2) bv4.n0.c(yb0.w2.class))).getClass();
            strC = qj4.b.c(strOptString);
        }
        String strOptString2 = jSONObject.optString("src");
        String strOptString3 = jSONObject.optString("lowbandSrc");
        String strOptString4 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString5 = jSONObject.optString("epname");
        String strOptString6 = jSONObject.optString("singer");
        String strOptString7 = jSONObject.optString("coverImgUrl");
        String strOptString8 = jSONObject.optString("webUrl");
        int iO = x8.O(jSONObject.optString("startTime"), 0);
        String strOptString9 = jSONObject.optString("srcId");
        String strOptString10 = jSONObject.optString("protocol");
        String strOptString11 = jSONObject.optString("musicbar_url");
        String strOptString12 = jSONObject.optString("songLyric");
        String strOptString13 = jSONObject.optString("src_username");
        int iO2 = x8.O(jSONObject.optString("needStartMusicUI"), 0);
        double d16 = 1.0d;
        double dF = x8.F(jSONObject.optString("playbackRate"), 1.0d);
        double dF2 = x8.F(jSONObject.optString("volume"), 1.0d);
        if (dF >= 0.5d && dF <= 2.0d) {
            d16 = dF;
        }
        if (TextUtils.isEmpty(strOptString12)) {
            str2 = strOptString9;
            str3 = strOptString5;
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApidoSetBackgroundAudioStateMV", "songLyric is empty", null);
        } else {
            str2 = strOptString9;
            str3 = strOptString5;
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "songLyric: %s", strOptString12);
        }
        String str4 = strOptString7 == null ? "" : strOptString7;
        String strOptString14 = jSONObject.optString("mid");
        String strOptString15 = jSONObject.optString("mvMusicGenre");
        String strOptString16 = jSONObject.optString("mvIdentification");
        String str5 = strC;
        long jU = x8.U(jSONObject.optString("mvIssueDate"), 0L);
        long jU2 = x8.U(jSONObject.optString("mvDuration"), 0L);
        String strOptString17 = jSONObject.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO);
        String strOptString18 = jSONObject.optString("mvObjectId");
        String strOptString19 = jSONObject.optString("mvNonceId");
        String strOptString20 = jSONObject.optString("mvCoverUrl");
        String strOptString21 = jSONObject.optString("mvMakerFinderNickname");
        String strOptString22 = jSONObject.optString("musicOperationUrl");
        String strOptString23 = jSONObject.optString("sceneNote");
        String strOptString24 = jSONObject.optString("musicAppId");
        double d17 = d16;
        String str6 = str2;
        String str7 = str4;
        String str8 = str3;
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "src : %s, title : %s, singer : %s, coverImgUrl : %s, webUrl : %s, startTime:%d, protocol:%s, musicbar_url:%s, playbackRate:%f, volume:%f", strOptString2, strOptString4, strOptString6, str4, strOptString8, Integer.valueOf(iO), strOptString10, strOptString11, Double.valueOf(d16), Double.valueOf(dF2));
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "genre:%s, identification:%s, issueDate:%d, duration:%d, extraInfo:%s, mvObjectId:%s, mvNonceId:%s, mvCoverUrl:%s, mvMakerFinderNickname:%s, sceneNote:%s, musicAppId:%s", strOptString15, strOptString16, Long.valueOf(jU), Long.valueOf(jU2), strOptString17, strOptString18, strOptString19, strOptString20, strOptString21, strOptString23, strOptString24);
        if (x8.K0(strOptString2) || x8.K0(strOptString4)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApidoSetBackgroundAudioStateMV", "setBackgroundAudioStateMv fail, src or title is null", null);
            this.f134947f.a("setBackgroundAudioStateMv:fail, src or title is null");
            return;
        }
        if (strOptString12 != null && strOptString12.length() > 32768) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApidoSetBackgroundAudioStateMV", "setBackgroundAudioState fail, songLyric is too long", null);
            this.f134947f.a("setBackgroundAudioStateMv:fail, songLyric is too long");
            return;
        }
        String str9 = "" + strOptString2.hashCode();
        iv0.r rVarA = iv0.s.a(10, str7, strOptString4, strOptString6, strOptString8, strOptString3, strOptString2, "" + strOptString2.hashCode(), vj0.b.D(), py2.a.a() + str7.hashCode(), str8, str);
        rVarA.C = str5;
        rVarA.D = iO * 1000;
        rVarA.E = str6;
        rVarA.F = strOptString10;
        rVarA.H = strOptString11;
        rVarA.f272617q = strOptString12;
        rVarA.I = strOptString13;
        rVarA.K = d17;
        rVarA.L = (float) dF2;
        rVarA.P = strOptString14;
        rh4 rh4Var = new rh4();
        rh4Var.set(0, strOptString18);
        rh4Var.set(1, strOptString19);
        rh4Var.set(2, strOptString20);
        rh4Var.set(3, strOptString21);
        rh4Var.set(14, strOptString4);
        rh4Var.set(4, strOptString6);
        rh4Var.set(16, str7);
        rh4Var.set(5, str8);
        rh4Var.set(8, Long.valueOf(jU));
        int i16 = (int) jU2;
        rh4Var.set(10, Integer.valueOf(i16));
        rh4Var.set(9, strOptString16);
        rh4Var.set(6, strOptString17);
        rh4Var.set(15, strOptString12);
        rh4Var.set(7, strOptString15);
        rh4Var.set(11, strOptString14);
        rh4Var.set(13, str7);
        iv0.t tVarA = iv0.t.a(str9, rh4Var);
        ((g50.e) ((h50.e) bv4.n0.c(h50.e.class))).getClass();
        iv0.u.d(rVarA, tVarA);
        boolean z17 = rVarA.b(iv0.m.b()) && iv0.m.c();
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "needStartMusicUI :%d", Integer.valueOf(iO2));
        if (z17) {
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "The same music is playing", null);
            iv0.m.k(rVarA);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "play the music", null);
            iv0.m.i(rVarA);
            if (iO2 == 1) {
                Intent intent = new Intent();
                intent.putExtra("key_scene", 8);
                oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "music", ".ui.MusicMainUI", intent, null);
            } else if (iO2 == 2) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_mv_song_name", strOptString4);
                intent2.putExtra("key_mv_song_lyric", strOptString12);
                intent2.putExtra("key_mv_album_cover_url", str7);
                intent2.putExtra("key_mv_feed_id", strOptString18);
                intent2.putExtra("key_mv_nonce_id", strOptString19);
                intent2.putExtra("key_mv_cover_url", strOptString20);
                intent2.putExtra("key_mv_poster", strOptString21);
                intent2.putExtra("key_mv_singer_name", strOptString6);
                intent2.putExtra("key_mv_album_name", str8);
                intent2.putExtra("key_mv_music_genre", strOptString15);
                intent2.putExtra("key_mv_issue_date", jU + "");
                intent2.putExtra("key_mv_identification", strOptString16);
                intent2.putExtra("key_mv_extra_info", strOptString17);
                intent2.putExtra("key_mv_music_duration", i16);
                intent2.putExtra("key_mv_music_operation_url", strOptString22);
                intent2.putExtra("key_mv_song_mid", strOptString14);
                intent2.putExtra("key_mv_scene_note", strOptString23);
                intent2.setFlags(268435456);
                objArr = null;
                oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "mv", ".ui.MusicMvMainUI", intent2, null);
            }
            objArr = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApidoSetBackgroundAudioStateMV", "setBackgroundAudioStateMV ok", objArr);
        this.f134947f.b();
    }
}

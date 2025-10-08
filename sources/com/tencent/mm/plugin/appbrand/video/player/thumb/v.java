package com.tencent.mm.plugin.appbrand.video.player.thumb;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;
import ph5.b0;

/* loaded from: classes14.dex */
public final class v extends k {
    public final String L;
    public boolean M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context) {
        super(context, null, false, false, false, 30, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.L = "MicroMsg.WebViewThumbMediaPlayer";
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k
    public void O(ITPPlayer player, int i16, long j16, long j17, Object obj) {
        kotlin.jvm.internal.o.g(player, "player");
        Objects.toString(obj);
        String str = this.L;
        try {
            if (i16 == 252) {
                m2.j(str, "TP_PLAYER_INFO_LONG1_ADAPTIVE_SWITCH_DEF_END\uff1aarg1: " + j16 + ", arg2: " + j17 + ", extraObject: " + obj, null);
                C(String.valueOf(j16));
            } else {
                if (i16 != 1006 || obj == null) {
                    return;
                }
                if (obj instanceof TPPlayerMsg.TPDownLoadProgressInfo) {
                    T(((TPPlayerMsg.TPDownLoadProgressInfo) obj).extraInfo);
                }
            }
        } catch (Exception e16) {
            m2.n(str, e16, "", new Object[0]);
        }
    }

    public final void T(String str) {
        try {
            if (this.M) {
                this.M = false;
                if (str == null) {
                    return;
                }
                Object objOpt = new JSONObject(str).opt("hitDownloaded");
                if (objOpt != null && (objOpt instanceof Integer)) {
                    if (kotlin.jvm.internal.o.b(objOpt, 1)) {
                        E(true);
                    } else {
                        E(false);
                    }
                }
            }
        } catch (Exception e16) {
            m2.n(this.L, e16, "", new Object[0]);
        }
    }

    public final void U(String str, String str2, int i16) {
        int i17 = i16 == 1 ? 1 : 0;
        ITPPlayer iTPPlayer = this.f85633s;
        if (!(!this.f85636v)) {
            m2.s(this.f85632r, "setDataSource, player is not available", null);
            return;
        }
        try {
            String strA = o.f85643a.a(str);
            m2.j(this.L, "setDataSource, path: " + str + ", fileId:" + strA + ", videoType:" + i16, null);
            this.M = true;
            iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L).buildLong(504, 1L));
            TPVideoInfo.Builder builderFileId = new TPVideoInfo.Builder().fileId(strA);
            TPDownloadParamData tPDownloadParamData = new TPDownloadParamData(i17);
            HashMap map = new HashMap();
            if (!(str2 == null || str2.length() == 0)) {
                map.put("Referrer", str2);
            }
            tPDownloadParamData.setHeadersList(b0.c(map));
            iTPPlayer.setVideoInfo(builderFileId.downloadParam(tPDownloadParamData).build());
            iTPPlayer.setDataSource(str);
            this.f302952a = 1;
        } catch (Exception e16) {
            m2.e(this.f85632r, "setDataSource, fail since " + e16, null);
            L(e16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void m(String path, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        U(path, str, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void v(String str, int i16) {
        if (str == null) {
            return;
        }
        U(str, null, i16);
    }
}

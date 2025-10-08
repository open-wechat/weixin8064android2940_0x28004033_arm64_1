package nr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class u implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313507d;

    public u(v vVar) {
        this.f313507d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public final void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        t0 t0Var;
        m2.j(this.f313507d.f313509a, "tplayer log " + iTPPlayer + ", msg:" + i16 + ", arg1:" + j16 + ", arg2:" + j17 + ", extra:" + obj, null);
        if (i16 == 108) {
            m2.j(this.f313507d.f313509a, "video_status firstFrame ok: " + iTPPlayer, null);
            t0 t0Var2 = this.f313507d.f313513e;
            if (t0Var2 != null) {
                ((j0) t0Var2).a(false, 10, iTPPlayer);
                return;
            }
            return;
        }
        if (i16 != 503) {
            if (i16 != 200) {
                if (i16 != 201) {
                    return;
                }
                m2.j(this.f313507d.f313509a, "video_status buffer ok: " + iTPPlayer, null);
                t0 t0Var3 = this.f313507d.f313513e;
                if (t0Var3 != null) {
                    ((j0) t0Var3).a(false, 8, iTPPlayer);
                    return;
                }
                return;
            }
            m2.j(this.f313507d.f313509a, "video_status need buffer: " + iTPPlayer + " mediaId:" + this.f313507d.f313517i, null);
            t0 t0Var4 = this.f313507d.f313513e;
            if (t0Var4 != null) {
                ((j0) t0Var4).a(false, 7, iTPPlayer);
                return;
            }
            return;
        }
        m2.j(this.f313507d.f313509a, "video_status getMessage", null);
        if ((obj instanceof TPPlayerMsg.TPVideoSeiInfo ? (TPPlayerMsg.TPVideoSeiInfo) obj : null) == null || (t0Var = this.f313507d.f313513e) == null) {
            return;
        }
        TPPlayerMsg.TPVideoSeiInfo tPVideoSeiInfo = (TPPlayerMsg.TPVideoSeiInfo) obj;
        j0 j0Var = (j0) t0Var;
        if (tPVideoSeiInfo != null) {
            m2.j("MicroMsg.FlutterVideoPlayerPlugin", "onPlayerGetSeiInfo seiInfoType: " + tPVideoSeiInfo.videoSeiType, null);
            String str = new String(tPVideoSeiInfo.seiData, StandardCharsets.UTF_8);
            int iLastIndexOf = str.lastIndexOf("\\0");
            if (iLastIndexOf != -1 && iLastIndexOf == str.length() - 2) {
                str = str.substring(0, iLastIndexOf);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                q0 q0Var = j0Var.f313464a.f313466d;
                if (q0Var.f313496l) {
                    HashMap map = new HashMap();
                    map.put("event", "getMessage");
                    map.put("msg", jSONObject.toString());
                    ((rd5.t0) rd5.t0.f344539d).B(new p0(q0Var, map));
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.FlutterVideoPlayerPlugin", e16.toString(), null);
            }
        }
    }
}

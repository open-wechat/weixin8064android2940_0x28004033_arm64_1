package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f229531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f229533f;

    public h0(byte[] bArr, PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, WeakReference weakReference) {
        this.f229531d = bArr;
        this.f229532e = playTogetherVoiceRoomLinkMicView;
        this.f229533f = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr = this.f229531d;
        String str = bArr != null ? new String(bArr, wk5.c.f393260a) : null;
        int i16 = PlayTogetherVoiceRoomLinkMicView.B;
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229532e;
        boolean z16 = true;
        playTogetherVoiceRoomLinkMicView.r("handleSeiMessage seiData:" + bArr + " seiMessage:" + str, 1);
        if (str != null && wk5.n0.y(str, "TencentStreamSEI", false)) {
            return;
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("wxT");
            if (iOptInt == 0 || x8.K0(jSONObject.optString("d"))) {
                return;
            }
            PlayTogetherVoiceRoomLinkMicView.a(playTogetherVoiceRoomLinkMicView, iOptInt, jSONObject, this.f229533f);
        } catch (JSONException e16) {
            m2.n("VoiceRoomLinkMicView", e16, "", new Object[0]);
        }
    }
}

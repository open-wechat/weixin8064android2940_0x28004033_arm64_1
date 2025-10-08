package ff;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.live2.jsplugin.V2TXJSAdapterError;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import o51.r1;

/* loaded from: classes10.dex */
public class o1 extends r1 implements o {

    /* renamed from: d, reason: collision with root package name */
    public ITXLivePushListener f228574d;

    /* renamed from: e, reason: collision with root package name */
    public final p1 f228575e;

    public o1(Context context) {
        super(context);
        this.f228575e = new p1(this.f316618a);
    }

    @Override // ff.o
    public void a() {
        if (this.f228574d != null) {
            m2.j("TXLivePusherJSAdapterV2SameLayerSupport", "sendWeChatStop, send event 5001", null);
            this.f228574d.onPushEvent(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT, new Bundle());
        }
    }

    @Override // ff.o
    public void b() {
        if (this.f228574d != null) {
            m2.j("TXLivePusherJSAdapterV2SameLayerSupport", "sendHandupStop, send event 5000", null);
            this.f228574d.onPushEvent(5000, new Bundle());
        }
    }

    @Override // o51.r1, o51.l
    public o51.k1 f(Bundle bundle) {
        o51.k1 k1VarF = super.f(bundle);
        p1 p1Var = this.f228575e;
        if (bundle == null) {
            p1Var.getClass();
        } else if (p1Var.f228581b) {
            p1Var.c(bundle, false);
        }
        return k1VarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0543  */
    /* JADX WARN: Type inference failed for: r0v46, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v57, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v64, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v75, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r16v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v49 */
    @Override // o51.r1, o51.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o51.k1 g(java.lang.String r37, org.json.JSONObject r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ff.o1.g(java.lang.String, org.json.JSONObject):o51.k1");
    }

    @Override // ff.o
    public int getMaxZoom() {
        return this.f316618a.getMaxZoom();
    }

    @Override // ff.o
    public o51.k1 h(Bundle bundle) {
        V2TXJSAdapterError v2TXJSAdapterErrorInitLivePusher = this.f316618a.initLivePusher(bundle);
        p1 p1Var = this.f228575e;
        if (bundle == null) {
            p1Var.getClass();
        } else {
            p1Var.c(bundle, true);
            p1Var.f228581b = true;
        }
        return new o51.k1(v2TXJSAdapterErrorInitLivePusher);
    }

    @Override // ff.o
    public boolean isPushing() {
        return this.f316618a.isPushing();
    }

    @Override // o51.r1, o51.l
    public o51.k1 k() {
        o51.k1 k1VarK = super.k();
        this.f228575e.f228581b = false;
        return k1VarK;
    }

    @Override // o51.r1, o51.l
    public o51.k1 n(TXCloudVideoView tXCloudVideoView, Bundle bundle) {
        o51.k1 k1VarN = super.n(tXCloudVideoView, bundle);
        p1 p1Var = this.f228575e;
        p1Var.getClass();
        if (tXCloudVideoView != null && bundle != null) {
            p1Var.c(bundle, true);
            p1Var.f228581b = true;
        }
        return k1VarN;
    }

    @Override // ff.o
    public o51.k1 setFocusPosition(float f16, float f17) {
        return new o51.k1(this.f316618a.setFocusPosition(f16, f17));
    }

    @Override // o51.r1, o51.l
    public void setPushListener(ITXLivePushListener iTXLivePushListener) {
        super.setPushListener(iTXLivePushListener);
        this.f228574d = iTXLivePushListener;
    }

    @Override // ff.o
    public o51.k1 setSurface(Surface surface) {
        return new o51.k1(this.f316618a.setSurface(surface));
    }

    @Override // ff.o
    public o51.k1 setSurfaceSize(int i16, int i17) {
        return new o51.k1(this.f316618a.setSurfaceSize(i16, i17));
    }

    @Override // ff.o
    public o51.k1 setZoom(int i16) {
        return new o51.k1(this.f316618a.setZoom(i16));
    }
}

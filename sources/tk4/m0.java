package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365261e;

    public m0(z0 z0Var, int i16) {
        this.f365260d = z0Var;
        this.f365261e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        q qVar;
        z0 z0Var = this.f365260d;
        int i16 = this.f365261e;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerBufferingUpdate, mp released", null);
            return;
        }
        if (i16 != z0Var.f365330z) {
            z0Var.f365330z = i16;
            m2.j(z0Var.x(), "onBufferingUpdate, percent:%s", Integer.valueOf(i16));
        }
        if (z0Var.J() && z0Var.f365323u && (qVar = z0Var.U) != null) {
            try {
                JSONObject jSONObjectC = qVar.c();
                jSONObjectC.put("buffered", i16);
                qVar.a("onVideoBufferUpdate", jSONObjectC);
            } catch (JSONException e16) {
                m2.e(qVar.f365272a, "OnXWebVideoProgress fail", e16);
            }
        }
    }
}

package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import t81.b0;
import t81.l0;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f269730e;

    public v0(f fVar, int i16) {
        this.f269730e = fVar;
        this.f269729d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        f fVar = this.f269730e;
        int i16 = this.f269729d;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerBufferingUpdate, mp released", null);
            return;
        }
        if (i16 != fVar.L) {
            fVar.L = i16;
            m2.j(fVar.B(), "onBufferingUpdate, percent:%s", Integer.valueOf(i16));
        }
        if (fVar.U() && fVar.f269675z) {
            b0 b0Var = (b0) fVar.f269647i;
            b0Var.getClass();
            try {
                JSONObject jSONObjectB = b0Var.b();
                jSONObjectB.put("buffered", i16);
                b0Var.a(new l0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoProgress fail", e16);
            }
        }
    }
}

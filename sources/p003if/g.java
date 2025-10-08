package p003if;

import af.k;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import h81.f;
import kf.b;
import m71.e;
import org.json.JSONException;
import org.json.JSONObject;
import t81.b0;
import t81.d0;
import t81.f0;
import t81.z;
import w81.a;
import w81.c;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269684d;

    public g(f fVar) {
        this.f269684d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        boolean z16;
        boolean z17;
        f fVar = this.f269684d;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerCompletion, mp released", null);
            return;
        }
        m2.j(fVar.B(), "onCompletion", null);
        if (fVar.U()) {
            b0 b0Var = (b0) fVar.f269647i;
            b0Var.getClass();
            try {
                JSONObject jSONObjectB = b0Var.b();
                f fVarA = k.a(b0Var.f362273b);
                if (fVarA == null) {
                    m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "isInFloatBallPlaying, audioOfVideoBackgroundPlayManager is null", null);
                    z16 = false;
                } else {
                    z16 = fVarA.f259790p;
                }
                jSONObjectB.put("inBackgroundPlayback", z16);
                Object[] objArr = new Object[1];
                f fVarA2 = k.a(b0Var.f362273b);
                if (fVarA2 == null) {
                    m2.s("MicroMsg.SameLayer.AppBrandVideoEventHandler", "isInFloatBallPlaying, audioOfVideoBackgroundPlayManager is null", null);
                    z17 = false;
                } else {
                    z17 = fVarA2.f259790p;
                }
                objArr[0] = Boolean.valueOf(z17);
                m2.j("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onVideoEnded inBackgroundPlayback:%b", objArr);
                b0Var.a(new f0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "OnXWebVideoEnded fail", e16);
            }
            b0Var.k();
            x3.h(new d0(b0Var));
            b0Var.c(true);
        }
        b bVar = fVar.f269655q;
        if (bVar != null) {
            ze.f fVar2 = fVar.f269659s;
            e eVar = fVar.f269646h;
            z zVar = (z) bVar;
            kf.f fVarB = zVar.b();
            a aVar = zVar.f362352c;
            if (fVarB != null) {
                c cVar = aVar.f389792a;
                if (!x8.K0(cVar.f389794a) && cVar.f389799f > 0) {
                    cVar.f389807n = System.currentTimeMillis();
                    aVar.c(fVarB, fVar2, eVar, "onMediaPlayerVideoEnd");
                }
            } else {
                aVar.getClass();
            }
        }
        if (fVar.C) {
            m2.j(fVar.B(), "onCompletion, video loop playing", null);
            fVar.f269661t = true;
            fVar.R(0L);
            return;
        }
        m2.j(fVar.B(), "onCompletion, video end playing", null);
        fVar.R = true;
        e eVar2 = fVar.f269646h;
        if (eVar2 != null) {
            eVar2.pause();
        }
        m2.j(fVar.B(), "onCompletion, abandonFocus", null);
        fVar.f269671x1.a();
    }
}

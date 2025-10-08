package kk3;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.g31;

/* loaded from: classes4.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f290937d;

    /* renamed from: e */
    public final /* synthetic */ String f290938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, Continuation continuation) {
        super(2, continuation);
        this.f290938e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f290938e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f290937d;
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.RemuxCheckThirdPartyVideo", e16, "miaojian cgi error:" + e16, new Object[0]);
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f290938e;
            String videoMetaData = SightVideoJNI.getVideoMetaData(str);
            if (videoMetaData == null || videoMetaData.length() == 0) {
                return null;
            }
            try {
                String strOptString = new JSONObject(videoMetaData).optString("description");
                if (kotlin.jvm.internal.o.b(strOptString != null ? wk5.n0.q0(strOptString).toString() : null, "miaojian")) {
                    String strFa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).fa(str);
                    m2.j("MicroMsg.RemuxCheckThirdPartyVideo", "checkThirdPartyVideo md5:" + strFa + ", videoPath:" + str, null);
                    w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
                    kotlin.jvm.internal.o.d(strFa);
                    ((rj2.p) eVar).getClass();
                    g32.x0 x0Var = new g32.x0(strFa);
                    this.f290937d = 1;
                    obj = ch0.h.a(x0Var, 0L, null, this, 3, null);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        g31 g31Var = (g31) obj;
        if (g31Var == null) {
            return null;
        }
        m2.j("MicroMsg.RemuxCheckThirdPartyVideo", "checkThirdPartyVideo exist:" + g31Var.getBoolean(1) + ", jianTongKuanMeta:" + g31Var.getString(2), null);
        boolean z16 = g31Var.getBoolean(1);
        String string = g31Var.getString(2);
        if (string == null) {
            string = "";
        }
        return new h0(z16, string);
    }
}

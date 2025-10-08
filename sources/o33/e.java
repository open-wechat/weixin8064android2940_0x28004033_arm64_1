package o33;

import b43.p0;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import kotlin.jvm.internal.o;
import l23.h0;
import l23.x;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import q23.b1;

/* loaded from: classes8.dex */
public final class e implements r {

    /* renamed from: d */
    public final /* synthetic */ h f316329d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f316330e;

    /* renamed from: f */
    public final /* synthetic */ int f316331f;

    /* renamed from: g */
    public final /* synthetic */ String f316332g;

    public e(h hVar, JSONObject jSONObject, int i16, String str) {
        this.f316329d = hVar;
        this.f316330e = jSONObject;
        this.f316331f = i16;
        this.f316332g = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        f0 f0Var;
        IPCMBExternalCallbackData iPCMBExternalCallbackData = (IPCMBExternalCallbackData) obj;
        int i16 = iPCMBExternalCallbackData.f139401d;
        h hVar = this.f316329d;
        if (i16 != 0) {
            hVar.t(x.f295370d, iPCMBExternalCallbackData.f139402e);
            return;
        }
        JSONObject extraData = this.f316330e;
        o.f(extraData, "$extraData");
        int i17 = this.f316331f;
        String type = this.f316332g;
        o.f(type, "$type");
        hVar.getClass();
        p0 p0Var = p0.f11895a;
        int iRound = Math.round(p0Var.a() * extraData.optInt("width"));
        int iRound2 = Math.round(p0Var.a() * extraData.optInt("height"));
        extraData.put("containerWidth", iRound);
        extraData.put("containerHeight", iRound2);
        String string = extraData.toString();
        o.f(string, "toString(...)");
        h0 h0Var = (h0) hVar.f295323a;
        if (h0Var != null) {
            g gVar = new g(iRound, iRound2, i17, string, hVar);
            MagicBrush magicBrush = ((b1) h0Var).f332567r;
            o.d(magicBrush);
            MBExternalTexturePlugin mBExternalTexturePlugin = magicBrush.f30021e;
            o.f(mBExternalTexturePlugin, "getExternalTexturePlugin(...)");
            ig.a.a(mBExternalTexturePlugin, type, i17, iRound, iRound2, null, gVar, null, false, 64, null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            hVar.t(x.f295369c, "context is null");
        }
    }
}

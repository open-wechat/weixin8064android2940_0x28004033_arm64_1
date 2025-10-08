package a33;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import l23.h0;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vh5.l;
import zc1.e0;

/* loaded from: classes8.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ g f921d;

    /* renamed from: e */
    public final /* synthetic */ h0 f922e;

    /* renamed from: f */
    public final /* synthetic */ JSONArray f923f;

    /* renamed from: g */
    public final /* synthetic */ int f924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, h0 h0Var, JSONArray jSONArray, int i16, Continuation continuation) {
        super(2, continuation);
        this.f921d = gVar;
        this.f922e = h0Var;
        this.f923f = jSONArray;
        this.f924g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f921d, this.f922e, this.f923f, this.f924g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g gVar = this.f921d;
        h0 h0Var = this.f922e;
        JSONObject jSONObject = this.f923f.getJSONObject(this.f924g);
        o.f(jSONObject, "getJSONObject(...)");
        gVar.getClass();
        String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString2 = jSONObject.optString("entry");
        String strOptString3 = jSONObject.optString("customName");
        String strOptString4 = jSONObject.optString("prefix");
        String strOptString5 = jSONObject.optString("context");
        try {
            r3 r3Var = (r3) n0.c(r3.class);
            String str = gVar.e().f302069a;
            o.d(strOptString);
            String strDa = ((r4) r3Var).da(str, strOptString);
            m2.j("MBJsApiInjectJsFiles", "injectFiles path:[" + strOptString + "] context:[" + strOptString5 + "] entry[" + strOptString2 + "] wxaPhysical:[" + strDa + ']', null);
            if (strDa.length() == 0) {
                return a.f909f;
            }
            r3 r3Var2 = (r3) n0.c(r3.class);
            String str2 = gVar.e().f302069a;
            o.d(strOptString3);
            t1 t1VarAa = ((r4) r3Var2).aa(str2, strDa, strOptString3, strOptString4);
            e0 e0Var = new e0();
            i1 file = t1VarAa != null ? ((com.tencent.mm.plugin.magicbrush.fs.l) t1VarAa).readFile(strOptString2, e0Var) : null;
            m2.j("MBJsApiInjectJsFiles", "readFile result is:" + file, null);
            if (file != i1.OK) {
                return a.f910g;
            }
            p33.b bVar = p33.b.f324095a;
            Object value = e0Var.f443487a;
            o.f(value, "value");
            ByteBuffer byteBuffer = (ByteBuffer) value;
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            h0Var.D(new String(bArr, wk5.c.f393260a), d.f925a);
            return a.f908e;
        } catch (Exception unused) {
            m2.j("MBJsApiInjectJsFiles", "injectFiles error fileSystem nil wxaPath:" + strOptString + " entry:" + strOptString2, null);
            return a.f911h;
        }
    }
}

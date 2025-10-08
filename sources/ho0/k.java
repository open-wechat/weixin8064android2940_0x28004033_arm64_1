package ho0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;
import zj0.s0;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a */
    public final s0 f263547a;

    /* renamed from: b */
    public final c f263548b;

    /* renamed from: c */
    public final MJILinkAppRequest f263549c;

    /* renamed from: d */
    public final HashMap f263550d;

    /* renamed from: e */
    public final h f263551e;

    /* renamed from: f */
    public do0.g f263552f;

    /* renamed from: g */
    public final Map f263553g;

    public k(s0 s0Var, c requestListener) {
        kotlin.jvm.internal.o.g(requestListener, "requestListener");
        this.f263547a = s0Var;
        this.f263548b = requestListener;
        MJILinkAppRequest mJILinkAppRequest = new MJILinkAppRequest();
        HashSet hashSet = mJILinkAppRequest.f29999h;
        hashSet.add("commandID");
        mJILinkAppRequest.f29992a = 4502;
        hashSet.add("URL");
        mJILinkAppRequest.f29994c = "/ilink/ilinkapp/maas/materials/list";
        hashSet.add("timeoutMillis");
        mJILinkAppRequest.f29993b = 10000;
        hashSet.add("retryCount");
        mJILinkAppRequest.f29995d = 0;
        hashSet.add("limitFlow");
        mJILinkAppRequest.f29996e = false;
        hashSet.add("limitFrequency");
        mJILinkAppRequest.f29997f = false;
        this.f263549c = mJILinkAppRequest;
        HashMap map = new HashMap();
        map.put("result_type", "1");
        map.put("max_result_count", "1");
        map.put("interim_results", "1");
        map.put("stable_results", "1");
        map.put("voice_file_type", "1");
        map.put("voice_encode_type", "1");
        this.f263550d = map;
        this.f263551e = new h(this);
        this.f263553g = new LinkedHashMap();
    }

    public static final JSONObject a(k kVar, String str, ByteBuffer byteBuffer, MJError mJError, int i16, int i17) {
        Object objM311constructorimpl;
        h hVar = kVar.f263551e;
        if (byteBuffer == null) {
            m2.e("AudioRecognitionService", "parseResponse2Json: responseData == null", null);
            hVar.b(str, u.f263605i);
            return null;
        }
        bm5.o oVar = bm5.o.f17067g;
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        bm5.o oVar2 = new bm5.o(bArr);
        Charset charsetForName = Charset.forName(rv.f32703b);
        kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
        String str2 = new String(oVar2.f17071f, charsetForName);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(new JSONObject(str2));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("AudioRecognitionService", "parseResponse2Json: utf8 " + str2 + ' ' + thM314exceptionOrNullimpl + " requestId " + str, null);
            hVar.b(str, u.f263605i);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM311constructorimpl;
        if (jSONObject == null) {
            return null;
        }
        jSONObject.toString();
        int iOptInt = jSONObject.optInt("ret", -1);
        m2.j("AudioRecognitionService", "parseResponse2Json: response ret = " + iOptInt, null);
        if (iOptInt == 0 || iOptInt == 30604) {
            return jSONObject;
        }
        hVar.b(str, u.f263605i);
        return null;
    }
}

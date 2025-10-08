package ur;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k1 f375196a = new k1();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f375197b = ph5.c1.j(new oh5.l("StnCallBack", new oh5.l(1000, 500)), new oh5.l("AlarmStart", new oh5.l(1000, 500)), new oh5.l("AlarmOn", new oh5.l(500, 100)), new oh5.l("ShortLinkEmptyCMD", new oh5.l(500, 50)), new oh5.l("ShortLinkRunCMD", new oh5.l(Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL), 5000)), new oh5.l("LongLinkEmptyCMD", new oh5.l(500, 50)), new oh5.l("LongLinkRunCMD", new oh5.l(30000, 5000)), new oh5.l("LongLinkOnAlarm", new oh5.l(3000, 1000)), new oh5.l("LongLinkBeforeConnection", new oh5.l(Integer.valueOf(CodecError.DEQUEUEINPUTBUFFER_ILLEGAL), 5000)), new oh5.l("LongLinkAfterConnection", new oh5.l(1000, 1000)), new oh5.l("LongLinkAfterReadWrite", new oh5.l(1000, 50)), new oh5.l("LongLinkNoopResp", new oh5.l(500, 50)), new oh5.l("LongLinkNoopReq", new oh5.l(8000, 1000)));

    public final int a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        boolean zJ = nl.k.j(nl.k.f312566p0, null, 1, null);
        Map map = f375197b;
        if (!zJ) {
            Object obj = map.get(key);
            kotlin.jvm.internal.o.d(obj);
            return ((Number) ((oh5.l) obj).f319907d).intValue();
        }
        qy1.d dVarG = qy1.d.g();
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.o.f(locale, "getDefault(...)");
        String lowerCase = key.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        int iD1 = x8.D1(dVarG.j("clicfg_batt_mars_cfg_".concat(lowerCase), "-1", true, true), -1);
        if (iD1 >= 0) {
            return iD1;
        }
        Object obj2 = map.get(key);
        kotlin.jvm.internal.o.d(obj2);
        return ((Number) ((oh5.l) obj2).f319908e).intValue();
    }
}

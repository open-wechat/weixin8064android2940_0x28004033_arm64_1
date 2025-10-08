package pk3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gj4.j;
import gj4.y2;
import i80.v;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends jj4.a {

    /* renamed from: d */
    public static final c f327991d = new c();

    @Override // gj4.q2
    public boolean a(j env, y2 msg) {
        String str;
        int i16;
        o.g(env, "env");
        o.g(msg, "msg");
        int iHashCode = env.f247396a.hashCode();
        Map map = ok3.a.f320348a;
        HashMap map2 = new HashMap();
        v vVar = (v) ok3.a.f320348a.get(Integer.valueOf(iHashCode));
        if (vVar != null) {
            int i17 = vVar.f268233c;
            i = i17 != 0 ? i17 : 32;
            int i18 = vVar.f268236f;
            if (i18 >= 0) {
                map2.put("selectedStartIndex", Integer.valueOf(i18));
            }
            int i19 = vVar.f268237g;
            if (i19 >= 0) {
                map2.put("selectedEndIndex", Integer.valueOf(i19));
            }
            str = vVar.f268231a;
            i16 = vVar.f268232b;
        } else {
            str = "";
            i16 = 0;
        }
        map2.put("content", str);
        map2.put("currentCharLength", Integer.valueOf(i16));
        map2.put("maxCharLength", Integer.valueOf(i));
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", map2);
        m2.j("MicroMsg.JsApiGetTextContent", "JsApi-Call: msg:%s", msg);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return CodecError.CONFIG_SURFACE_NOT_VALID;
    }

    @Override // gj4.q2
    public String c() {
        return "getTextContent";
    }
}

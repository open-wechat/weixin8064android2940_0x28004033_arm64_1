package na1;

import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import ma1.i;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final b f309526a;

    /* renamed from: b, reason: collision with root package name */
    public final t8 f309527b;

    /* renamed from: c, reason: collision with root package name */
    public final int f309528c;

    public d(t8 t8Var) {
        this.f309527b = t8Var;
        this.f309528c = -1;
        this.f309526a = null;
    }

    public final String a(String str) {
        b bVar = this.f309526a;
        if (bVar == null) {
            return str;
        }
        i iVar = (i) bVar;
        iVar.getClass();
        int i16 = this.f309528c;
        if (i16 > 0) {
            iVar.f303679b.evaluateJavascript(String.format(Locale.ENGLISH, "typeof gNodeController != 'undefined' && gNodeController.javaResp(%d, %s);", Integer.valueOf(i16), str), null);
        }
        return null;
    }

    public String b(int i16) {
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(i16));
        ue.f.d(map);
        return a(new lf0.g(map).toString());
    }

    public String c(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        map.put("ret", 0);
        ue.f.d(map);
        return a(new lf0.g(map).toString());
    }

    public d(t8 t8Var, int i16, b bVar) {
        this.f309526a = bVar;
        this.f309527b = t8Var;
        this.f309528c = i16;
    }
}

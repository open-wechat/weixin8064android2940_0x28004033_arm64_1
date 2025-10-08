package xa3;

import com.tencent.mm.vfs.w6;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e */
    public static final a f421869e;

    /* renamed from: f */
    public static final LinkedHashMap f421870f;

    /* renamed from: a */
    public final String f421871a;

    /* renamed from: b */
    public final JSONObject f421872b;

    /* renamed from: c */
    public final String f421873c;

    /* renamed from: d */
    public final String f421874d;

    static {
        a aVar = new a(null);
        f421869e = aVar;
        f421870f = new LinkedHashMap();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().e() + "music/cover/");
        sb6.append("mv_transition/");
        String string = sb6.toString();
        if (w6.k(string)) {
            aVar.a(string);
        }
    }

    public b(String id6, JSONObject nameObj, String wxamPath, String pagPath, boolean z16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(nameObj, "nameObj");
        kotlin.jvm.internal.o.g(wxamPath, "wxamPath");
        kotlin.jvm.internal.o.g(pagPath, "pagPath");
        this.f421871a = id6;
        this.f421872b = nameObj;
        this.f421873c = wxamPath;
        this.f421874d = pagPath;
    }
}

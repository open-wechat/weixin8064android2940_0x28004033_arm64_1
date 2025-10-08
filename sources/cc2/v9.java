package cc2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(p8 p8Var) {
        super(1);
        this.f22723d = p8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List list = (List) obj;
        this.f22723d.d(list);
        if (list != null) {
            Iterator it = list.iterator();
            String strSubstring = "";
            while (it.hasNext()) {
                strSubstring = strSubstring + ((String) it.next()) + ';';
            }
            if (wk5.i0.m(strSubstring, ";", false, 2, null)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ld2.t.f297797a.a(list, linkedHashMap);
            linkedHashMap.put("share_scene", String.valueOf(md2.k4.f304092a.d1()));
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ye(strSubstring, yc2.o4.f434196e, linkedHashMap);
        }
        return oh5.f0.f319900a;
    }
}

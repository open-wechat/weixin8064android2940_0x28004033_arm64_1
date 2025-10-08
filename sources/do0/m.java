package do0;

import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import gf5.ks;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import wq4.m34;

/* loaded from: classes6.dex */
public abstract class m {

    /* renamed from: a */
    public static final oh5.g f215149a = oh5.h.a(i.f215137d);

    public static final r6 a() {
        return (r6) ((oh5.n) f215149a).getValue();
    }

    public static final r6 b(String str) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!a().m()) {
            a().H();
        }
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        r6 r6Var = new r6(a(), rj.k.g(bytes));
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var;
    }

    public static final List c(String str, List list, String str2, long j16, long j17, float f16) {
        if ((str == null || str.length() == 0) || j17 <= j16) {
            return null;
        }
        String strE = t.e(str, "");
        if (strE.length() <= t.c(str2)) {
            m34 m34Var = new m34();
            m34Var.f404633f = strE;
            m34Var.f404634g = str2;
            m34Var.f404631d = 0L;
            m34Var.f404632e = (long) ((j17 - j16) / f16);
            return b0.c(m34Var);
        }
        if (list == null) {
            return null;
        }
        q qVar = new q(list);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ks ksVar = (ks) obj;
            String text = ksVar.getText();
            long j18 = ksVar.f241738e;
            long j19 = ksVar.f241739f;
            kotlin.jvm.internal.o.d(text);
            n nVar = (!(text.length() > 0) || j19 < j18) ? null : ((Boolean) qVar.invoke(Integer.valueOf(i16))).booleanValue() ? new n(" ".concat(text), j18, j19) : new n(text, j18, j19);
            if (nVar != null) {
                arrayList.add(nVar);
            }
            i16 = i17;
        }
        List<f> listB = t.b(arrayList, str2, strE.length());
        ArrayList arrayList2 = new ArrayList(d0.q(listB, 10));
        for (f fVar : listB) {
            m34 m34Var2 = new m34();
            m34Var2.f404633f = fVar.f215127a;
            m34Var2.f404634g = str2;
            m34Var2.f404631d = fVar.f215128b - j16;
            m34Var2.f404632e = (long) ((fVar.f215129c - r5) / f16);
            arrayList2.add(m34Var2);
        }
        return arrayList2;
    }

    public static final List d(JSONObject jSONObject, String str, long j16, long j17, float f16) {
        String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        if ((strOptString == null || strOptString.length() == 0) || j17 <= j16) {
            return null;
        }
        kotlin.jvm.internal.o.d(strOptString);
        String strE = t.e(strOptString, "");
        if (strE.length() <= t.c(str)) {
            m34 m34Var = new m34();
            m34Var.f404633f = strE;
            m34Var.f404634g = str;
            m34Var.f404631d = 0L;
            m34Var.f404632e = (long) ((j17 - j16) / f16);
            return b0.c(m34Var);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("words");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        List<f> listB = t.b(t.a(jSONArrayOptJSONArray, MimeTypes.BASE_TYPE_TEXT, "ms_begin", "ms_end", false), str, strE.length());
        ArrayList arrayList = new ArrayList(d0.q(listB, 10));
        for (f fVar : listB) {
            m34 m34Var2 = new m34();
            m34Var2.f404633f = fVar.f215127a;
            m34Var2.f404634g = str;
            m34Var2.f404631d = fVar.f215128b - j16;
            m34Var2.f404632e = (long) ((fVar.f215129c - r1) / f16);
            arrayList.add(m34Var2);
        }
        return arrayList;
    }
}

package va3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.i72;
import wq4.j72;

/* loaded from: classes9.dex */
public abstract class k {
    public static final void a(i72 i72Var, String prefix, Map values) {
        Integer numG;
        Long lH;
        kotlin.jvm.internal.o.g(i72Var, "<this>");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(values, "values");
        try {
            String strConcat = prefix.concat(".FinderMVSongInfo");
            Object obj = (String) values.get(strConcat + ".songName");
            Object obj2 = "";
            if (obj == null) {
                obj = "";
            }
            i72Var.set(0, obj);
            Object obj3 = (String) values.get(strConcat + ".singer");
            if (obj3 == null) {
                obj3 = "";
            }
            i72Var.set(1, obj3);
            Object obj4 = (String) values.get(strConcat + ".musicDataUrl");
            if (obj4 == null) {
                obj4 = "";
            }
            i72Var.set(2, obj4);
            Object obj5 = (String) values.get(strConcat + ".musicAppId");
            if (obj5 == null) {
                obj5 = "";
            }
            i72Var.set(3, obj5);
            Object obj6 = (String) values.get(strConcat + ".musicWebUrl");
            if (obj6 == null) {
                obj6 = "";
            }
            i72Var.set(4, obj6);
            Object obj7 = (String) values.get(strConcat + ".songId");
            if (obj7 == null) {
                obj7 = "";
            }
            i72Var.set(5, obj7);
            Object obj8 = (String) values.get(strConcat + ".lyric");
            if (obj8 == null) {
                obj8 = "";
            }
            i72Var.set(6, obj8);
            Object obj9 = (String) values.get(strConcat + ".albumName");
            if (obj9 == null) {
                obj9 = "";
            }
            i72Var.set(7, obj9);
            Object obj10 = (String) values.get(strConcat + ".albumUrl");
            if (obj10 == null) {
                obj10 = "";
            }
            i72Var.set(8, obj10);
            Object obj11 = (String) values.get(strConcat + ".genre");
            if (obj11 == null) {
                obj11 = "";
            }
            i72Var.set(9, obj11);
            Object obj12 = (String) values.get(strConcat + ".publicTime");
            if (obj12 == null) {
                obj12 = "";
            }
            i72Var.set(10, obj12);
            String str = (String) values.get(strConcat + ".publicTimeS");
            i72Var.set(11, Long.valueOf((str == null || (lH = wk5.h0.h(str)) == null) ? 0L : lH.longValue()));
            Object obj13 = (String) values.get(strConcat + ".extraInfo");
            if (obj13 == null) {
                obj13 = "";
            }
            i72Var.set(12, obj13);
            Object obj14 = (String) values.get(strConcat + ".identification");
            if (obj14 == null) {
                obj14 = "";
            }
            i72Var.set(13, obj14);
            String str2 = (String) values.get(strConcat + ".duration");
            i72Var.set(14, Integer.valueOf((str2 == null || (numG = wk5.h0.g(str2)) == null) ? 0 : numG.intValue()));
            j72 j72Var = new j72();
            String str3 = (String) values.get(strConcat + ".musicOperationUrl");
            if (str3 == null) {
                str3 = "";
            }
            j72Var.set(0, str3);
            i72Var.set(17, j72Var);
            Object obj15 = (String) values.get(strConcat + ".mid");
            if (obj15 != null) {
                obj2 = obj15;
            }
            i72Var.set(18, obj2);
        } catch (Exception e16) {
            m2.e("FinderMVSongInfo", "parse FinderMVSongInfo from xml fail:" + e16.getLocalizedMessage(), null);
        }
    }

    public static final String b(e64.j0 j0Var, i72 i72Var) {
        if (x8.K0(i72Var != null ? i72Var.getString(5) : null)) {
            StringBuilder sb6 = new StringBuilder("status_");
            sb6.append(j0Var != null ? j0Var.hashCode() : 0);
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder("status_");
        sb7.append(i72Var != null ? i72Var.getString(5) : null);
        return sb7.toString();
    }
}

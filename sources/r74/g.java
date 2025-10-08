package r74;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.a96;

/* loaded from: classes4.dex */
public abstract class g {
    public static final String a(a96 a96Var) {
        StringBuilder sb6 = new StringBuilder();
        if (a96Var != null) {
            try {
                if (a96Var.f394557d > 0) {
                    sb6.append("<tingCategoryItem>");
                    sb6.append("<type>");
                    sb6.append(a96Var.f394557d);
                    sb6.append("</type>");
                    sb6.append("<categoryItem>");
                    String str = a96Var.f394558e;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    sb6.append(str);
                    sb6.append("</categoryItem>");
                    sb6.append("<categoryId>");
                    String str3 = a96Var.f394559f;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    sb6.append(str2);
                    sb6.append("</categoryId>");
                    sb6.append("</tingCategoryItem>");
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.TingAlbumShareParser", "make content error! %s", e16.getMessage());
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}

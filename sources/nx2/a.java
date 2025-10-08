package nx2;

import com.tencent.mm.sdk.platformtools.x8;
import wk5.i0;

/* loaded from: classes6.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (!i0.w(str, ".", false)) {
            str = ".".concat(str);
        }
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).toLowerCase().endsWith(".pdf")) {
            return true;
        }
        String lowerCase = (str == null ? "" : str).toLowerCase();
        if (lowerCase.endsWith(".doc") || lowerCase.endsWith(".docx") || lowerCase.endsWith("wps")) {
            return true;
        }
        String lowerCase2 = (str == null ? "" : str).toLowerCase();
        if (lowerCase2.endsWith(".ppt") || lowerCase2.endsWith(".pptx")) {
            return true;
        }
        if (str == null) {
            str = "";
        }
        String lowerCase3 = str.toLowerCase();
        return lowerCase3.endsWith(".xls") || lowerCase3.endsWith(".xlsx");
    }
}

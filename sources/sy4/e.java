package sy4;

import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.AppAttachNewDownloadUI;
import h65.j;
import java.util.Locale;
import kotlin.jvm.internal.o;
import nt0.g9;
import rn0.q;
import t60.i;

@cv4.b
/* loaded from: classes6.dex */
public final class e extends w implements i {
    public h65.b aa(i8 i8Var) {
        String str;
        if (i8Var == null) {
            return null;
        }
        String strJ = i8Var.j();
        if (d3.E4(i8Var.V0()) && i8Var.J0() == 0) {
            strJ = g9.u(i8Var.j());
        }
        String str2 = strJ;
        q qVarU = q.u(str2);
        if (qVarU == null) {
            m2.s("MicroMsg.OpenMsgCompatService", "getFilePathAndExt fail, msgContent is null", null);
            return null;
        }
        String str3 = qVarU.f347455n;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        Locale locale = Locale.getDefault();
        o.f(locale, "getDefault(...)");
        String lowerCase = str3.toLowerCase(locale);
        o.f(lowerCase, "toLowerCase(...)");
        com.tencent.mm.pluginsdk.model.app.d dVarU6 = AppAttachNewDownloadUI.U6(qVarU.f347435i, i8Var.getMsgId(), i8Var.V0(), qVarU.f347459o, str2);
        if (dVarU6 != null && (str = dVarU6.field_fileFullPath) != null) {
            str4 = str;
        }
        if (!x8.K0(lowerCase)) {
            return j.c(str4, lowerCase);
        }
        m2.s("MicroMsg.OpenMsgCompatService", "filePath:" + str4 + " getFilePathAndExt fail, fileExt is null", null);
        return null;
    }
}

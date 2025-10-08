package dy4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.repairer.config.file.RepairerConfigPreviewFile;
import com.tencent.mm.repairer.config.file.RepairerConfigWeWorkFilePreview;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.uic.file.FileQBUIC;
import com.tencent.mm.ui.container.MMCommonActivity;
import com.tencent.mm.ui.report.k;
import com.tencent.mm.ui.report.l;
import com.tencent.mm.ui.report.y;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.o;
import nt0.g9;
import nz4.b2;
import nz4.g;
import nz4.i0;
import nz4.j1;
import nz4.l0;
import nz4.p1;
import nz4.s0;
import nz4.v;
import nz4.x;
import oh3.g2;
import rn0.q;
import wk5.n0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b */
    public static boolean f217019b;

    /* renamed from: c */
    public static boolean f217020c;

    /* renamed from: a */
    public static final a f217018a = new a();

    /* renamed from: d */
    public static final Set f217021d = new LinkedHashSet();

    static {
        Set set;
        String strF = qy1.d.g().f(new RepairerConfigPreviewFile());
        if (!(strF == null || strF.length() == 0) && !o.b(strF, "0")) {
            f217019b = true;
            o.d(strF);
            Iterator it = n0.b0(strF, new String[]{"/"}, false, 0, 6, null).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                set = f217021d;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                Locale locale = Locale.getDefault();
                o.f(locale, "getDefault(...)");
                String lowerCase = str.toLowerCase(locale);
                o.f(lowerCase, "toLowerCase(...)");
                set.add(lowerCase);
            }
            m2.j("MicroMsg.FilePreviewHelper", "initSupportFileExt: " + strF + ", isFilePreviewSwitchOpen: " + f217019b + ", supportedFileExts: " + set.size(), null);
        }
        f217018a.getClass();
        f217020c = qy1.d.g().c(new RepairerConfigWeWorkFilePreview()) == 1;
        m2.j("MicroMsg.FilePreviewHelper", "initWeWorkFilePreviewSwitch: " + f217020c, null);
    }

    public static void f(a aVar, Context context, i8 msg, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        aVar.getClass();
        o.g(context, "context");
        o.g(msg, "msg");
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        intent.putExtra("app_msg_id", msg.getMsgId());
        intent.putExtra("msg_talker", msg.V0());
        intent.putExtra("download_file", z16);
        intent.putExtra("enter_from_preview", z17);
        m2.j("MicroMsg.FilePreviewHelper", "open AppAttachNewDownloadUI, msgId:" + msg.getMsgId() + ", talker:" + msg.V0() + ", isDownloadFile:" + z16, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/helper/FilePreviewHelper", "startFileDownLoadUI", "(Landroid/content/Context;Lcom/tencent/mm/storage/MsgInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/helper/FilePreviewHelper", "startFileDownLoadUI", "(Landroid/content/Context;Lcom/tencent/mm/storage/MsgInfo;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final String a(i8 msg) {
        String strJ;
        String str;
        o.g(msg, "msg");
        if (d3.E4(msg.V0()) && msg.c2() == 0) {
            strJ = msg.j();
            if (strJ != null) {
                strJ = g9.u(strJ);
            }
            if (strJ == null) {
                strJ = "";
            }
        } else {
            strJ = msg.j();
            o.d(strJ);
        }
        q qVarU = q.u(strJ);
        if (qVarU == null) {
            m2.e("MicroMsg.FilePreviewHelper", "summerapp parse msgContent error, ".concat(strJ), null);
        }
        return (qVarU == null || (str = qVarU.f347455n) == null) ? "" : str;
    }

    public final boolean b(String str) {
        if (str == null) {
            m2.j("MicroMsg.FilePreviewHelper", "isEnablePreviewFileInner fileExt is null", null);
            return false;
        }
        Set set = f217021d;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        o.f(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    public final boolean c() {
        return f217019b;
    }

    public final void d(i8 msg, String str, String str2, boolean z16) {
        zk0 zk0VarN;
        o.g(msg, "msg");
        String strA = z16 ? (str == null || str2 == null || (zk0VarN = g2.n(str, str2)) == null) ? null : zk0VarN.K : a(msg);
        if (strA == null || strA.length() == 0) {
            return;
        }
        k kVar = new k(msg, strA, null, 4, null);
        kVar.f196528d = com.tencent.mm.ui.report.d.f196480e;
        y.f196550a.c(l.f196539f, kVar);
    }

    public final void e(Context context, i8 i8Var) {
        o.g(context, "context");
        if (i8Var == null) {
            m2.e("MicroMsg.FilePreviewHelper", "startFileDownLoadOrPreviewUI msg is null", null);
            return;
        }
        if (f217019b) {
            Intent intent = new Intent(context, (Class<?>) MMCommonActivity.class);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            intent.putExtra("app_msg_id", i8Var.getMsgId());
            intent.putExtra("msg_talker", i8Var.V0());
            Class[] clsArr = {i0.class, s0.class, nz4.b.class, nz4.d.class, j1.class, v.class, g.class, x.class, p1.class, l0.class, FileQBUIC.class, b2.class, nz4.y.class, nz4.g2.class};
            for (int i16 = 0; i16 < 14; i16++) {
                j0.a(intent, clsArr[i16]);
            }
            m2.j("MicroMsg.FilePreviewHelper", "startFilePreviewUI, msgId:" + i8Var.getMsgId() + ", talker:" + i8Var.V0(), null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/helper/FilePreviewHelper", "startFilePreviewUI", "(Landroid/content/Context;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/chatting/helper/FilePreviewHelper", "startFilePreviewUI", "(Landroid/content/Context;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            f(this, context, i8Var, false, false, 4, null);
        }
        d(i8Var, null, null, false);
    }
}

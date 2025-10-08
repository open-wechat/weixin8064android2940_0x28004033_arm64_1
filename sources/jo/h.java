package jo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Process;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.d0$$a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import es2.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import mh4.n2;
import nt0.n8;
import nt0.x1;
import p53.u0;
import qp4.m1;
import rg0.j1;
import tw4.e1;
import wq4.ef4;
import wq4.ff4;

/* loaded from: classes9.dex */
public class h implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281541a = 0;

    static {
        so4.b.b(new h(), "//fts");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws Resources.NotFoundException {
        if (m2.g() > 1) {
            return false;
        }
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        switch (str2) {
            case "copydb":
                r6 r6Var = new r6(j1.u().h(), "FTS5IndexMicroMsg_encrypt.db");
                r6 r6Var2 = new r6(z7.a("/sdcard/IndexMicroMsg.db"));
                if (r6Var2.m()) {
                    r6Var2.l();
                }
                w6.c(r6Var.o(), r6Var2.o());
                return true;
            case "insert":
                fs2.t tVar = new fs2.t();
                tVar.f233110b = ShareElfFile.SectionHeader.SHN_ABS;
                tVar.f233117i = 100;
                if (strArr.length > 2) {
                    try {
                        tVar.f233117i = Integer.valueOf(strArr[2]).intValue();
                    } catch (Exception unused) {
                    }
                }
                if (strArr.length > 3) {
                    tVar.f233114f = strArr[3];
                }
                ((d0) ((z) n0.c(z.class))).ob(10000, tVar);
                return true;
            case "clearconfig":
                y2[] y2VarArr = {y2.USERINFO_WEB_SEARCH_CONFIG_ZH_CN_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_ZH_TW_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_ZH_HK_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_EN_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_AR_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_DE_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_DE_DE_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_ES_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_FR_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_HE_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_HI_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_ID_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_IN_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_IT_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_IW_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_JA_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_KO_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_LO_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_MS_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_MY_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_PL_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_PT_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_RU_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_TH_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_TR_STRING, y2.USERINFO_WEB_SEARCH_CONFIG_VI_STRING};
                for (int i16 = 0; i16 < 26; i16++) {
                    n8.b().q().x(y2VarArr[i16], "");
                }
                return true;
            case "setcorrupttime":
                j1.i();
                j1.u().d().x(y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_TIME_INT_SYNC, 5);
                return true;
            case "clearunread":
                fs2.t tVar2 = new fs2.t();
                tVar2.f233110b = 65524;
                ((d0) ((z) n0.c(z.class))).ob(10000, tVar2);
                return true;
            case "info":
                r6 r6Var3 = new r6(es2.d.f223671r, "FTS5IndexMicroMsgInfo.txt");
                if (r6Var3.m()) {
                    try {
                        b(context, w6.N(r6Var3.o()));
                    } catch (IOException unused2) {
                    }
                }
                return true;
            case "msbiz":
                ff4 ff4VarC = n2.c();
                StringBuilder sb6 = new StringBuilder();
                Iterator it = ff4VarC.f399022d.iterator();
                while (it.hasNext()) {
                    ef4 ef4Var = (ef4) it.next();
                    u0 u0Var = (u0) n0.c(u0.class);
                    String str3 = ef4Var.f398166d;
                    ((o53.a) u0Var).getClass();
                    sb6.append(String.format("%s | %.2f | %s", x1.c(str3), Double.valueOf(ef4Var.f398167e), m1.d("yyyy-MM-dd HH:mm", ef4Var.f398168f / 1000)));
                    sb6.append("\n");
                }
                b(context, sb6.toString());
                return true;
            case "dismisskey":
                String str4 = "test_key_" + System.currentTimeMillis();
                j1.i();
                j1.u().d().x(y2.USERINFO_FTS_MASTER_DB_ENCRYPT_PWD_STRING_SYNC, str4);
                int iMyPid = Process.myPid();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iMyPid));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/console/command/FTSCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/console/command/FTSCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                return true;
            case "deletedb":
                r6 r6Var4 = new r6(j1.u().h(), "FTS5IndexMicroMsg_encrypt.db");
                if (r6Var4.m()) {
                    r6Var4.l();
                }
                int iMyPid2 = Process.myPid();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iMyPid2));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/console/command/FTSCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(obj2, "com/tencent/mm/console/command/FTSCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                return true;
            case "corrupt":
                try {
                    ((d0$$a) ((d0) n0.c(d0.class)).f129190n).onCorruption(null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.CommandTestFTS", e16, "corrupt command", new Object[0]);
                }
                return true;
            case "inserttest":
                fs2.t tVar3 = new fs2.t();
                tVar3.f233110b = 65525;
                ((d0) ((z) n0.c(z.class))).ob(10000, tVar3);
                return true;
            case "addchatroomcontact":
                fs2.t tVar4 = new fs2.t();
                tVar4.f233111c = strArr[2];
                tVar4.f233110b = 65523;
                ((d0) ((z) n0.c(z.class))).ob(10000, tVar4);
                return true;
            default:
                return true;
        }
    }

    public final void b(Context context, String str) throws Resources.NotFoundException {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(19);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        e1.p(context, null, textView, null);
    }
}

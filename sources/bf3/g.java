package bf3;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Process;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import nt0.x1;
import p53.u0;
import qp4.m1;
import rg0.j1;
import tw4.e1;
import we3.n;
import wq4.if5;

/* loaded from: classes7.dex */
public class g implements so4.a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws Resources.NotFoundException {
        double[] dArrC;
        if (m2.g() > 1) {
            return false;
        }
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        char c16 = '\uffff';
        switch (str2.hashCode()) {
            case -1796087539:
                if (str2.equals("printrate")) {
                    c16 = 0;
                    break;
                }
                break;
            case -1424659792:
                if (str2.equals("enabledebug")) {
                    c16 = 1;
                    break;
                }
                break;
            case -1354714445:
                if (str2.equals("copydb")) {
                    c16 = 2;
                    break;
                }
                break;
            case 66125101:
                if (str2.equals("outlimit")) {
                    c16 = 3;
                    break;
                }
                break;
            case 819712873:
                if (str2.equals("deletedb")) {
                    c16 = 4;
                    break;
                }
                break;
        }
        try {
            switch (c16) {
                case 0:
                    if (strArr.length > 2 && d3.E4(str)) {
                        n nVar = (n) n0.c(n.class);
                        nVar.requireAccountInitialized();
                        double[] dArrC2 = nVar.f391480q.c(str, strArr[2]);
                        String str3 = strArr[2];
                        u0 u0Var = (u0) n0.c(u0.class);
                        String str4 = strArr[2];
                        ((o53.a) u0Var).getClass();
                        String str5 = String.format("%s\n%s\n DayClickRate: %.2f\nWeekClickRate: %.2f\nMonthClickRate: %.2f", str3, x1.c(str4), Double.valueOf(dArrC2[0]), Double.valueOf(dArrC2[1]), Double.valueOf(dArrC2[2]));
                        m2.j("MicroMsg.Priority.PriorityCommand", "printrate %s", str5);
                        b(context, str5);
                        break;
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        if (d3.E4(str)) {
                            n nVar2 = (n) n0.c(n.class);
                            nVar2.requireAccountInitialized();
                            dArrC = nVar2.f391480q.c(str, "@all");
                            n nVar3 = (n) n0.c(n.class);
                            nVar3.requireAccountInitialized();
                            com.tencent.mm.plugin.priority.model.c2c.img.f fVar = nVar3.f391480q;
                            fVar.getClass();
                            Cursor cursorH = fVar.f23402a.h(String.format("SELECT *, max(monthreceivecount) FROM %s WHERE chat = ? AND talker <> '%s' GROUP BY chat, talker;", "C2CMsgImgUsage", "@all"), new String[]{str});
                            ArrayList arrayList = new ArrayList(10);
                            while (cursorH.moveToNext()) {
                                arrayList.add(fVar.b(cursorH));
                            }
                            cursorH.close();
                            Collections.sort(arrayList, new cf3.a(fVar));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if5 if5Var = (if5) it.next();
                                stringBuffer.append("\n");
                                u0 u0Var2 = (u0) n0.c(u0.class);
                                String str6 = if5Var.f401543e;
                                ((o53.a) u0Var2).getClass();
                                stringBuffer.append(x1.c(str6));
                                stringBuffer.append("[");
                                stringBuffer.append(if5Var.f401543e);
                                stringBuffer.append("][");
                                stringBuffer.append(m1.d("yyyy-MM-dd", if5Var.f401544f / 1000));
                                stringBuffer.append("]");
                                stringBuffer.append(String.format("%.2f %.2f %.2f %d", Float.valueOf(if5Var.f401551p), Float.valueOf(if5Var.f401552q), Float.valueOf(if5Var.f401553r), Integer.valueOf(if5Var.f401549n)));
                            }
                        } else {
                            n nVar4 = (n) n0.c(n.class);
                            nVar4.requireAccountInitialized();
                            dArrC = nVar4.f391480q.c(str, str);
                        }
                        String str7 = String.format("DayClickRate: %.2f\nWeekClickRate: %.2f\nMonthClickRate: %.2f%s", Double.valueOf(dArrC[0]), Double.valueOf(dArrC[1]), Double.valueOf(dArrC[2]), stringBuffer.toString());
                        m2.j("MicroMsg.Priority.PriorityCommand", "printrate %s", str7);
                        b(context, str7);
                        break;
                    }
                    break;
                case 1:
                    m2.j("MicroMsg.Priority.PriorityCommand", "enabledebug %s", strArr[2]);
                    strArr[2].equals("1");
                    break;
                case 2:
                    m2.j("MicroMsg.Priority.PriorityCommand", "copydb", null);
                    j1.i();
                    String strO = new r6(j1.u().h(), "MicroMsgPriority.db").o();
                    w6.h("/sdcard/tencent/MicroMsg/Download/priority.db");
                    w6.c(strO, "/sdcard/tencent/MicroMsg/Download/priority.db");
                    break;
                case 3:
                    long jLongValue = Long.valueOf(strArr[2]).longValue();
                    m2.j("MicroMsg.Priority.PriorityCommand", "currentCount %d", Long.valueOf(jLongValue));
                    j1.u().d().x(y2.USERINFO_AUTOGETBIG_IMG_CURRENT_LONG, Long.valueOf(jLongValue));
                    break;
                case 4:
                    m2.j("MicroMsg.Priority.PriorityCommand", "deletedb", null);
                    j1.i();
                    w6.h(new r6(j1.u().h(), "MicroMsgPriority.db").o());
                    int iMyPid = Process.myPid();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(iMyPid));
                    Object obj = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/priority/model/PriorityCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/plugin/priority/model/PriorityCommand", "processCommand", "(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    break;
            }
        } catch (Exception unused) {
        }
        return true;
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

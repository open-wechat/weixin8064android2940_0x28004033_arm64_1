package ix4;

import android.text.TextUtils;
import android.text.format.Time;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.l6;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class l0 {
    public static String a(String str, long j16) {
        StringBuilder sb6 = new StringBuilder("time\t");
        Time time = new Time();
        time.set(j16);
        sb6.append(qp4.s.a("yyyy-MM-dd kk:mm", time).toString());
        sb6.append("\ncontent\t");
        sb6.append(str);
        sb6.append("\n");
        return sb6.toString();
    }

    public static void b(nx4.c cVar, i8 i8Var, Map map, int i16) {
        String strA;
        if (w55.j.e(i8Var) && ((l6) ((hx4.a0) cVar.f315255c.a(hx4.a0.class))).p0() && !((l6) ((hx4.a0) cVar.f315255c.a(hx4.a0.class))).o0()) {
            if (map == null) {
                map = w55.j.c(i8Var);
            }
            StringBuilder sb6 = new StringBuilder();
            if (i8Var.getType() != 318767153) {
                if (i8Var.getType() == 721420337) {
                    if (!TextUtils.isEmpty(i8Var.j())) {
                        strA = a(a3.f181960a.getResources().getString(R.string.he9), OfflineScanContext.CREATOR.a(i8Var.j()).f149438n);
                    }
                } else if (i8Var.getType() == 1075839025) {
                    String str = (String) map.get(".msg.appmsg.extinfo.notifymsg.title.nickname");
                    boolean z16 = x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    sb6.append("nickname\t");
                    sb6.append(str);
                    sb6.append("\n");
                    int i17 = 1;
                    String str2 = ".msg.appmsg.extinfo.notifymsg.display_list.ext_item";
                    while (map.containsKey(str2)) {
                        String str3 = (String) map.get(str2 + ".content");
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            sb6.append("content\t");
                            sb6.append(str3);
                            sb6.append("\n");
                        }
                        String str4 = (String) map.get(str2 + ".reason");
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            sb6.append("reason\t");
                            sb6.append(str4);
                            sb6.append("\n");
                        }
                        str2 = ".msg.appmsg.extinfo.notifymsg.display_list.ext_item" + i17;
                        i17++;
                    }
                    if (i17 == 1) {
                        String str5 = ".msg.appmsg.extinfo.notifymsg.display_list.item";
                        while (map.containsKey(str5)) {
                            String str6 = (String) map.get(str5 + ".topic");
                            if (str6 == null) {
                                str6 = "";
                            }
                            String str7 = (String) map.get(str5 + ".content");
                            if (str7 == null) {
                                str7 = "";
                            }
                            sb6.append(str6);
                            sb6.append("\t");
                            sb6.append(str7);
                            sb6.append("\n");
                            str5 = ".msg.appmsg.extinfo.notifymsg.display_list.item" + i17;
                            i17++;
                        }
                    }
                }
                strA = sb6.toString();
            } else if (x8.O((String) map.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1) == 2) {
                String str8 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_nickname");
                String str9 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_time");
                String str10 = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_content");
                sb6.append("nickname\t");
                sb6.append(str8);
                sb6.append("\ntime\t");
                sb6.append(str9);
                sb6.append("\ncontent\t");
                sb6.append(str10);
                sb6.append("\n");
                strA = sb6.toString();
            } else {
                int i18 = 0;
                while (true) {
                    if (i18 >= 100) {
                        break;
                    }
                    String str11 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line";
                    if (i18 != 0) {
                        str11 = ".msg.appmsg.mmreader.template_detail.line_content.lines.line" + i18;
                    }
                    String str12 = (String) map.get(str11 + ".value.word");
                    if (str12 == null) {
                        str12 = "";
                    }
                    String str13 = (String) map.get(str11 + ".key.word");
                    if (str13 == null) {
                        str13 = "";
                    }
                    if (x8.K0(str12) && x8.K0(str13)) {
                        m2.j("ServiceNotifyFoldReport", "getReportContent : lines count = %d", Integer.valueOf(i18));
                        break;
                    }
                    sb6.append(str13);
                    sb6.append("\t");
                    sb6.append(str12);
                    sb6.append("\n");
                    i18++;
                }
                strA = sb6.toString();
            }
            c(cVar, i8Var, map, strA, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x013a  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(nx4.c r17, com.tencent.mm.storage.i8 r18, java.util.Map r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ix4.l0.c(nx4.c, com.tencent.mm.storage.i8, java.util.Map, java.lang.String, int):void");
    }
}

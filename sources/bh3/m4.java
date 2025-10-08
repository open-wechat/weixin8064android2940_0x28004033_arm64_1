package bh3;

import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m4 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n4 f16055a;

    public m4(n4 n4Var) {
        this.f16055a = n4Var;
    }

    @Override // tw4.c1
    public void l(int i16) {
        n4 n4Var = this.f16055a;
        if (i16 == 3) {
            ReadMailUI readMailUI = n4Var.f16061d;
            String str = ReadMailUI.P;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(readMailUI.f145711e);
            sb6.append(";");
            String str2 = readMailUI.f145712f;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(sb6.toString()), wg3.a.class, null);
            readMailUI.finish();
            return;
        }
        Intent intent = new Intent();
        intent.setClass(n4Var.f16061d, ComposeUI.class);
        intent.putExtra("mailid", n4Var.f16061d.f145713g.f423394a);
        intent.putExtra("subject", n4Var.f16061d.f145713g.f423396c);
        String[] mailAddrStringArray = n4Var.f16061d.f145717n.getMailAddrStringArray();
        String[] mailAddrStringArray2 = n4Var.f16061d.f145719p.getMailAddrStringArray();
        String[] mailAddrStringArray3 = n4Var.f16061d.f145718o.getMailAddrStringArray();
        if (i16 == 0) {
            intent.putExtra("composeType", 2);
            intent.putExtra("toList", mailAddrStringArray);
        } else if (i16 == 1) {
            intent.putExtra("composeType", 2);
            String[] strArr = new String[mailAddrStringArray.length + mailAddrStringArray2.length];
            int length = mailAddrStringArray.length;
            int i17 = 0;
            int i18 = 0;
            while (i17 < length) {
                strArr[i18] = mailAddrStringArray[i17];
                i17++;
                i18++;
            }
            int length2 = mailAddrStringArray2.length;
            int i19 = 0;
            while (i19 < length2) {
                strArr[i18] = mailAddrStringArray2[i19];
                i19++;
                i18++;
            }
            intent.putExtra("toList", strArr);
            intent.putExtra("ccList", mailAddrStringArray3);
        } else {
            if (i16 != 2) {
                return;
            }
            intent.putExtra("mail_content", n4Var.f16061d.f145713g.f423402i);
            intent.putExtra("mail_attach", n4Var.f16061d.f145713g.f423400g);
            intent.putExtra("mail_mode", 21);
            intent.putExtra("composeType", 3);
        }
        ReadMailUI readMailUI2 = n4Var.f16061d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(readMailUI2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$7$1", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        readMailUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(readMailUI2, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$7$1", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}

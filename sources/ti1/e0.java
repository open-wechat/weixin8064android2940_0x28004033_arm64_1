package ti1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.s9;
import r53.l3;
import wq4.pa4;

/* loaded from: classes7.dex */
public class e0 implements l3 {

    /* renamed from: d, reason: collision with root package name */
    public String f364689d;

    public e0(String str) {
        this.f364689d = str;
    }

    @Override // r53.l3
    public void d(pa4 pa4Var, i8 i8Var) {
        StringBuilder sb6 = new StringBuilder("<msgsource>");
        sb6.append("<strangerantispamticket ticket=\"" + this.f364689d + "\"></strangerantispamticket>");
        String strP = s9.p();
        if (strP == null) {
            strP = "";
        }
        sb6.append(strP);
        String str = (x8.K0(pa4Var.f407232i) || !pa4Var.f407232i.startsWith("<msgsource>")) ? "<msgsource></msgsource>" : pa4Var.f407232i;
        pa4Var.f407232i = str;
        pa4Var.f407232i = str.replace("<msgsource>", sb6.toString());
    }
}

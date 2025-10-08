package de3;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import rn0.q;
import v55.r0;
import v55.s0;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public class a extends rn0.h {

    /* renamed from: b */
    public rt4 f210580b = new rt4();

    @Override // rn0.h
    public rn0.h a() {
        a aVar = new a();
        aVar.f210580b = this.f210580b;
        return aVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        rt4 rt4Var = this.f210580b;
        int i18 = s0.f378973a;
        StringBuilder sb7 = new StringBuilder("<patMsg><chatUser>");
        String str2 = rt4Var.f409276d;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        sb7.append(str2);
        sb7.append("</chatUser><records><recordNum>");
        LinkedList linkedList = rt4Var.f409277e;
        sb7.append(linkedList.size());
        sb7.append("</recordNum>");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            st4 st4Var = (st4) it.next();
            sb7.append("<record><fromUser>");
            String str3 = st4Var.f410153d;
            if (str3 == null) {
                str3 = "";
            }
            sb7.append(str3);
            sb7.append("</fromUser><pattedUser>");
            String str4 = st4Var.f410154e;
            if (str4 == null) {
                str4 = "";
            }
            sb7.append(str4);
            sb7.append("</pattedUser><template>");
            sb7.append(da.a(st4Var.f410155f));
            sb7.append("</template>");
            if (st4Var instanceof r0) {
                sb7.append("<templete>");
                sb7.append(da.a(((r0) st4Var).f378967o));
                sb7.append("</templete>");
            }
            sb7.append("<createTime>");
            sb7.append(st4Var.f410156g);
            sb7.append("</createTime><readStatus>");
            sb7.append(st4Var.f410157h);
            sb7.append("</readStatus><svrId>");
            sb7.append(st4Var.f410158i);
            sb7.append("</svrId><showModifyTip>");
            sb7.append(st4Var.f410159m);
            sb7.append("</showModifyTip><isNewPatMsg>");
            sb7.append(st4Var.f410160n);
            sb7.append("</isNewPatMsg></record>");
        }
        sb7.append("</records></patMsg>");
        sb6.append(sb7.toString());
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f210580b = s0.f(".msg.appmsg", map);
    }
}

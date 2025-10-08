package fm1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public int f231712a;

    /* renamed from: b, reason: collision with root package name */
    public String f231713b;

    /* renamed from: c, reason: collision with root package name */
    public int f231714c;

    public static o a(rn0.q qVar) {
        Map map = qVar.D2;
        o oVar = new o();
        String str = (String) map.get(".msg.appmsg.giftcard_info.order_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        oVar.f231713b = str;
        oVar.f231712a = rj.v.b((String) map.get(".msg.appmsg.giftcard_info.biz_uin"));
        oVar.f231714c = rj.v.b((String) map.get(".msg.appmsg.giftcard_info.ver"));
        return oVar;
    }
}

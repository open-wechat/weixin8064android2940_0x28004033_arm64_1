package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class m0 {

    /* renamed from: a */
    public int f347367a;

    /* renamed from: b */
    public int f347368b;

    public static final m0 a(String str) {
        Map map;
        m0 m0Var = new m0();
        q qVarU = q.u(str);
        if (qVarU != null && (map = qVarU.D2) != null) {
            m0Var.f347367a = x8.O((String) map.get(".msg.appmsg.xmlfulllen"), 0);
            m0Var.f347368b = x8.O((String) map.get(".msg.appmsg.realinnertype"), 0);
        }
        return m0Var;
    }
}

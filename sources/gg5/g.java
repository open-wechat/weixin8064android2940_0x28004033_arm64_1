package gg5;

import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class g {
    public static synchronized com.tencent.xweb.a a(Object obj) {
        com.tencent.xweb.a aVar = new com.tencent.xweb.a();
        if (!(obj instanceof i)) {
            return aVar;
        }
        i iVar = (i) obj;
        String str = iVar.f246946b;
        String str2 = iVar.f246947c;
        if (str.equals("executeCommand")) {
            String[] strArrS = com.tencent.xweb.b.m().s(iVar.f246947c);
            if (strArrS != null && strArrS.length >= 2) {
                str = strArrS[0];
                str2 = strArrS[1];
            }
            return aVar;
        }
        w3.b("ConfigCmdProc", "processCommand, type:" + str + ", value:" + str2);
        if (!"revertToVersion".equals(str)) {
            return aVar;
        }
        aVar.f204193a = true;
        a0 a0VarE = b0.e(str2);
        if (a0VarE.f246893a) {
            w3.f("ConfigCmdProc", "handleCommandRevertToVersion, version:" + str2);
            eg5.g.a(XWalkEnvironment.f321769c, a0VarE.b());
        }
        return aVar;
    }
}

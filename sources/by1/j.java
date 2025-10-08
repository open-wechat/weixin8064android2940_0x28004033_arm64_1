package by1;

import com.tencent.mm.autogen.events.HellSessionIdEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public abstract class j {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf("_");
        if (iLastIndexOf <= 0 || iLastIndexOf >= str.length() - 1) {
            return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.h(str);
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        return com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.h(strSubstring) + "_" + str.substring(iLastIndexOf + 1);
    }

    public static void b(String str) {
        String strD = ay1.c.g().d();
        g.aa().getClass();
        m2.j("MicroMsg.HellBizService", "HABBYGE-MALI, notifyGetSessionId: requestId:%s, sessionId:%s", str, strD);
        HellSessionIdEvent hellSessionIdEvent = new HellSessionIdEvent();
        hellSessionIdEvent.f51781g.getClass();
        hellSessionIdEvent.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0578 A[LOOP:9: B:276:0x0572->B:278:0x0578, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010d  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [wq4.po5] */
    /* JADX WARN: Type inference failed for: r0v35, types: [wq4.po5] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [wq4.rw2] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c() {
        /*
            Method dump skipped, instructions count: 1731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: by1.j.c():java.lang.String");
    }
}

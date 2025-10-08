package dv0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class d1 {

    /* renamed from: a */
    public static final HashMap f216285a = new HashMap();

    public static final boolean a(g73.a msgIdTalker, com.tencent.mm.modelbase.n1 scene) {
        Object c4Var;
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        kotlin.jvm.internal.o.g(scene, "scene");
        int type = scene.getType();
        HashMap map = f216285a;
        synchronized (map) {
            c1 c1Var = (c1) map.get(msgIdTalker);
            if (c1Var != null && c1Var.f216268b) {
                com.tencent.mm.sdk.platformtools.m2.s("MMRevoke.RevokeMsgManager", "tryToSendMsgCgi() called with isRevokingMsg: msgIdTalker = " + msgIdTalker + " sceneType:" + type + " scene:" + scene + " cancel msg send", null);
                return true;
            }
            Object c1Var2 = map.get(msgIdTalker);
            if (c1Var2 == null) {
                c1Var2 = new c1(false, false, 0L, false, 15, null);
                map.put(msgIdTalker, c1Var2);
            }
            ((c1) c1Var2).f216267a = true;
            if (msgIdTalker.f236580a == 0) {
                boolean z16 = x8.f182599a;
                c4Var = new c4();
            } else {
                c4Var = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MMRevoke.RevokeMsgManager", "tryToSendMsgCgi() called with: msgIdTalker = " + msgIdTalker + " sceneType:" + type + ' ' + c4Var, null);
            return false;
        }
    }
}

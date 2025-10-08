package ii2;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.Map;
import r53.a4;
import rg0.j1;
import wk5.i0;
import wq4.rg5;
import wq4.sg5;

/* loaded from: classes.dex */
public final class y implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map values, p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (kotlin.jvm.internal.o.b(str, "FINDER_MENTION_LIST_INTERACTION_JUMP_CONFIG")) {
            sg5 sg5Var = new sg5();
            LinkedList linkedList = new LinkedList();
            m2.j("Finder.FinderMentionListInteractionJumpConsumer", "msg values: " + values, null);
            String string = ".sysmsg.RewardTipsInfoList.rewardTipsInfos";
            int i16 = 1;
            while (values.containsKey(string)) {
                m2.j("Finder.FinderMentionListInteractionJumpConsumer", "prefix: " + string, null);
                rg5 rg5Var = new rg5();
                for (Map.Entry entry : values.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (i0.x(str2, string + ".triggerType", false, 2, null)) {
                        rg5Var.getList(0).add(Integer.valueOf(x8.D1(str3, 0)));
                    }
                }
                rg5Var.set(1, Integer.valueOf(x8.D1((String) values.get(string + ".jumpType"), 0)));
                rg5Var.set(2, Integer.valueOf(x8.D1((String) values.get(string + ".showType"), 0)));
                rg5Var.set(3, x8.z1((String) values.get(string + ".h5Link"), new Object[0]));
                rg5Var.set(4, Long.valueOf(x8.E1((String) values.get(string + ".expireTime"))));
                linkedList.add(rg5Var);
                m2.j("Finder.FinderMentionListInteractionJumpConsumer", "RewardTipsInfo, index: " + i16 + ", triggerType: " + rg5Var.getList(0) + ", jumpType: " + rg5Var.getInteger(1) + ", showType: " + rg5Var.getInteger(2) + ", link: " + rg5Var.getString(3) + ", expireTime: " + rg5Var.getLong(4), null);
                StringBuilder sb6 = new StringBuilder(".sysmsg.RewardTipsInfoList.rewardTipsInfos");
                sb6.append(i16);
                string = sb6.toString();
                i16++;
            }
            sg5Var.set(0, linkedList);
            m2.j("Finder.FinderMentionListInteractionJumpConsumer", "transXmlToFinderKeyWordsJumpConfigMsg: " + sg5Var, null);
            if (sg5Var.getList(0).size() > 0) {
                try {
                    j1.u().d().x(y2.USERINFO_MENTION_LIST_INTERACTION_JUMP_STRING_SYNC, x8.l(sg5Var.toByteArray()));
                } catch (Exception unused) {
                }
            } else {
                j1.u().d().x(y2.USERINFO_MENTION_LIST_INTERACTION_JUMP_STRING_SYNC, "");
            }
        }
        return null;
    }
}

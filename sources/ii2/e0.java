package ii2;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.finder.storage.tc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.Map;
import r53.a4;
import wq4.g61;
import wq4.j61;
import wq4.k61;

/* loaded from: classes8.dex */
public final class e0 implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map values, p0 addMsgInfo) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        Object[] objArr = null;
        if (!kotlin.jvm.internal.o.b(str, "FinderHotWordsJumpMsg")) {
            return null;
        }
        ((w6) n0.c(w6.class)).se().G0(false);
        j61 j61Var = new j61();
        LinkedList linkedList = new LinkedList();
        m2.j("Finder.FinderSnsKeyWordsJumpConsumer", "msg values: " + values, null);
        int i16 = 1;
        String str2 = ".sysmsg.msg.infos";
        while (values.containsKey(str2)) {
            m2.j("Finder.FinderSnsKeyWordsJumpConsumer", "prefix: " + str2, objArr);
            k61 k61Var = new k61();
            k61Var.set(0, Integer.valueOf(x8.D1((String) values.get(str2 + ".start_time"), 0)));
            k61Var.set(1, Integer.valueOf(x8.D1((String) values.get(str2 + ".end_time"), 0)));
            k61Var.set(2, (String) values.get(str2 + ".key_word"));
            g61 g61Var = new g61();
            g61Var.set(0, Integer.valueOf(x8.D1((String) values.get(str2 + ".jump_info.jump_dest"), 0)));
            g61Var.set(1, Integer.valueOf(x8.D1((String) values.get(str2 + ".jump_info.jump_scene"), 0)));
            g61Var.set(2, (String) values.get(str2 + ".jump_info.jump_bypass_info"));
            k61Var.set(3, g61Var);
            linkedList.add(k61Var);
            str2 = ".sysmsg.msg.infos" + i16;
            i16++;
            objArr = null;
        }
        j61Var.set(0, linkedList);
        m2.j("Finder.FinderSnsKeyWordsJumpConsumer", "transXmlToFinderKeyWordsJumpConfigMsg: " + j61Var, null);
        LinkedList list = j61Var.getList(0);
        if (list == null || list.isEmpty()) {
            ((w6) n0.c(w6.class)).se().G0(true);
        } else {
            LinkedList<k61> list2 = j61Var.getList(0);
            if (list2 != null) {
                long j16 = 1;
                for (k61 k61Var2 : list2) {
                    tc0 tc0Var = new tc0();
                    long j17 = j16 + 1;
                    tc0Var.field_localId = j16;
                    g61 g61Var2 = (g61) k61Var2.getCustom(3);
                    tc0Var.field_jumpScene = g61Var2 != null ? g61Var2.getInteger(1) : -1;
                    g61 g61Var3 = (g61) k61Var2.getCustom(3);
                    tc0Var.field_jumpDest = g61Var3 != null ? g61Var3.getInteger(0) : -1;
                    tc0Var.field_startTime = k61Var2.getInteger(0);
                    tc0Var.field_endTime = k61Var2.getInteger(1);
                    tc0Var.field_keyWord = k61Var2.getString(2);
                    g61 g61Var4 = (g61) k61Var2.getCustom(3);
                    tc0Var.field_passByInfo = g61Var4 != null ? g61Var4.getString(2) : null;
                    ((w6) n0.c(w6.class)).se().x0(tc0Var);
                    j16 = j17;
                }
            }
            ((w6) n0.c(w6.class)).se().doNotify("SnsHotWord add data");
        }
        return null;
    }
}

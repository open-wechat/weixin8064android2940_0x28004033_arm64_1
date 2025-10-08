package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class r0 implements ws4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f188032a;

    public r0(s0 s0Var) {
        this.f188032a = s0Var;
    }

    @Override // ws4.b
    public void handleEvent(List eventList) {
        Integer num;
        kotlin.jvm.internal.o.g(eventList, "eventList");
        Iterator it = eventList.iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((LinkedHashMap) ((q0) it.next()).f187980a).entrySet()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) entry.getKey();
                View view = (View) entry.getValue();
                s0 s0Var = this.f188032a;
                s0Var.getClass();
                int height = view.getHeight();
                if (height != 0) {
                    if (i8Var.getType() == 1) {
                        s0Var.f188061h.put(Integer.valueOf((i8Var.j().length() / 10) * 10), Integer.valueOf(height));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemHeightRecordComponent", "realRecordMsgHeight[" + i8Var.getMsgId() + "][" + i8Var.j().length() + "]:" + height, null);
                    } else {
                        Map map = s0Var.f188060g;
                        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                        if (!linkedHashMap.keySet().contains(Integer.valueOf(i8Var.getType())) || ((num = (Integer) linkedHashMap.get(Integer.valueOf(i8Var.getType()))) != null && num.intValue() == 0)) {
                            map.put(Integer.valueOf(i8Var.getType()), Integer.valueOf(height));
                            com.tencent.mm.sdk.platformtools.r4.H("MMKV_ItemHeightRecord").putInt(String.valueOf(i8Var.getType()), height);
                        }
                    }
                }
            }
        }
    }
}

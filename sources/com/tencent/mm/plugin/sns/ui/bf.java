package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class bf implements Comparator {
    public bf(SnsChatRoomMemberUI snsChatRoomMemberUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$2");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$2");
        int i16 = ((df) obj2).f158374b - ((df) obj).f158374b;
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$2");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$2");
        return i16;
    }
}

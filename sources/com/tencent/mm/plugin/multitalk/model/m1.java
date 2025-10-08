package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.Comparator;

/* loaded from: classes13.dex */
public class m1 implements Comparator {
    public m1(v0 v0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((MultiTalkGroupMember) obj).f67492h;
        int i17 = ((MultiTalkGroupMember) obj2).f67492h;
        if (i16 > i17) {
            return -1;
        }
        return i16 < i17 ? 1 : 0;
    }
}

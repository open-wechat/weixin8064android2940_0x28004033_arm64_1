package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.Comparator;

/* loaded from: classes13.dex */
public class n1 implements Comparator {
    public n1(v0 v0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        MultiTalkGroupMember multiTalkGroupMember = (MultiTalkGroupMember) obj2;
        int i16 = ((MultiTalkGroupMember) obj).f67490f;
        if (i16 == 10 && multiTalkGroupMember.f67490f == 10) {
            return 0;
        }
        if (i16 == 10) {
            return -1;
        }
        return i16 == 10 ? 1 : 0;
    }
}

package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.Comparator;

/* loaded from: classes13.dex */
public class l1 implements Comparator {
    public l1(v0 v0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return -((MultiTalkGroupMember) obj).f67488d.compareTo(((MultiTalkGroupMember) obj2).f67488d);
    }
}

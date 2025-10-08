package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes13.dex */
public final class a0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f141443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f141444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f141445f;

    public a0(b0 b0Var, List list, String str) {
        this.f141443d = b0Var;
        this.f141444e = list;
        this.f141445f = str;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        MultiTalkGroupMember multiTalkGroupMember = (MultiTalkGroupMember) obj;
        MultiTalkGroupMember multiTalkGroupMember2 = (MultiTalkGroupMember) obj2;
        String str = multiTalkGroupMember.f67488d;
        String usrName = multiTalkGroupMember2.f67488d;
        kotlin.jvm.internal.o.f(usrName, "usrName");
        int iCompareTo = str.compareTo(usrName);
        String userName = this.f141445f;
        kotlin.jvm.internal.o.f(userName, "$userName");
        b0 b0Var = this.f141443d;
        List list = this.f141444e;
        return (b0.A3(b0Var, multiTalkGroupMember, list, userName) + (iCompareTo > 0 ? 1 : iCompareTo == 0 ? -1 : 0)) - b0.A3(b0Var, multiTalkGroupMember2, list, userName);
    }
}

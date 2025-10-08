package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.autogen.events.FinderExposeInfoChangeEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.LinkedList;
import wq4.ud2;

/* loaded from: classes2.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderExposeInfoChangeEvent f125164d;

    /* renamed from: e */
    public final /* synthetic */ FinderExposeChangedEventListener f125165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(FinderExposeInfoChangeEvent finderExposeInfoChangeEvent, FinderExposeChangedEventListener finderExposeChangedEventListener) {
        super(0);
        this.f125164d = finderExposeInfoChangeEvent;
        this.f125165e = finderExposeChangedEventListener;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list;
        dl.eb ebVar = this.f125164d.f51620g;
        long j16 = ebVar.f212693a;
        ud2 ud2Var = ebVar.f212694b;
        int i16 = ebVar.f212695c;
        FinderExposeChangedEventListener finderExposeChangedEventListener = this.f125165e;
        String f115744d = finderExposeChangedEventListener.getF115744d();
        StringBuilder sb6 = new StringBuilder("[FinderExposeChangedEventListener] feedId=");
        sb6.append(j16);
        sb6.append(" commentList=");
        sb6.append((ud2Var == null || (list = ud2Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        sb6.append(" totalCommentCount=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(f115744d, sb6.toString(), null);
        FinderItem finderItemD = finderExposeChangedEventListener.d(j16);
        if (finderItemD != null) {
            com.tencent.mm.sdk.platformtools.m2.j(finderExposeChangedEventListener.getF115744d(), "[FinderExposeChangedEventListener] feedObject: " + finderItemD.getFeedObject().hashCode() + ", " + finderItemD.getId(), null);
            if (ud2Var != null) {
                LinkedList<FinderCommentInfo> list2 = ud2Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getCommentList(...)");
                finderItemD.setCommentList(list2);
            }
            if (i16 >= 0) {
                finderItemD.setCommentCount(i16);
            }
            finderExposeChangedEventListener.f(j16, ud2Var);
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.io1;

/* loaded from: classes.dex */
public final class id implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVoteHistoryUI f104402a;

    public id(FinderLiveVoteHistoryUI finderLiveVoteHistoryUI) {
        this.f104402a = finderLiveVoteHistoryUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.g byteString = ((io1) fVar.f66523d).getByteString(2);
            FinderLiveVoteHistoryUI finderLiveVoteHistoryUI = this.f104402a;
            finderLiveVoteHistoryUI.f103656v = byteString;
            finderLiveVoteHistoryUI.f103655u = ((io1) fVar.f66523d).getInteger(3);
            ap2.z zVar = finderLiveVoteHistoryUI.f103653s;
            if (zVar != null) {
                LinkedList list = ((io1) fVar.f66523d).getList(1);
                ArrayList arrayList = zVar.f8584d;
                if (list != null) {
                    arrayList.addAll(list);
                    zVar.notifyDataSetChanged();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

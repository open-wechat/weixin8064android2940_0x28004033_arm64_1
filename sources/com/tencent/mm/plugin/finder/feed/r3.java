package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f103043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f103044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pj0.r f103045f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f103046g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(LinkedList linkedList, b7 b7Var, pj0.r rVar, sf2.y0 y0Var) {
        super(0);
        this.f103043d = linkedList;
        this.f103044e = b7Var;
        this.f103045f = rVar;
        this.f103046g = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList level2Comments = this.f103043d;
        kotlin.jvm.internal.o.f(level2Comments, "$level2Comments");
        ArrayList arrayList = new ArrayList();
        Iterator it = level2Comments.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            b7 b7Var = this.f103044e;
            sf2.y0 y0Var = this.f103046g;
            if (!zHasNext) {
                b7.r(b7Var, arrayList, y0Var, true);
                b7Var.f100472J = true;
                this.f103045f.b(pj0.u.f327774f);
                return oh5.f0.f319900a;
            }
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) it.next();
            kotlin.jvm.internal.o.d(finderCommentInfo);
            FinderItem finderItem = b7Var.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long id6 = finderItem.getId();
            long itemId = y0Var.getItemId();
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = id6;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, finderCommentInfo);
            ld0Var.v1(itemId);
            arrayList.add(new sf2.y0(ld0Var));
        }
    }
}

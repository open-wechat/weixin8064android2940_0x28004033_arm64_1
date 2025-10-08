package com.tencent.mm.plugin.finder.feed;

import android.database.Cursor;
import com.tencent.mm.plugin.finder.storage.ld0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class dv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(yx yxVar) {
        super(0);
        this.f100741d = yxVar;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.plugin.finder.storage.l lVarQc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).qc();
        String str = lVarQc.f119952e + " WHERE actionType = 1 and state = -1 and  canRemove = 0 group By feedId";
        Cursor cursorA = lVarQc.f119951d.a(str, null, 2);
        LinkedList<com.tencent.mm.plugin.finder.storage.k> linkedList = new LinkedList();
        try {
            if (cursorA.moveToFirst()) {
                do {
                    ld0 ld0Var = new ld0();
                    ld0Var.convertFrom(cursorA);
                    long j16 = ld0Var.field_feedId;
                    String str2 = ld0Var.field_objectNonceId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedList.add(new com.tencent.mm.plugin.finder.storage.k(j16, str2));
                } while (cursorA.moveToNext());
            }
            ai5.b.a(cursorA, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "getAllFailedCommentFeedIds " + str + " listSize:" + linkedList.size(), null);
            yx yxVar = this.f100741d;
            ConcurrentLinkedQueue concurrentLinkedQueue = yxVar.f105317l1;
            for (com.tencent.mm.plugin.finder.storage.k kVar : linkedList) {
                concurrentLinkedQueue.add(new sf2.p(kVar.f119893a, kVar.f119894b, 0, 4, null));
            }
            ah0.v.V(new cv(yxVar));
            return oh5.f0.f319900a;
        } finally {
        }
    }
}

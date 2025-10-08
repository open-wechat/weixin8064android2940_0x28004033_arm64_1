package com.tencent.mm.plugin.finder.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class l extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f119949f = {ht4.l0.getCreateSQLs(kd0.L, "FinderAction")};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f119950g;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119951d;

    /* renamed from: e, reason: collision with root package name */
    public final String f119952e;

    static {
        String[] INDEX_CREATE = gl.s3.f252396u;
        kotlin.jvm.internal.o.f(INDEX_CREATE, "INDEX_CREATE");
        ArrayList arrayList = (ArrayList) ph5.z.x0(INDEX_CREATE);
        arrayList.add("CREATE INDEX IF NOT EXISTS " + kd0.M + " ON FinderAction ( actionType,state,postTime )");
        arrayList.add("CREATE INDEX IF NOT EXISTS " + kd0.N + " ON FinderAction (actionType,feedId, postTime)");
        f119950g = (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ht4.i0 db6) {
        super(db6, kd0.L, "FinderAction", f119950g);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = kd0.L;
        this.f119951d = db6;
        this.f119952e = "SELECT * FROM FinderAction";
    }

    public final long G0(ld0 action) {
        kotlin.jvm.internal.o.g(action, "action");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FINDACTION_MAXID_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 1L);
        rg0.j1.u().d().x(y2Var, Long.valueOf(1 + jT));
        action.field_localCommentId = jT;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "new feed action rowId " + this.f119951d.c("FinderAction", "localCommentId", action.convertTo()) + ' ' + ah0.b0.g(action) + " localID: " + jT, null);
        long j16 = action.field_feedId;
        long jY0 = action.y0();
        long j17 = action.field_localCommentId;
        ht4.e0 e0Var = kd0.L;
        O0(j16, jY0, j17, kd0.Q, action);
        return jT;
    }

    public final void O0(long j16, long j17, long j18, int i16, ld0 ld0Var) {
        FinderCommentChangeEvent finderCommentChangeEvent = new FinderCommentChangeEvent();
        dl.va vaVar = finderCommentChangeEvent.f51611g;
        vaVar.f214343a = j16;
        vaVar.f214344b = j17;
        vaVar.getClass();
        vaVar.f214345c = i16;
        vaVar.f214346d = ld0Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "postEvent, feedId:" + j16 + ", commentId:" + j17 + ", localId:" + j18 + ", opType:" + i16, null);
        finderCommentChangeEvent.e();
    }

    public final boolean R0(long j16) {
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z16 = this.f119951d.delete("FinderAction", "localCommentId=?", new String[]{sb6.toString()}) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "removeUnsentComment " + j16 + " ret:" + z16, null);
        return z16;
    }

    public final boolean S0(long j16, ld0 comment, boolean z16) {
        kotlin.jvm.internal.o.g(comment, "comment");
        ContentValues contentValuesConvertTo = comment.convertTo();
        contentValuesConvertTo.remove("rowid");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z17 = this.f119951d.e("FinderAction", contentValuesConvertTo, "localCommentId=?", new String[]{sb6.toString()}) > 0;
        ht4.e0 e0Var = kd0.L;
        int i16 = kd0.Q;
        if (z16) {
            O0(comment.field_feedId, comment.y0(), comment.field_localCommentId, i16, comment);
        }
        return z17;
    }

    public final List x0(long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str = this.f119952e + " WHERE actionType = 1 and feedId = " + j16 + " ORDER BY postTime DESC";
        Cursor cursorA = this.f119951d.a(str, null, 2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionStorage", "getAllUnsentCommentsByFeedId " + j16 + ' ' + str, null);
        LinkedList linkedList = new LinkedList();
        try {
            if (cursorA.moveToFirst()) {
                do {
                    ld0 ld0Var = new ld0();
                    ld0Var.convertFrom(cursorA);
                    linkedList.add(ld0Var);
                } while (cursorA.moveToNext());
            }
            ai5.b.a(cursorA, null);
            return linkedList;
        } finally {
        }
    }
}

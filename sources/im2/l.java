package im2;

import android.database.Cursor;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.al2;
import wq4.e30;
import wq4.z20;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f270995d = new l();

    /* renamed from: a, reason: collision with root package name */
    public final pj0.o f270996a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_post_quene"));

    /* renamed from: b, reason: collision with root package name */
    public final Map f270997b = Collections.synchronizedMap(new HashMap());

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f270998c = new g(this);

    public final ld0 a(long j16, String feedUsername, long j17, String objectNonceId, String str, String replyUsername, String replyNickname, Long l16, String str2, String username, String nickname, int i16, boolean z16, FinderCommentInfo finderCommentInfo, al2 al2Var, int i17, List mentionList, LinkedList linkedList, int i18, z20 z20Var, String udfKv, di5.r rVar, com.tencent.mm.protobuf.g gVar, int i19) throws IOException {
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(replyUsername, "replyUsername");
        kotlin.jvm.internal.o.g(replyNickname, "replyNickname");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(mentionList, "mentionList");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        ld0 ld0VarC = dl2.l.f214847a.c(j17, objectNonceId, username, feedUsername, l16, str2, replyUsername, replyNickname, str, nickname, i16, j16, z16, finderCommentInfo, al2Var, i17, mentionList, linkedList, i18, z20Var);
        ld0VarC.f119982x0 = udfKv;
        if (i18 == 2) {
            f(ld0VarC, gVar, i19, rVar);
            return ld0VarC;
        }
        ((w6) bv4.n0.c(w6.class)).qc().G0(ld0VarC);
        d(new e(ld0VarC, gVar, i19, rVar));
        return ld0VarC;
    }

    public final void c(ld0 ld0Var, String str) {
        m2.j("Finder.FinderActionManager", "onPostCommentContentFailed " + str + ' ' + ld0Var.field_localCommentId, null);
        ld0Var.field_state = -1;
        ld0Var.field_failedFlag = 3;
        ((w6) bv4.n0.c(w6.class)).qc().S0(ld0Var.field_localCommentId, ld0Var, true);
    }

    public final void d(b action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f270996a.b(action, new f(this));
    }

    public final void e() {
        ld0 ld0Var;
        com.tencent.mm.plugin.finder.storage.l lVarQc = ((w6) bv4.n0.c(w6.class)).qc();
        lVarQc.getClass();
        ah0.c cVar = new ah0.c("getRecentAction");
        String str = lVarQc.f119952e + " WHERE actionType = 1 and state == 1 ORDER BY postTime DESC limit 1";
        Cursor cursorA = lVarQc.f119951d.a(str, null, 2);
        m2.j("Finder.FinderActionStorage", "getRecentAction " + cVar + ' ' + str, null);
        try {
            if (cursorA.moveToFirst()) {
                do {
                    ld0Var = new ld0();
                    ld0Var.convertFrom(cursorA);
                } while (cursorA.moveToNext());
            } else {
                ld0Var = null;
            }
            ai5.b.a(cursorA, null);
            m2.j("Finder.FinderActionStorage", "getRecentAction " + ld0Var, null);
            if (ld0Var != null) {
                d(new b(ld0Var, null, 0, 6, null));
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorA, th6);
                throw th7;
            }
        }
    }

    public final void f(ld0 unsentComment, com.tencent.mm.protobuf.g gVar, int i16, di5.r rVar) throws IOException {
        String string;
        LinkedList list;
        e30 e30Var;
        LinkedList list2;
        e30 e30Var2;
        kotlin.jvm.internal.o.g(unsentComment, "unsentComment");
        z20 z20VarE0 = unsentComment.E0();
        if (z20VarE0 == null || (list2 = z20VarE0.getList(1)) == null || (e30Var2 = (e30) ph5.n0.X(list2)) == null || (string = e30Var2.getString(0)) == null) {
            string = "";
        }
        String str = string;
        j9 j9Var = j9.f96800a;
        com.tencent.mm.vfs.w6.v(j9.f96815p);
        unsentComment.field_state = 3;
        if (!com.tencent.mm.vfs.w6.k(str)) {
            c(unsentComment, "fileExist");
            return;
        }
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        z20 z20VarE02 = unsentComment.E0();
        if (z20VarE02 != null && (list = z20VarE02.getList(1)) != null && (e30Var = (e30) ph5.n0.X(list)) != null) {
            e30Var.set(2, Integer.valueOf(optionsJ0.outWidth));
            e30Var.set(3, Integer.valueOf(optionsJ0.outHeight));
            LinkedList linkedListV0 = unsentComment.V0();
            if (linkedListV0 != null) {
                linkedListV0.clear();
            }
            LinkedList linkedListV02 = unsentComment.V0();
            if (linkedListV02 != null) {
                e30 e30Var3 = new e30();
                e30Var3.set(2, Integer.valueOf(e30Var.getInteger(2)));
                e30Var3.set(3, Integer.valueOf(e30Var.getInteger(3)));
                e30Var3.set(0, e30Var.getString(0));
                e30Var3.set(7, e30Var.getString(0));
                linkedListV02.add(e30Var3);
            }
        }
        ((w6) bv4.n0.c(w6.class)).qc().G0(unsentComment);
        ah0.v.v(new k(this, unsentComment, str, optionsJ0, gVar, i16, rVar));
    }
}

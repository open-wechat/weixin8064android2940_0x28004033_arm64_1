package dl2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import gl.dd;
import gl.r4;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.ey0;
import wq4.ht0;
import wq4.hw3;
import wq4.l61;
import wq4.oc2;
import wq4.p82;
import wq4.r82;
import wq4.t82;
import wq4.u51;
import wq4.v82;
import wq4.x82;
import wq4.z20;

/* loaded from: classes2.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(dd mention, int i16) {
        String str;
        kotlin.jvm.internal.o.g(mention, "mention");
        l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(g(i16));
        if (g(i16) == 1) {
            int i17 = r4.T2;
            str = "WxIdentityMsg";
        } else {
            int i18 = r4.T2;
            str = "FinderIdentityMsg";
        }
        String str2 = "DELETE FROM " + str + " WHERE id=" + mention.field_id;
        boolean zExecSQL = l0VarRd.execSQL(str, str2);
        m2.j("Finder.FinderMentionLogic", "updateMentionExtFlag sql:" + str2 + ", flag:" + mention.field_extFlag + " succ:" + zExecSQL, null);
        return zExecSQL;
    }

    public final List b(long j16, int i16, int[] iArr, int i17, String finderUsername, int i18) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        LinkedList linkedList;
        int[] types = iArr;
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        int i19 = 0;
        q12.b bVarT = k12.a.T(k12.b.f285577e, finderUsername, false, 2, null);
        int integer = bVarT != null ? bVarT.D0().getInteger(34) : 0;
        l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(g(i17));
        int iR = j1.u().d().r(y2.USERINFO_FINDER_USER_AUTO_INCREMENT_ID_INT_SYNC, 0);
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.K0().p()).intValue() != -1) {
            integer = ((Number) a20Var.K0().p()).intValue();
        }
        if (integer == 1 || i18 == 1) {
            str = " AND businessType = " + i18;
        } else {
            str = "";
        }
        if (types.length == 0) {
            str2 = e(i17) + " WHERE " + f(i17, finderUsername) + "id < " + j16 + "  AND flag = 0  AND userVersion = " + iR + str + " ORDER BY createTime DESC,id DESC LIMIT " + i16;
        } else {
            int length = types.length;
            String str3 = "(";
            int i26 = 0;
            while (i19 < length) {
                int i27 = types[i19];
                int i28 = i26 + 1;
                if (i26 > 0) {
                    str3 = str3 + ',';
                }
                str3 = str3 + i27;
                i19++;
                types = iArr;
                i26 = i28;
            }
            str2 = e(i17) + " WHERE " + f(i17, finderUsername) + " id < " + j16 + "  AND flag = 0  AND type IN " + (str3 + ')') + " AND userVersion = " + iR + str + " ORDER BY createTime DESC,id DESC LIMIT " + i16;
        }
        m2.j("Finder.FinderMentionLogic", "get mention sql " + str2, null);
        Cursor cursorRawQuery = l0VarRd.rawQuery(str2, new String[0]);
        try {
            if (cursorRawQuery != null) {
                linkedList = new LinkedList();
                while (cursorRawQuery.moveToNext()) {
                    try {
                        ht4.f0 f0Var = (ht4.f0) dd.class.newInstance();
                        f0Var.convertFrom(cursorRawQuery);
                        linkedList.add(f0Var);
                    } finally {
                    }
                }
                ai5.b.a(cursorRawQuery, null);
            } else {
                linkedList = new LinkedList();
            }
            ai5.b.a(cursorRawQuery, null);
            return linkedList;
        } finally {
        }
    }

    public final dd d(long j16, int i16, int i17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("Finder.FinderMentionLogic", "getMention by id " + j16 + " mentionCreateTime " + i16, null);
        Cursor cursorRawQuery = ((w6) n0.c(w6.class)).Rd(g(i17)).rawQuery(e(i17) + " WHERE id = " + j16 + " AND createTime = " + i16, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToNext()) {
                    dd ddVar = new dd();
                    ddVar.convertFrom(cursorRawQuery);
                    ai5.b.a(cursorRawQuery, null);
                    return ddVar;
                }
                ai5.b.a(cursorRawQuery, null);
            } finally {
            }
        }
        return null;
    }

    public final String e(int i16) {
        String str;
        if (g(i16) == 1) {
            int i17 = r4.T2;
            str = "WxIdentityMsg";
        } else {
            int i18 = r4.T2;
            str = "FinderIdentityMsg";
        }
        return "SELECT rowid, * FROM ".concat(str);
    }

    public final String f(int i16, String str) {
        if (i16 != 1) {
            return " ";
        }
        if (!kotlin.jvm.internal.o.b(str, k12.b.f285577e.m0()) && !x8.K0(str)) {
            return " finderUserName='" + str + "' AND ";
        }
        if (x8.K0(str)) {
            return " ";
        }
        return " (finderUserName='" + str + "' OR finderUserName IS NULL OR finderUserName='') AND ";
    }

    public final int g(int i16) {
        if (i16 != 1) {
            return i16 != 2 ? 0 : 1;
        }
        return 2;
    }

    public final int h(List mentionList, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(mentionList, "mentionList");
        Iterator it = mentionList.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            dd mention = (dd) it.next();
            x xVar = y.f214881a;
            kotlin.jvm.internal.o.g(mention, "mention");
            l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(xVar.g(i16));
            dd ddVarD = xVar.d(mention.field_id, mention.field_createTime, i16);
            if (ddVarD != null) {
                l0VarRd.delete(ddVarD.systemRowid);
                m2.j("Finder.FinderMentionLogic", "insertMention: delete exist data, id=" + mention.field_id + ", createTime=" + mention.field_createTime, null);
            }
            boolean zInsert = l0VarRd.insert(mention);
            StringBuilder sb6 = new StringBuilder("replace mention success ");
            sb6.append(mention.field_id);
            sb6.append(", ");
            sb6.append(ddVarD == null ? "null" : Long.valueOf(ddVarD.systemRowid));
            sb6.append(", ");
            sb6.append(zInsert);
            m2.j("Finder.FinderMentionLogic", sb6.toString(), null);
            if (zInsert) {
                i17++;
            }
        }
        m2.j("Finder.FinderMentionLogic", "insert mention insertSucc=" + i17 + ", size=" + mentionList.size() + ", scene=" + i16, null);
        return i17;
    }

    public final void i(String clientMsgId, int i16) {
        String str;
        kotlin.jvm.internal.o.g(clientMsgId, "clientMsgId");
        l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(g(i16));
        int iR = j1.u().d().r(y2.USERINFO_FINDER_USER_AUTO_INCREMENT_ID_INT_SYNC, 0);
        if (g(i16) == 1) {
            int i17 = r4.T2;
            str = "WxIdentityMsg";
        } else {
            int i18 = r4.T2;
            str = "FinderIdentityMsg";
        }
        String str2 = "DELETE FROM " + str + "  WHERE type=10  AND clientMsgId='" + clientMsgId + "'  AND userVersion=" + iR + ' ';
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ");
        sb6.append(str);
        sb6.append("  WHERE type=10  AND clientMsgId='");
        sb6.append(clientMsgId);
        sb6.append("'  AND userVersion=");
        sb6.append(iR);
        sb6.append(' ');
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.j("Finder.FinderMentionLogic", "removePrivateMention, succ " + l0VarRd.execSQL(str, str2) + ",  sql " + str2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final sf2.g j(gl.dd r3) {
        /*
            r2 = this;
            java.lang.String r0 = "mention"
            kotlin.jvm.internal.o.g(r3, r0)
            int r0 = r3.field_type
            r1 = 1
            if (r0 == r1) goto Lb7
            r1 = 2
            if (r0 == r1) goto Lb1
            r1 = 3
            if (r0 == r1) goto Lab
            r1 = 4
            if (r0 == r1) goto La5
            r1 = 5
            if (r0 == r1) goto L9f
            r1 = 7
            if (r0 == r1) goto L99
            r1 = 8
            if (r0 == r1) goto L93
            r1 = 10
            if (r0 == r1) goto L8d
            r1 = 11
            if (r0 == r1) goto L87
            r1 = 15
            if (r0 == r1) goto L81
            r1 = 25
            if (r0 == r1) goto L7b
            r1 = 33
            if (r0 == r1) goto L75
            r1 = 17
            if (r0 == r1) goto L6f
            r1 = 18
            if (r0 == r1) goto L69
            r1 = 35
            if (r0 == r1) goto Lb1
            r1 = 36
            if (r0 == r1) goto Lb1
            r1 = 39
            if (r0 == r1) goto L63
            r1 = 40
            if (r0 == r1) goto L63
            switch(r0) {
                case 28: goto L5d;
                case 29: goto L56;
                case 30: goto L4f;
                default: goto L4c;
            }
        L4c:
            r3 = 0
            goto Lbd
        L4f:
            sf2.b4 r0 = new sf2.b4
            r0.<init>(r3)
            goto Lbc
        L56:
            sf2.z3 r0 = new sf2.z3
            r0.<init>(r3)
            goto Lbc
        L5d:
            sf2.a4 r0 = new sf2.a4
            r0.<init>(r3)
            goto Lbc
        L63:
            sf2.i3 r0 = new sf2.i3
            r0.<init>(r3)
            goto Lbc
        L69:
            sf2.l3 r0 = new sf2.l3
            r0.<init>(r3)
            goto Lbc
        L6f:
            sf2.p3 r0 = new sf2.p3
            r0.<init>(r3)
            goto Lbc
        L75:
            sf2.s3 r0 = new sf2.s3
            r0.<init>(r3)
            goto Lbc
        L7b:
            sf2.u3 r0 = new sf2.u3
            r0.<init>(r3)
            goto Lbc
        L81:
            sf2.k3 r0 = new sf2.k3
            r0.<init>(r3)
            goto Lbc
        L87:
            sf2.o3 r0 = new sf2.o3
            r0.<init>(r3)
            goto Lbc
        L8d:
            sf2.n3 r0 = new sf2.n3
            r0.<init>(r3)
            goto Lbc
        L93:
            sf2.q3 r0 = new sf2.q3
            r0.<init>(r3)
            goto Lbc
        L99:
            sf2.r3 r0 = new sf2.r3
            r0.<init>(r3)
            goto Lbc
        L9f:
            sf2.v3 r0 = new sf2.v3
            r0.<init>(r3)
            goto Lbc
        La5:
            sf2.x3 r0 = new sf2.x3
            r0.<init>(r3)
            goto Lbc
        Lab:
            sf2.j3 r0 = new sf2.j3
            r0.<init>(r3)
            goto Lbc
        Lb1:
            sf2.t3 r0 = new sf2.t3
            r0.<init>(r3)
            goto Lbc
        Lb7:
            sf2.m3 r0 = new sf2.m3
            r0.<init>(r3)
        Lbc:
            r3 = r0
        Lbd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.x.j(gl.dd):sf2.g");
    }

    public final dd k(int i16, p82 mention, String finderUsername) {
        kotlin.jvm.internal.o.g(mention, "mention");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        dd ddVar = new dd();
        ddVar.field_headUrl = mention.getString(0);
        if (mention.getInteger(23) != 0) {
            r82 r82Var = new r82();
            r82Var.set(1, Integer.valueOf(mention.getInteger(23)));
            r82Var.set(0, mention.getList(22));
            ddVar.field_aggregatedContacts = r82Var;
        } else {
            ddVar.field_aggregatedContacts = new r82();
        }
        if (i16 != 1) {
            finderUsername = "";
        }
        ddVar.field_finderUserName = finderUsername;
        ddVar.field_nickname = mention.getString(1);
        ddVar.field_type = mention.getInteger(2);
        ddVar.field_content = mention.getString(3);
        ddVar.field_createTime = mention.getInteger(4);
        ddVar.field_thumbUrl = mention.getString(5);
        ddVar.field_id = mention.getLong(6);
        ddVar.field_objectId = mention.getLong(7);
        ddVar.field_objectNonceId = mention.getString(17);
        ddVar.field_commentId = mention.getLong(8);
        ddVar.field_flag = mention.getInteger(9);
        ddVar.field_refContent = mention.getString(11);
        ddVar.field_extFlag = mention.getInteger(10);
        ddVar.field_notify = (oc2) mention.getCustom(12);
        ddVar.field_mediaType = mention.getInteger(13);
        ddVar.field_description = mention.getString(14);
        ddVar.field_replayUsername = mention.getString(16);
        ddVar.field_replayNickname = mention.getString(15);
        ddVar.field_username = mention.getString(18);
        t82 t82Var = (t82) mention.getCustom(19);
        ddVar.field_contact = t82Var != null ? (FinderContact) t82Var.getCustom(0) : null;
        t82 t82Var2 = (t82) mention.getCustom(20);
        ddVar.field_replyContact = t82Var2 != null ? (FinderContact) t82Var2.getCustom(0) : null;
        ddVar.field_userVersion = j1.u().d().r(y2.USERINFO_FINDER_USER_AUTO_INCREMENT_ID_INT_SYNC, 0);
        ddVar.field_followExpireTime = mention.getInteger(24);
        ddVar.field_clientMsgId = mention.getString(25);
        ddVar.field_followId = mention.getLong(26);
        ddVar.field_objectType = mention.getInteger(27);
        ddVar.field_refVideoObjectId = mention.getLong(28);
        ddVar.field_refVideoObjectNonceId = mention.getString(29);
        hw3 hw3Var = (hw3) mention.getCustom(30);
        ddVar.field_likeId = hw3Var != null ? hw3Var.getLong(1) : 0L;
        t82 t82Var3 = (t82) mention.getCustom(19);
        ddVar.field_fansId = t82Var3 != null ? t82Var3.getLong(2) : 0L;
        ddVar.field_authorContact = (FinderContact) mention.getCustom(31);
        hw3 hw3Var2 = (hw3) mention.getCustom(30);
        ddVar.field_likeType = hw3Var2 != null ? hw3Var2.getInteger(0) : 0;
        ddVar.field_commentMentionedUser = (ht0) mention.getCustom(32);
        t82 t82Var4 = (t82) mention.getCustom(19);
        ddVar.field_relationType = t82Var4 != null ? t82Var4.getInteger(3) : 0;
        ddVar.field_extInfo = (v82) mention.getCustom(33);
        ddVar.field_svrMentionId = mention.getLong(34);
        ddVar.field_followFlag = mention.getInteger(35);
        ddVar.field_likeInfo = (hw3) mention.getCustom(30);
        ddVar.field_thankInfo = (x82) mention.getCustom(38);
        ddVar.field_businessType = mention.getInteger(39);
        ddVar.field_finderIdentity = (l61) mention.getCustom(40);
        ddVar.field_sourceType = mention.getInteger(44);
        ddVar.field_mentionSubtype = mention.getInteger(46);
        ddVar.field_followReason = (ey0) mention.getCustom(41);
        ddVar.field_orderCount = mention.getInteger(47);
        ddVar.field_interactionCount = mention.getInteger(48);
        ddVar.field_memberProviderFinderusername = mention.getString(49);
        ddVar.field_forceUseContent = mention.getInteger(50);
        ddVar.field_svrReportInfo = mention.getString(51);
        ddVar.field_rootCommentId = mention.getLong(45);
        ddVar.field_thankIconType = mention.getInteger(52);
        ddVar.field_help_promotion_info = (u51) mention.getCustom(54);
        ddVar.field_svrMention = mention;
        ddVar.field_isSilentMention = mention.getInteger(56);
        String string = mention.getString(57);
        if (string == null) {
            string = "";
        }
        ddVar.field_silentMentionEntityId = string;
        String string2 = mention.getString(58);
        ddVar.field_aggregateTitle = string2 != null ? string2 : "";
        ddVar.field_commentContentType = mention.getInteger(59);
        ddVar.field_commentContentInfo = (z20) mention.getCustom(60);
        ddVar.field_jumpType = mention.getInteger(61);
        ddVar.field_jumpInfo = (FinderJumpInfo) mention.getCustom(62);
        ddVar.field_reply_comment_id = mention.getLong(63);
        return ddVar;
    }

    public final boolean l(dd mention, int i16) {
        String str;
        kotlin.jvm.internal.o.g(mention, "mention");
        l0 l0VarRd = ((w6) n0.c(w6.class)).Rd(g(i16));
        if (g(i16) == 1) {
            int i17 = r4.T2;
            str = "WxIdentityMsg";
        } else {
            int i18 = r4.T2;
            str = "FinderIdentityMsg";
        }
        String str2 = "UPDATE " + str + " SET extFlag=" + mention.field_extFlag + " WHERE id=" + mention.field_id;
        boolean zExecSQL = l0VarRd.execSQL(str, str2);
        m2.j("Finder.FinderMentionLogic", "updateMentionExtFlag sql:" + str2 + ", success:" + zExecSQL + " flag:" + mention.field_extFlag, null);
        return zExecSQL;
    }
}

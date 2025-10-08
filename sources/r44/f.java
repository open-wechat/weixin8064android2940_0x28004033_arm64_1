package r44;

import com.tencent.mm.sdk.platformtools.x8;
import e64.o0;
import gf5.h80;
import gf5.i80;
import gf5.t90;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a */
    public static final f f341984a = new f();

    /* JADX WARN: Removed duplicated region for block: B:336:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x04f7 A[LOOP:1: B:539:0x04f1->B:541:0x04f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x051e A[LOOP:2: B:543:0x0518->B:545:0x051e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0736  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static b64.f e(r44.f r19, gf5.k90 r20, b64.f r21, int r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1861
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.f.e(r44.f, gf5.k90, b64.f, int, java.lang.Object):b64.f");
    }

    public final t90 a(e64.j0 j0Var) {
        t90 t90Var = new t90();
        String str = j0Var.f219189d;
        if (str == null) {
            str = "";
        }
        t90Var.f244586d = str;
        boolean[] zArr = t90Var.f244590h;
        zArr[1] = true;
        String str2 = j0Var.f219190e;
        if (str2 == null) {
            str2 = "";
        }
        t90Var.f244587e = str2;
        zArr[2] = true;
        String str3 = j0Var.f219191f;
        if (str3 == null) {
            str3 = "";
        }
        t90Var.f244588f = str3;
        zArr[3] = true;
        String str4 = j0Var.f219192g;
        t90Var.f244589g = str4 != null ? str4 : "";
        zArr[4] = true;
        return t90Var;
    }

    public final e64.j0 b(t90 t90Var) {
        e64.j0 j0Var = new e64.j0();
        boolean[] zArr = t90Var.f244590h;
        j0Var.f219189d = zArr[1] ? t90Var.f244586d : "";
        boolean zK0 = x8.K0(zArr[2] ? t90Var.f244587e : "");
        boolean[] zArr2 = t90Var.f244590h;
        j0Var.f219190e = zK0 ? null : zArr2[2] ? t90Var.f244587e : "";
        j0Var.f219191f = zArr2[3] ? t90Var.f244588f : "";
        j0Var.f219192g = zArr2[4] ? t90Var.f244589g : "";
        return j0Var;
    }

    public final o0 c(i80 i80Var) {
        o0 o0Var = new o0();
        o0Var.f219271o = new e64.c0();
        Iterator it = i80Var.f240922m.iterator();
        while (it.hasNext()) {
            t90 t90Var = (t90) it.next();
            kotlin.jvm.internal.o.d(t90Var);
            o0Var.f219266g.add(b(t90Var));
        }
        Iterator it5 = i80Var.f240921i.iterator();
        while (it5.hasNext()) {
            t90 t90Var2 = (t90) it5.next();
            kotlin.jvm.internal.o.d(t90Var2);
            o0Var.f219271o.f219052m.add(b(t90Var2));
        }
        boolean[] zArr = i80Var.f240925p;
        o0Var.f219268i = zArr[9] ? i80Var.f240924o : "";
        o0Var.f219271o.f219047e = zArr[5] ? i80Var.f240920h : "";
        return o0Var;
    }

    public final void d(i80 messageThumbBuilder, o0 o0Var) {
        String str;
        LinkedList<e64.j0> linkedList;
        e64.c0 c0Var;
        LinkedList<e64.j0> linkedList2;
        e64.c0 c0Var2;
        kotlin.jvm.internal.o.g(messageThumbBuilder, "messageThumbBuilder");
        if (o0Var == null || (c0Var2 = o0Var.f219271o) == null || (str = c0Var2.f219047e) == null) {
            str = "";
        }
        messageThumbBuilder.f240920h = str;
        boolean[] zArr = messageThumbBuilder.f240925p;
        zArr[5] = true;
        f fVar = f341984a;
        if (o0Var != null && (c0Var = o0Var.f219271o) != null && (linkedList2 = c0Var.f219052m) != null) {
            for (e64.j0 j0Var : linkedList2) {
                kotlin.jvm.internal.o.d(j0Var);
                messageThumbBuilder.f240921i.add(fVar.a(j0Var));
                zArr[6] = true;
            }
        }
        if (o0Var != null && (linkedList = o0Var.f219266g) != null) {
            for (e64.j0 j0Var2 : linkedList) {
                kotlin.jvm.internal.o.d(j0Var2);
                messageThumbBuilder.f240922m.add(fVar.a(j0Var2));
                zArr[7] = true;
            }
        }
        messageThumbBuilder.f240924o = p64.i.a().m(o0Var);
        zArr[9] = true;
    }

    public final h80 f(b64.d comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        h80 h80Var = new h80();
        h80Var.f240604d = 2;
        boolean[] zArr = h80Var.f240619v;
        zArr[1] = true;
        if (!x8.K0(comment.field_CommentId)) {
            String str = comment.field_CommentId;
            if (str == null) {
                str = "";
            }
            h80Var.f240605e = str;
            zArr[2] = true;
        }
        String str2 = comment.field_TextStatusId;
        if (str2 == null) {
            str2 = "";
        }
        h80Var.f240606f = str2;
        zArr[3] = true;
        h54.o oVar = h54.o.f259209a;
        h80Var.f240607g = comment.field_CreateTime * 1000;
        zArr[4] = true;
        h80Var.f240612o = comment.field_Read == 1;
        zArr[9] = true;
        String str3 = comment.field_TextStatusOwnerUserName;
        if (str3 == null) {
            str3 = "";
        }
        h80Var.f240609i = str3;
        zArr[6] = true;
        String str4 = comment.field_FromUserName;
        if (str4 == null) {
            str4 = "";
        }
        h80Var.f240608h = str4;
        zArr[5] = true;
        if (comment.field_DeleteInMsgList == 1) {
            h80Var.f240615r = 2;
            zArr[12] = true;
        } else if (comment.field_HasBeenDeleted == 0) {
            h80Var.f240615r = 0;
            zArr[12] = true;
        } else {
            h80Var.f240615r = 1;
            zArr[12] = true;
        }
        String str5 = comment.field_RootCommentId;
        if (str5 == null) {
            str5 = "";
        }
        h80Var.f240610m = str5;
        zArr[7] = true;
        String str6 = comment.field_CommentContent;
        if (str6 == null) {
            str6 = "";
        }
        h80Var.f240611n = str6;
        zArr[8] = true;
        i80 i80Var = new i80();
        String str7 = comment.field_thumbUrl;
        if (str7 == null) {
            str7 = "";
        }
        i80Var.f240918f = str7;
        boolean[] zArr2 = i80Var.f240925p;
        zArr2[3] = true;
        i80Var.f240919g = comment.field_Option;
        zArr2[4] = true;
        String str8 = comment.field_Description;
        i80Var.f240923n = str8 != null ? str8 : "";
        zArr2[8] = true;
        o0 o0Var = new o0();
        byte[] bArr = comment.field_TopicInfo;
        if (bArr != null) {
            o0Var.parseFrom(bArr);
        }
        d(i80Var, o0Var);
        h80Var.f240618u = i80Var;
        zArr[15] = true;
        return h80Var;
    }

    public final h80 g(b64.g like, String fallbackCommentId) {
        kotlin.jvm.internal.o.g(like, "like");
        kotlin.jvm.internal.o.g(fallbackCommentId, "fallbackCommentId");
        h80 h80Var = new h80();
        h80Var.f240604d = 1;
        boolean[] zArr = h80Var.f240619v;
        zArr[1] = true;
        String str = like.field_LikeId;
        if (str != null) {
            fallbackCommentId = str;
        }
        h80Var.f240605e = fallbackCommentId;
        zArr[2] = true;
        String str2 = like.field_TextStatusId;
        if (str2 == null) {
            str2 = "";
        }
        h80Var.f240606f = str2;
        zArr[3] = true;
        h54.o oVar = h54.o.f259209a;
        h80Var.f240607g = like.field_CreateTime * 1000;
        zArr[4] = true;
        h80Var.f240612o = like.field_Read == 1;
        zArr[9] = true;
        h80Var.f240608h = like.getUserName();
        zArr[5] = true;
        h80Var.f240614q = like.field_Version;
        zArr[11] = true;
        if (like.field_DeleteInMsgList == 0) {
            h80Var.f240615r = 0;
            zArr[12] = true;
        } else {
            h80Var.f240615r = 2;
            zArr[12] = true;
        }
        String str3 = like.field_DisplayName;
        if (str3 == null) {
            str3 = "";
        }
        h80Var.f240616s = str3;
        zArr[13] = true;
        String str4 = like.field_HeadImgUrl;
        if (str4 == null) {
            str4 = "";
        }
        h80Var.f240617t = str4;
        zArr[14] = true;
        h80Var.f240613p = 1 == like.field_Notify;
        zArr[10] = true;
        i80 i80Var = new i80();
        String str5 = like.field_thumbUrl;
        if (str5 == null) {
            str5 = "";
        }
        i80Var.f240918f = str5;
        boolean[] zArr2 = i80Var.f240925p;
        zArr2[3] = true;
        i80Var.f240919g = like.field_Option;
        zArr2[4] = true;
        String str6 = like.field_Description;
        i80Var.f240923n = str6 != null ? str6 : "";
        zArr2[8] = true;
        o0 o0Var = new o0();
        byte[] bArr = like.field_TopicInfo;
        if (bArr != null) {
            o0Var.parseFrom(bArr);
        }
        d(i80Var, o0Var);
        h80Var.f240618u = i80Var;
        zArr[15] = true;
        return h80Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x01f9  */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.util.LinkedList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final gf5.k90 h(b64.f r23) {
        /*
            Method dump skipped, instructions count: 1502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.f.h(b64.f):gf5.k90");
    }

    public final b64.d i(h80 statusComment) {
        kotlin.jvm.internal.o.g(statusComment, "statusComment");
        b64.d dVar = new b64.d();
        String strB = statusComment.b();
        if (strB == null) {
            strB = "";
        }
        dVar.field_CommentId = strB;
        String strD = statusComment.d();
        if (strD == null) {
            strD = "";
        }
        dVar.field_TextStatusId = strD;
        h54.o oVar = h54.o.f259209a;
        dVar.field_CreateTime = (int) (statusComment.f240607g / 1000);
        if (statusComment.f240612o) {
            dVar.field_Read = 1;
        } else {
            dVar.field_Read = 0;
        }
        dVar.field_FromUserName = statusComment.c();
        boolean[] zArr = statusComment.f240619v;
        dVar.field_TextStatusOwnerUserName = zArr[6] ? statusComment.f240609i : "";
        int i16 = statusComment.f240615r;
        if (i16 == 0) {
            dVar.field_DeleteInMsgList = 0;
        }
        if (i16 == 1) {
            dVar.field_HasBeenDeleted = 1;
        }
        if (i16 == 2) {
            dVar.field_DeleteInMsgList = 1;
        }
        dVar.field_RootCommentId = zArr[7] ? statusComment.f240610m : "";
        dVar.field_CommentContent = zArr[8] ? statusComment.f240611n : "";
        i80 i80Var = zArr[15] ? statusComment.f240618u : new i80();
        kotlin.jvm.internal.o.d(i80Var);
        o0 o0VarC = c(i80Var);
        dVar.field_Option = i80Var.f240919g;
        boolean[] zArr2 = i80Var.f240925p;
        String str = zArr2[3] ? i80Var.f240918f : "";
        if (str == null) {
            str = "";
        }
        dVar.field_thumbUrl = str;
        String str2 = zArr2[8] ? i80Var.f240923n : "";
        dVar.field_Description = str2 != null ? str2 : "";
        dVar.field_TopicInfo = o0VarC.toByteArray();
        statusComment.b();
        statusComment.d();
        statusComment.c();
        boolean z16 = zArr[6];
        return dVar;
    }

    public final b64.g j(h80 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        b64.g gVar = new b64.g();
        String strB = comment.b();
        if (strB == null) {
            strB = "";
        }
        gVar.field_LikeId = strB;
        String strD = comment.d();
        if (strD == null) {
            strD = "";
        }
        gVar.field_TextStatusId = strD;
        h54.o oVar = h54.o.f259209a;
        gVar.field_CreateTime = (int) (comment.f240607g / 1000);
        if (comment.f240612o) {
            gVar.field_Read = 1;
        } else {
            gVar.field_Read = 0;
        }
        String strC = comment.c();
        if (strC == null) {
            strC = "";
        }
        gVar.V = strC;
        if (comment.f240615r == 2) {
            gVar.field_DeleteInMsgList = 1;
        }
        gVar.field_Version = (int) comment.f240614q;
        boolean[] zArr = comment.f240619v;
        String str = zArr[13] ? comment.f240616s : "";
        if (str == null) {
            str = "";
        }
        gVar.field_DisplayName = str;
        String str2 = zArr[14] ? comment.f240617t : "";
        if (str2 == null) {
            str2 = "";
        }
        gVar.field_HeadImgUrl = str2;
        gVar.field_Notify = comment.f240613p ? 1 : 0;
        i80 i80Var = zArr[15] ? comment.f240618u : new i80();
        kotlin.jvm.internal.o.d(i80Var);
        o0 o0VarC = c(i80Var);
        gVar.field_Option = i80Var.f240919g;
        boolean[] zArr2 = i80Var.f240925p;
        String str3 = zArr2[3] ? i80Var.f240918f : "";
        if (str3 == null) {
            str3 = "";
        }
        gVar.field_thumbUrl = str3;
        String str4 = zArr2[8] ? i80Var.f240923n : "";
        gVar.field_Description = str4 != null ? str4 : "";
        gVar.field_TopicInfo = o0VarC.toByteArray();
        comment.b();
        comment.d();
        comment.c();
        return gVar;
    }
}

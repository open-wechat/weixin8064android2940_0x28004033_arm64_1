package t12;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import k12.b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import q12.c;
import q12.f;
import q12.j;
import rg0.j1;
import wk5.i0;
import wq4.nh5;

/* loaded from: classes9.dex */
public final class a {
    public boolean a(f publicInfoModify) {
        Object objM311constructorimpl;
        o.g(publicInfoModify, "publicInfoModify");
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z16 = true;
            if (((nh5) publicInfoModify.d().getCustom(1)) == null) {
                Object objM = j1.u().d().m(y2.USERINFO_FINDER_INIT_KEYBUF2_STRING_SYNC, "");
                o.e(objM, "null cannot be cast to non-null type kotlin.String");
                publicInfoModify.d().set(1, yy0.j1.a(x8.h((String) objM)));
            }
            String string = publicInfoModify.getString(0);
            if (string == null || string.length() == 0) {
                publicInfoModify.set(0, j1.u().d().v(y2.USERINFO_MY_FINDER_USERNAME_STRING_SYNC, ""));
                m2.j("Finder.AccountsUpgradeHandler", "[onUpgrade] cover master_finder_username=" + publicInfoModify.getString(0), null);
            }
            b bVar = b.f285577e;
            String string2 = publicInfoModify.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            c cVar = new c(string2);
            String str = cVar.field_finder_version_username_history;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                String strV = j1.u().d().v(y2.USERINFO_FINDER_FINDER_USERNAME_LIST_STRING_SYNC, "");
                o.f(strV, "getString(...)");
                cVar.field_finder_version_username_history = i0.r(strV, ",", ";", false);
                m2.j("Finder.AccountsUpgradeHandler", "[onUpgrade] cover field_finder_version_username_history=" + cVar.field_finder_version_username_history, null);
            }
            if (cVar.field_messageLikeBuf == null) {
                Object objM2 = j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_LIKE_MSG_LAST_BUF_STRING_SYNC, "");
                o.e(objM2, "null cannot be cast to non-null type kotlin.String");
                cVar.field_messageLikeBuf = (String) objM2;
            }
            if (cVar.field_messageFollowBuf == null) {
                Object objM3 = j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_FOLLOW_MSG_LAST_BUF_STRING_SYNC, "");
                o.e(objM3, "null cannot be cast to non-null type kotlin.String");
                cVar.field_messageFollowBuf = (String) objM3;
            }
            if (cVar.field_messageCommentBuf == null) {
                Object objM4 = j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_COMMENT_MSG_LAST_BUF_STRING_SYNC, "");
                o.e(objM4, "null cannot be cast to non-null type kotlin.String");
                cVar.field_messageCommentBuf = (String) objM4;
            }
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(bVar.P2(cVar, j.f332226e)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m318isSuccessimpl(objM311constructorimpl);
    }
}

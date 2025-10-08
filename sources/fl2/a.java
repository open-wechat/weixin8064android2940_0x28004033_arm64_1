package fl2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.w1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f231309a = new a();

    public final void a(String userName, String textStatusId, boolean z16) {
        o.g(userName, "userName");
        o.g(textStatusId, "textStatusId");
        m2.j("MicroMsg.CommentSdkReporter", "commentErrorReport >> " + userName + ", " + textStatusId + ", " + z16, null);
        HashMap map = new HashMap();
        map.put("is_self_textstatus", Integer.valueOf(o.b(userName, w1.s()) ? 1 : 2));
        map.put("textstatusid", textStatusId);
        map.put("is_textstatus_expired", Integer.valueOf(z16 ? 1 : 2));
        ((kq1.a) ((v) n0.c(v.class))).yc("textstatus_expire_cannot_comment_toast", "view_exp", map, 28809);
    }
}

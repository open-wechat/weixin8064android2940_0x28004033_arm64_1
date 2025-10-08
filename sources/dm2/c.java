package dm2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.a3;
import fm2.i;
import kotlin.jvm.internal.o;
import w90.e;
import x90.x;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f214997a = new c();

    public final i a(FinderCommentInfo level1CommentInfo, long j16) {
        o.g(level1CommentInfo, "level1CommentInfo");
        fm2.c cVar = new fm2.c();
        cVar.field_feedId = j16;
        cVar.field_state = 2;
        cVar.field_actionInfo.set(1, level1CommentInfo);
        cVar.field_actionInfo.set(4, 0L);
        return c(cVar);
    }

    public final i b(FinderCommentInfo level2CommentInfo, long j16, long j17) {
        o.g(level2CommentInfo, "level2CommentInfo");
        fm2.c cVar = new fm2.c();
        cVar.field_feedId = j16;
        cVar.field_state = 2;
        cVar.field_actionInfo.set(1, level2CommentInfo);
        cVar.field_actionInfo.set(4, Long.valueOf(j17));
        return c(cVar);
    }

    public final i c(fm2.c local) {
        o.g(local, "local");
        i iVar = new i(local);
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        String strJ = iVar.f231789d.j();
        ((e) xVar).getClass();
        a0.i(context, strJ);
        return iVar;
    }
}

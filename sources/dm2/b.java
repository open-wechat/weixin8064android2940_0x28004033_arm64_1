package dm2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.a3;
import fm2.d;
import kotlin.jvm.internal.o;
import w90.e;
import x90.x;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f214996a = new b();

    public final d a(FinderCommentInfo level1CommentInfo, long j16) {
        o.g(level1CommentInfo, "level1CommentInfo");
        fm2.a aVar = new fm2.a();
        aVar.field_feedId = j16;
        aVar.field_state = 2;
        aVar.field_actionInfo.set(1, level1CommentInfo);
        aVar.field_actionInfo.set(4, 0L);
        return c(aVar);
    }

    public final d b(FinderCommentInfo level2CommentInfo, long j16, long j17) {
        o.g(level2CommentInfo, "level2CommentInfo");
        fm2.a aVar = new fm2.a();
        aVar.field_feedId = j16;
        aVar.field_state = 2;
        aVar.field_actionInfo.set(1, level2CommentInfo);
        aVar.field_actionInfo.set(4, Long.valueOf(j17));
        return c(aVar);
    }

    public final d c(fm2.a local) {
        o.g(local, "local");
        d dVar = new d(local);
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        String strJ = dVar.f231773d.j();
        ((e) xVar).getClass();
        a0.i(context, strJ);
        return dVar;
    }
}

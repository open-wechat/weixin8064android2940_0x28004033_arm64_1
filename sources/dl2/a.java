package dl2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import pp2.xa;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class a implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f214801d;

    public a(Context context) {
        this.f214801d = context;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        Context context = this.f214801d;
        if (integer == 0) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.nfi);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            return;
        }
        int i17 = c4.f198366n;
        b4 b4Var2 = new b4(context);
        b4Var2.d(R.string.nfh);
        b4Var2.b(R.raw.icons_filled_info);
        b4Var2.c();
        m2.j("Finder.FinderCommentLogic", "anchorModifyFeedComment finder_feed_public_comment_no_ok " + ret.getInteger(1), null);
    }
}

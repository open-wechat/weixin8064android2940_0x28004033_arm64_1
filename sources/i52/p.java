package i52;

import android.content.Context;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import fk2.x1;
import p53.s1;
import p53.z0;
import ph5.c1;

/* loaded from: classes3.dex */
public final class p implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentShareDialogFragment f267101a;

    /* renamed from: b */
    public final /* synthetic */ String f267102b;

    /* renamed from: c */
    public final /* synthetic */ Context f267103c;

    /* renamed from: d */
    public final /* synthetic */ String f267104d;

    public p(FinderCommentShareDialogFragment finderCommentShareDialogFragment, String str, Context context, String str2) {
        this.f267101a = finderCommentShareDialogFragment;
        this.f267102b = str;
        this.f267103c = context;
        this.f267104d = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        x1 x1Var = x1.f230685a;
        String str2 = this.f267102b;
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267101a;
        if (!z16) {
            x1.g(x1Var, this.f267103c, "share_comment", false, c1.j(new oh5.l("result", 1), new oh5.l("share_to_username", str2), new oh5.l("share_dst_scene", 2)), 4, null);
            finderCommentShareDialogFragment.dismiss();
            return;
        }
        finderCommentShareDialogFragment.dismiss();
        lq4.a aVar = lq4.b.f299301a;
        kotlin.jvm.internal.o.d(str2);
        aVar.a(str2, str, 0);
        z0 z0VarA = s1.a();
        Context context = this.f267103c;
        String str3 = this.f267102b;
        String str4 = this.f267104d;
        int i17 = FinderCommentShareDialogFragment.f104287n;
        ((u5) z0VarA).Ca(context, str3, str4, 0, "", "", null, null, finderCommentShareDialogFragment.S());
        com.tencent.mm.ui.widget.snackbar.j.b(this.f267103c.getString(R.string.fw6), null, finderCommentShareDialogFragment.getActivity(), null, null);
        x1.g(x1Var, this.f267103c, "share_comment", false, c1.j(new oh5.l("result", 0), new oh5.l("share_to_username", str2), new oh5.l("share_dst_scene", 2)), 4, null);
    }
}

package vi2;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class i3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382280d;

    public i3(PostMainUIC postMainUIC) {
        this.f382280d = postMainUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        PostMainUIC postMainUIC = this.f382280d;
        postMainUIC.getClass();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = dialogInterface instanceof com.tencent.mm.ui.widget.dialog.g0 ? (com.tencent.mm.ui.widget.dialog.g0) dialogInterface : null;
        Button buttonG = g0Var != null ? g0Var.g(i16) : null;
        postMainUIC.I3(postMainUIC.getString(R.string.eve), true, new u2(postMainUIC));
        postMainUIC.j4(buttonG, "post_save_exit");
        fk2.k2.f230402a.F("andr_Post_Page_Draft", null);
    }
}

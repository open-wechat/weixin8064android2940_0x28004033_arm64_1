package vi2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import gf5.yk;

/* loaded from: classes2.dex */
public final class a4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382183d;

    public a4(PostMainUIC postMainUIC) {
        this.f382183d = postMainUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        yk ykVar = yk.FinderModifyFeedRetExit;
        PostMainUIC postMainUIC = this.f382183d;
        PostMainUIC.C3(postMainUIC, ykVar);
        postMainUIC.getActivity().finish();
    }
}

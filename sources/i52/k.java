package i52;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import dz0.d2;
import dz0.pa;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentShareDialogFragment f267079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f267080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderCommentShareDialogFragment finderCommentShareDialogFragment, View view) {
        super(1);
        this.f267079d = finderCommentShareDialogFragment;
        this.f267080e = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        Bitmap bitmapW;
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        View container = this.f267080e;
        kotlin.jvm.internal.o.f(container, "$container");
        int i16 = FinderCommentShareDialogFragment.f104287n;
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267079d;
        Context context = finderCommentShareDialogFragment.getContext();
        if (context != null && (bitmapW = com.tencent.mm.sdk.platformtools.x.W(container)) != null) {
            String strKa = ((d2) ((pa) bv4.n0.c(pa.class))).Ka();
            com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, strKa, true);
            p pVar = new p(finderCommentShareDialogFragment, username, context, strKa);
            ey4.a aVar = new ey4.a();
            aVar.s(strKa);
            ds2.t tVar = new ds2.t();
            tVar.f215825a = pVar;
            ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(context, aVar, username, tVar);
        }
        return oh5.f0.f319900a;
    }
}

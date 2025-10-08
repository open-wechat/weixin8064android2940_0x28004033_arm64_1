package rm1;

import android.view.View;
import xp4.l3;

/* loaded from: classes4.dex */
public final class g extends com.tencent.mm.pluginsdk.ui.span.y {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f347001e;

    public g(View.OnClickListener onClickListener) {
        this.f347001e = onClickListener;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.y
    public void a(View view, l3 l3Var) {
        this.f347001e.onClick(view);
    }
}

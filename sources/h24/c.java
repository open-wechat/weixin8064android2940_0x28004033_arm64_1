package h24;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import v14.w;

/* loaded from: classes4.dex */
public final class c extends e {

    /* renamed from: d */
    public final ViewGroup f258532d;

    /* renamed from: e */
    public final ImageView f258533e;

    /* renamed from: f */
    public final /* synthetic */ f f258534f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, View view) {
        super(fVar, view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f258534f = fVar;
        View viewFindViewById = view.findViewById(R.id.im9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f258532d = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.qb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f258533e = (ImageView) viewFindViewById2;
    }

    @Override // h24.e
    public void h(int i16) {
        f fVar = this.f258534f;
        boolean z16 = fVar.f258547m;
        ImageView imageView = this.f258533e;
        ViewGroup viewGroup = this.f258532d;
        if (z16) {
            viewGroup.setVisibility(8);
            imageView.setVisibility(0);
            return;
        }
        int i17 = fVar.f258548n;
        w.f377876t.j();
        if (i17 > a3.f181960a.getSharedPreferences(a3.e(), 0).getInt("story_respone_count", 20)) {
            viewGroup.setVisibility(0);
            imageView.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            imageView.setVisibility(8);
        }
    }
}

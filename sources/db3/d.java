package db3;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.uic.d3;
import com.tencent.mm.plugin.mv.ui.uic.e3;
import com.tencent.mm.plugin.mv.ui.uic.h3;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class d extends c75.r {

    /* renamed from: h, reason: collision with root package name */
    public static final a f209777h = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public final d3 f209778e;

    /* renamed from: f, reason: collision with root package name */
    public final String f209779f;

    /* renamed from: g, reason: collision with root package name */
    public final int f209780g;

    public d(e3 sizeResolver, d3 actionCallback) {
        int iB;
        kotlin.jvm.internal.o.g(sizeResolver, "sizeResolver");
        kotlin.jvm.internal.o.g(actionCallback, "actionCallback");
        this.f209778e = actionCallback;
        this.f209779f = "MicroMsg.MusicMVVideoItemConverter";
        h3 h3Var = (h3) sizeResolver;
        int iB2 = h3Var.f142343a;
        if (iB2 == 0) {
            iB2 = is4.a.B(h3Var.f142344b.getActivity());
            iB = is4.a.b(a3.f181960a, 70);
        } else {
            iB = is4.a.b(a3.f181960a, 70);
        }
        this.f209780g = iB2 - (iB * 2);
    }

    @Override // c75.r
    public int e() {
        return R.layout.c5c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r9, c75.c r10, int r11, int r12, boolean r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: db3.d.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.k1n);
        linearLayout.getLayoutParams().width = this.f209780g;
        linearLayout.getLayoutParams().height = -1;
    }
}

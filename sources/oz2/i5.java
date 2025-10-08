package oz2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i5 extends r05.d {
    public final ArrayList A;
    public final oh5.g B;

    /* renamed from: r, reason: collision with root package name */
    public final Context f323334r;

    /* renamed from: s, reason: collision with root package name */
    public final String f323335s;

    /* renamed from: t, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f323336t;

    /* renamed from: u, reason: collision with root package name */
    public final SpannableStringBuilder f323337u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f323338v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f323339w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f323340x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f323341y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f323342z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(Context uiContext, String labelId) {
        super(uiContext);
        kotlin.jvm.internal.o.g(uiContext, "uiContext");
        kotlin.jvm.internal.o.g(labelId, "labelId");
        this.f323334r = uiContext;
        this.f323335s = labelId;
        this.f323336t = kotlinx.coroutines.y0.b();
        this.f323337u = new SpannableStringBuilder("");
        this.f323338v = oh5.h.a(new g5(this));
        this.f323339w = oh5.h.a(new f5(this));
        this.f323340x = oh5.h.a(new h5(this));
        this.f323341y = oh5.h.a(new e5(this));
        this.f323342z = oh5.h.a(z4.f323493d);
        this.A = new ArrayList();
        this.B = oh5.h.a(new y4(this));
    }

    @Override // r05.d
    public void B() {
        super.B();
        kotlinx.coroutines.y0.e(this.f323336t, null, 1, null);
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.csa, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        View viewFindViewById;
        super.z();
        View view = this.f341335i;
        if (view != null && (viewFindViewById = view.findViewById(R.id.f40426bz2)) != null) {
            viewFindViewById.setOnClickListener(new a5(this));
        }
        oh5.g gVar = this.f323338v;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar).getValue();
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager((WxLinearLayoutManager) ((oh5.n) this.f323341y).getValue());
        }
        WxRecyclerView wxRecyclerView2 = (WxRecyclerView) ((oh5.n) gVar).getValue();
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter((x4) ((oh5.n) this.B).getValue());
        }
        WxRecyclerView wxRecyclerView3 = (WxRecyclerView) ((oh5.n) gVar).getValue();
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.N(new b5(this));
        }
        TextView textView = (TextView) ((oh5.n) this.f323340x).getValue();
        if (textView != null) {
            textView.setText(this.f323337u);
        }
        kotlinx.coroutines.l.d(this.f323336t, kotlinx.coroutines.p1.f293216c, null, new d5(this, null), 2, null);
    }
}

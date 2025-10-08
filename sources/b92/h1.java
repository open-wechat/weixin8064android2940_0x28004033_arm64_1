package b92;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.ktv.view.AttachLinearLayout;
import md2.k4;

/* loaded from: classes14.dex */
public final class h1 extends a {

    /* renamed from: c, reason: collision with root package name */
    public final p82.e f13286c;

    /* renamed from: d, reason: collision with root package name */
    public final wa2.m0 f13287d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f13288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Context context, ViewGroup root, p82.e contentService, wa2.m0 pluginAbility) {
        super(context, root);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(contentService, "contentService");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13286c = contentService;
        this.f13287d = pluginAbility;
        this.f13288e = (TextView) this.f13216b.findViewById(R.id.f42639s01);
    }

    @Override // b92.a
    public int a() {
        return R.layout.drg;
    }

    @Override // b92.a
    public void c(ae2.a0 singState) {
        kotlin.jvm.internal.o.g(singState, "singState");
        wa2.m0 m0Var = this.f13287d;
        boolean z16 = false;
        int i16 = m0Var.K() == wa2.n0.f390170d ? 0 : 4;
        TextView textView = this.f13288e;
        textView.setVisibility(i16);
        ei0.v0 v0VarH = m0Var.h();
        if (v0VarH != null && v0VarH.V()) {
            z16 = true;
        }
        Context context = this.f13215a;
        textView.setText((z16 || k4.f304092a.B1()) ? context.getResources().getString(R.string.dko) : context.getResources().getString(R.string.dkp));
        textView.setOnClickListener(new d1(this));
        this.f13286c.b(new e1(this));
        wa2.n0 n0VarK = m0Var.K();
        wa2.n0 n0Var = wa2.n0.f390171e;
        View view = this.f13216b;
        if (n0VarK == n0Var) {
            view.setTranslationY(is4.a.b(view.getContext(), 60));
        } else {
            view.setTranslationY(0.0f);
        }
        AttachLinearLayout attachLinearLayout = view instanceof AttachLinearLayout ? (AttachLinearLayout) view : null;
        if (attachLinearLayout == null) {
            return;
        }
        attachLinearLayout.setAttachBlock(new g1(this));
    }
}

package ne2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import s65.x;
import tw4.u7;
import x52.nl;

/* loaded from: classes.dex */
public final class w extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final di5.p f310793h;

    /* renamed from: i, reason: collision with root package name */
    public MMEditText f310794i;

    /* renamed from: m, reason: collision with root package name */
    public String f310795m;

    /* renamed from: n, reason: collision with root package name */
    public long f310796n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f310797o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, y owner, di5.p completeCallback) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(completeCallback, "completeCallback");
        this.f310793h = completeCallback;
        this.f310795m = "";
        this.f111735g.f389042c.b().setGravity(5);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.f50028ot);
        this.f310797o = oh5.h.a(new u(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void a() {
        MMEditText mMEditText = this.f310794i;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText.clearFocus();
        Object systemService = this.f111732d.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        MMEditText mMEditText2 = this.f310794i;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        inputMethodManager.hideSoftInputFromWindow(mMEditText2.getWindowToken(), 0);
        ((z3) ((oh5.n) this.f310797o).getValue()).d();
        super.a();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return d();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        TextView textView = new TextView(this.f111732d);
        textView.setTextSize(0, textView.getContext().getResources().getDimension(R.dimen.f36506cn));
        textView.setBackground(textView.getContext().getResources().getDrawable(R.drawable.a0r));
        int iB = is4.a.b(textView.getContext(), 12);
        int iB2 = is4.a.b(textView.getContext(), 4);
        textView.setPadding(iB, iB2, iB, iB2);
        textView.setEnabled(false);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        textView.setText(textView.getContext().getResources().getString(R.string.f46412v5));
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ano;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.ekq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        Context context = a3.f181960a;
        String str = rk.C1;
        layoutParams.height = x.a(context, 412.0f - 64) + (nk.c(this.f111732d) * 2);
        View viewFindViewById = rootView.findViewById(R.id.d6q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById;
        this.f310794i = mMEditText;
        mMEditText.addTextChangedListener(new s(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
        this.f310793h.invoke(this.f310795m, Long.valueOf(this.f310796n));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        this.f310793h.invoke(this.f310795m, Long.valueOf(this.f310796n));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() throws NumberFormatException {
        long j16;
        MMEditText mMEditText = this.f310794i;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        String string = mMEditText.getText().toString();
        kotlin.jvm.internal.o.g(string, "<this>");
        try {
            j16 = Long.parseLong(string);
        } catch (NumberFormatException unused) {
            j16 = 0;
        }
        Long lValueOf = Long.valueOf(j16);
        Long l16 = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
        long jLongValue = l16 != null ? l16.longValue() : this.f310796n;
        oh5.g gVar = nl.C1;
        if (jLongValue > ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue()) {
            Context context = this.f111732d;
            u7.g(context, context.getResources().getString(R.string.dk9, Integer.valueOf(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue())));
        } else {
            a();
            this.f310793h.invoke(this.f310795m, Long.valueOf(jLongValue));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        ah0.v.T(100L, new v(this));
        ((z3) ((oh5.n) this.f310797o).getValue()).e();
    }
}

package t54;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ NoMeasuredTextView f361662d;

    /* renamed from: e */
    public final /* synthetic */ x f361663e;

    /* renamed from: f */
    public final /* synthetic */ CharSequence f361664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(NoMeasuredTextView noMeasuredTextView, x xVar, CharSequence charSequence) {
        super(0);
        this.f361662d = noMeasuredTextView;
        this.f361663e = xVar;
        this.f361664f = charSequence;
    }

    @Override // di5.a
    public Object invoke() {
        NoMeasuredTextView noMeasuredTextView = this.f361662d;
        Object tag = noMeasuredTextView.getTag(R.id.sow);
        String str = tag instanceof String ? (String) tag : null;
        if (str == null || kotlin.jvm.internal.o.b(str, this.f361663e.f361650a)) {
            noMeasuredTextView.setText(this.f361664f);
        }
        return f0.f319900a;
    }
}

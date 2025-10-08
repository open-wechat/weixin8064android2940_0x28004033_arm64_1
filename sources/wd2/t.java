package wd2;

import android.content.Intent;
import com.tencent.mm.R;
import wq4.av0;
import wq4.rv1;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av0 f391082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x3 f391083e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(av0 av0Var, x3 x3Var) {
        super(0);
        this.f391082d = av0Var;
        this.f391083e = x3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        rv1 rv1Var = (rv1) this.f391082d.getCustom(2);
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_INFO", rv1Var != null ? rv1Var.toByteArray() : null);
        x3 x3Var = this.f391083e;
        x3Var.getActivity().setResult(-1, intent);
        x3Var.getActivity().finish();
        x3Var.getActivity().overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
        return oh5.f0.f319900a;
    }
}

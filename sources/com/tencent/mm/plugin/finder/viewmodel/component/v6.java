package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.MMEditText;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f128068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f128070f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(MMEditText mMEditText, c75.s0 s0Var, FinderBulletUIC finderBulletUIC) {
        super(0);
        this.f128068d = mMEditText;
        this.f128069e = s0Var;
        this.f128070f = finderBulletUIC;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        MMEditText mMEditText = this.f128068d;
        String string = mMEditText.getText().toString();
        w5 w5Var = FinderBulletUIC.B;
        int iB = com.tencent.mm.ui.tools.q3.b(w5.a(w5Var) * 2, string) / 2;
        c75.s0 s0Var = this.f128069e;
        if (iB < 0) {
            Context context = s0Var.f20431e;
            tw4.u7.makeText(context, context.getString(R.string.gu5, Integer.valueOf(w5.a(w5Var))), 0).show();
        } else {
            String string2 = wk5.n0.q0(string).toString();
            if (string2.length() > 0) {
                FinderBulletUIC finderBulletUIC = this.f128070f;
                Object obj = s0Var.f20435i;
                kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                FinderBulletUIC finderBulletUIC2 = this.f128070f;
                FinderBulletUIC.F3(finderBulletUIC, string2, s0Var, baseFinderFeed, 0, finderBulletUIC2.f125477w, 8, null);
                mMEditText.setText((CharSequence) null);
                FinderBulletUIC.L3(finderBulletUIC2, s0Var, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}

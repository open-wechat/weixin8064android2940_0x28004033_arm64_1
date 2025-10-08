package com.tencent.mm.plugin.textstatus.ui;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes10.dex */
public final class hc extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ TextStatusLikeListFragment f164049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(TextStatusLikeListFragment textStatusLikeListFragment) {
        super(3);
        this.f164049d = textStatusLikeListFragment;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        String str;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).longValue();
        kotlin.jvm.internal.o.g(view, "view");
        f64.o oVar = f64.o.f226133a;
        int i16 = TextStatusLikeListFragment.f163706y;
        b64.f fVarE = r44.f0.f341985a.E();
        if (fVarE == null || (str = fVarE.field_StatusID) == null) {
            str = "";
        }
        f64.o.f(oVar, 22L, null, null, 0L, str, 0L, 46, null);
        TextStatusLikeListFragment textStatusLikeListFragment = this.f164049d;
        textStatusLikeListFragment.f163715v = iIntValue;
        o55.r rVar = new o55.r(textStatusLikeListFragment.getContext());
        rVar.L = new gc(textStatusLikeListFragment);
        tw4.t4 t4Var = textStatusLikeListFragment.f163717x;
        int[] iArr = textStatusLikeListFragment.f163712s;
        rVar.g(view, iIntValue, 0L, textStatusLikeListFragment, t4Var, iArr[0], iArr[1]);
        return Boolean.TRUE;
    }
}

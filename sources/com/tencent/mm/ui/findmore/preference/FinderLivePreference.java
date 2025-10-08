package com.tencent.mm.ui.findmore.preference;

import ac.e;
import android.content.Context;
import android.util.AttributeSet;
import bv4.n0;
import c15.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.x7;
import kotlin.Metadata;
import o32.g;
import oh5.f0;
import oh5.n;
import pp2.w8;
import r00.i;
import x52.nl;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/findmore/preference/FinderLivePreference;", "Lcom/tencent/mm/ui/FinderIconViewTipPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLivePreference extends FinderIconViewTipPreference {

    /* renamed from: e3, reason: collision with root package name */
    public final String f195498e3;

    /* renamed from: f3, reason: collision with root package name */
    public boolean f195499f3;

    public FinderLivePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f195498e3 = "FinderLivePreference";
        e1();
    }

    public final void e1() {
        f0 f0Var;
        ((i) ((e) n0.c(e.class))).getClass();
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((g) ((n) nl.f420419c0).getValue()).p()).intValue() == 1;
        this.f195499f3 = z16;
        String str = this.f195498e3;
        if (z16) {
            Context context = this.f186180d;
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null) {
                x7 x7Var = (x7) ((w8) n0.c(w8.class));
                x7Var.fa(mMFragmentActivity, x7Var.sa(new a(this)));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.j(str, "init but getContext=" + context, null);
            }
        }
        m2.j(str, "mRenderAttachCtrlInfo=" + this.f195499f3, null);
    }

    public FinderLivePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f195498e3 = "FinderLivePreference";
        e1();
    }

    public FinderLivePreference(Context context) {
        super(context, null);
        this.f195498e3 = "FinderLivePreference";
        e1();
    }
}

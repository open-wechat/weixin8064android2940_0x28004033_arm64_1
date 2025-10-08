package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.finder.storage.oc0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/FinderImplIconViewTipPreference;", "Lcom/tencent/mm/ui/FinderIconViewTipPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderImplIconViewTipPreference extends FinderIconViewTipPreference {

    /* renamed from: e3, reason: collision with root package name */
    public final String f185130e3;

    /* renamed from: f3, reason: collision with root package name */
    public boolean f185131f3;

    public FinderImplIconViewTipPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185130e3 = "FinderImplIconViewTipPreference";
        e1();
    }

    public final void e1() {
        oh5.f0 f0Var;
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        boolean z16 = oc0.f120146a.z();
        this.f185131f3 = z16;
        String str = this.f185130e3;
        if (z16) {
            Context context = this.f186180d;
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null) {
                com.tencent.mm.plugin.finder.extension.reddot.k9.f99852d.observe(mMFragmentActivity, ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).sa(new e6(this)));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "init but getContext=" + context, null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "mRenderAttachCtrlInfo=" + this.f185131f3, null);
    }

    public FinderImplIconViewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185130e3 = "FinderImplIconViewTipPreference";
        e1();
    }

    public FinderImplIconViewTipPreference(Context context) {
        super(context, null);
        this.f185130e3 = "FinderImplIconViewTipPreference";
        e1();
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewParent;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class x40 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f128252d;

    /* renamed from: e */
    public final /* synthetic */ a50 f128253e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x40(boolean z16, a50 a50Var) {
        super(0);
        this.f128252d = z16;
        this.f128253e = a50Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean z16 = this.f128252d;
        a50 a50Var = this.f128253e;
        if (z16) {
            FinderFullSeekBarLayout finderFullSeekBarLayout = a50Var.f125708t;
            if (finderFullSeekBarLayout != null) {
                xm2.n9.j(finderFullSeekBarLayout, null, false, 3, null);
            }
        } else {
            xm2.o9 o9VarF3 = ((FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class)).F3(a50Var.getContext());
            ViewParent parentView = o9VarF3 != null ? o9VarF3.getParentView() : null;
            if (parentView instanceof FinderVideoLayout) {
                xm2.n9 seekBarLayout = ((FinderVideoLayout) parentView).getSeekBarLayout();
                if (seekBarLayout != null) {
                    xm2.n9.j(seekBarLayout, null, false, 3, null);
                }
            } else if (parentView instanceof HorizontalVideoPreviewLayout) {
                HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = (HorizontalVideoPreviewLayout) parentView;
                horizontalVideoPreviewLayout.s();
                if (horizontalVideoPreviewLayout.getIsPlay()) {
                    horizontalVideoPreviewLayout.performClick();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

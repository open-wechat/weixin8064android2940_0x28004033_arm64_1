package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0016\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCommentTouchLayout;", "Landroid/widget/RelativeLayout;", "Landroid/graphics/Rect;", "getCommentRectOnScreen", "Loh5/l;", "getCommentExtraRectOnScreen", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCommentTouchLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f109494d;

    /* renamed from: e, reason: collision with root package name */
    public Rect f109495e;

    /* renamed from: f, reason: collision with root package name */
    public oh5.l f109496f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f109497g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f109498h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentTouchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109494d = "FinderLiveCommentTouchLayout";
    }

    private final oh5.l getCommentExtraRectOnScreen() {
        vf vfVar;
        ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        k0 k0Var = qb2.nc.f334687d;
        if (k0Var == null || (vfVar = (vf) k0Var.getPlugin(vf.class)) == null || !vfVar.B1().isShown()) {
            return null;
        }
        oh5.l lVar = vfVar.Z;
        if (lVar != null) {
            return lVar;
        }
        int[] iArrS = ah0.v.s(vfVar.B1());
        int i16 = iArrS[0];
        Rect rect = new Rect(i16, iArrS[1], vfVar.B1().getWidth() + i16, iArrS[1] + vfVar.B1().getHeight());
        Rect rect2 = new Rect(rect.left, rect.top - vfVar.C1(), rect.right, rect.top);
        int i17 = rect.left;
        int i18 = rect.bottom;
        oh5.l lVar2 = new oh5.l(rect2, new Rect(i17, i18, rect.right, vfVar.C1() + i18));
        vfVar.Z = lVar2;
        return lVar2;
    }

    private final Rect getCommentRectOnScreen() {
        return ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Mc();
    }

    public final boolean a(float f16, float f17) {
        oh5.l lVar = this.f109496f;
        if (lVar == null) {
            return false;
        }
        int i16 = (int) f16;
        int i17 = (int) f17;
        return ((Rect) lVar.f319907d).contains(i16, i17) || ((Rect) lVar.f319908e).contains(i16, i17);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x018d, code lost:
    
        if (a(r11 != null ? r11.getX() : 0.0f, r11 != null ? r11.getY() : 0.0f) != false) goto L111;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveCommentTouchLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentTouchLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109494d = "FinderLiveCommentTouchLayout";
    }
}

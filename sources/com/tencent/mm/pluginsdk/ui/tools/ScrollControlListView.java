package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001!B\u001d\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0016R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/ScrollControlListView;", "Lcom/tencent/mm/pluginsdk/ui/tools/ChattingListView;", "Lcom/tencent/mm/pluginsdk/ui/tools/q3;", "", "getHasControlMoveDown", "result", "Loh5/f0;", "setHasControlMoveDown", "", "getExtraScrollDistance", "extraScrollDistance", "setExtraScrollDistance", "", "f", "F", "getMFirstY", "()F", "setMFirstY", "(F)V", "mFirstY", "g", "I", "getLastFirstVisiblePos", "()I", "setLastFirstVisiblePos", "(I)V", "lastFirstVisiblePos", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/pluginsdk/ui/tools/y6", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class ScrollControlListView extends ChattingListView implements q3 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f180998i = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f180999e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public float mFirstY;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int lastFirstVisiblePos;

    /* renamed from: h, reason: collision with root package name */
    public int f181002h;

    static {
        new y6(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollControlListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.ChattingListView, android.widget.ListView
    public void addFooterView(View view, Object obj, boolean z16) {
        super.addFooterView(view, obj, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.ChattingListView, android.widget.ListView
    public void addHeaderView(View view, Object obj, boolean z16) {
        super.addHeaderView(view, obj, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    /* renamed from: getExtraScrollDistance, reason: from getter */
    public int getF181002h() {
        return this.f181002h;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    /* renamed from: getHasControlMoveDown, reason: from getter */
    public boolean getF180999e() {
        return this.f180999e;
    }

    public final int getLastFirstVisiblePos() {
        return this.lastFirstVisiblePos;
    }

    public final float getMFirstY() {
        return this.mFirstY;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        if (this.lastFirstVisiblePos > getFirstVisiblePosition()) {
            this.f180999e = true;
        }
        this.lastFirstVisiblePos = getFirstVisiblePosition();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        int action = ev5.getAction();
        if (action == 0) {
            this.mFirstY = ev5.getY();
        } else if (action == 2 && ev5.getY() - this.mFirstY > 0.0f) {
            this.f180999e = true;
        }
        return super.onTouchEvent(ev5);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    public void setExtraScrollDistance(int i16) {
        this.f181002h = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.q3
    public void setHasControlMoveDown(boolean z16) {
        this.f180999e = z16;
    }

    public final void setLastFirstVisiblePos(int i16) {
        this.lastFirstVisiblePos = i16;
    }

    public final void setMFirstY(float f16) {
        this.mFirstY = f16;
    }
}

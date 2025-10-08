package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.x;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0011\u0010\u0013R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/ui/widget/InsectFrameLayout;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "", "", "g", "Ldi5/l;", "getInsectCallback", "()Ldi5/l;", "setInsectCallback", "(Ldi5/l;)V", "insectCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class InsectFrameLayout extends FrameLayout {

    /* renamed from: d */
    public final String f197879d;

    /* renamed from: e */
    public final Rect f197880e;

    /* renamed from: f */
    public final int[] f197881f;

    /* renamed from: g, reason: from kotlin metadata */
    public l insectCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsectFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f197879d = "MicroMsg.InsectLayout";
        this.f197880e = new Rect();
        this.f197881f = new int[2];
    }

    public boolean g(int i16) {
        return false;
    }

    public final l getInsectCallback() {
        return this.insectCallback;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        l lVar;
        Rect rect = this.f197880e;
        getWindowVisibleDisplayFrame(rect);
        int[] iArr = this.f197881f;
        getLocationOnScreen(iArr);
        int i26 = ((i19 - i17) + iArr[1]) - rect.bottom;
        boolean zG = g(i26);
        if (!zG && (lVar = this.insectCallback) != null) {
            o.d(lVar);
            zG = ((Boolean) lVar.invoke(Integer.valueOf(i26))).booleanValue();
        }
        if (!zG && getPaddingBottom() != i26) {
            post(new x(this, i26));
        }
        super.onLayout(z16, i16, i17, i18, i19);
    }

    public final void setInsectCallback(l lVar) {
        this.insectCallback = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InsectFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InsectFrameLayout(Context context) {
        this(context, null);
        o.g(context, "context");
    }
}

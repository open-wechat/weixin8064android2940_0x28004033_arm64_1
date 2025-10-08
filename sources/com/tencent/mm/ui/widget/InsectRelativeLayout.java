package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y45.z;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u000b\u00a2\u0006\u0004\b\u001c\u0010\u001dB\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001c\u0010\u001eR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\b\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "Landroid/widget/RelativeLayout;", "", "g", "Z", "getDiscardKeyboard", "()Z", "setDiscardKeyboard", "(Z)V", "discardKeyboard", "Lkotlin/Function1;", "", "h", "Ldi5/l;", "getInsectCallback", "()Ldi5/l;", "setInsectCallback", "(Ldi5/l;)V", "insectCallback", "i", "getForbidLayout", "setForbidLayout", "forbidLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class InsectRelativeLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f197888d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f197889e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f197890f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean discardKeyboard;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public l insectCallback;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean forbidLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsectRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f197888d = "MicroMsg.InsectLayout";
        this.f197889e = new Rect();
        this.f197890f = new int[2];
    }

    public boolean a(int i16) {
        return false;
    }

    public final boolean getDiscardKeyboard() {
        return this.discardKeyboard;
    }

    public final boolean getForbidLayout() {
        return this.forbidLayout;
    }

    public final l getInsectCallback() {
        return this.insectCallback;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        l lVar;
        m2.j(this.f197888d, "InsectRelativeLayout onLayout " + this.forbidLayout, null);
        if (this.forbidLayout) {
            super.onLayout(z16, i16, i17, i18, i19);
            return;
        }
        Rect rect = this.f197889e;
        getWindowVisibleDisplayFrame(rect);
        int[] iArr = this.f197890f;
        getLocationOnScreen(iArr);
        boolean z17 = true;
        int i26 = ((i19 - i17) + iArr[1]) - rect.bottom;
        boolean zA = a(i26);
        if (!zA && (lVar = this.insectCallback) != null) {
            o.d(lVar);
            zA = ((Boolean) lVar.invoke(Integer.valueOf(i26))).booleanValue();
        }
        boolean z18 = i26 > nk.c(getContext()) * 3;
        if (!zA && (!z18 || !this.discardKeyboard)) {
            z17 = false;
        }
        if (!z17 && i26 >= 0 && getPaddingBottom() != i26) {
            post(new z(this, i26));
        }
        super.onLayout(z16, i16, i17, i18, i19);
    }

    public final void setDiscardKeyboard(boolean z16) {
        this.discardKeyboard = z16;
    }

    public final void setForbidLayout(boolean z16) {
        this.forbidLayout = z16;
    }

    public final void setInsectCallback(l lVar) {
        this.insectCallback = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InsectRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}

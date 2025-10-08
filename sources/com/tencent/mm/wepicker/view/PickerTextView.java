package com.tencent.mm.wepicker.view;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/wepicker/view/PickerTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "g", "I", "getPTextSelectColor", "()I", "setPTextSelectColor", "(I)V", "pTextSelectColor", "h", "getPTextColor", "setPTextColor", "pTextColor", "", "i", "Z", "getPTextSelectMedium", "()Z", "setPTextSelectMedium", "(Z)V", "pTextSelectMedium", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PickerTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int pTextSelectColor;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int pTextColor;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean pTextSelectMedium;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f200967m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PickerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final int getPTextColor() {
        return this.pTextColor;
    }

    public final int getPTextSelectColor() {
        return this.pTextSelectColor;
    }

    public final boolean getPTextSelectMedium() {
        return this.pTextSelectMedium;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r11) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wepicker.view.PickerTextView.onDraw(android.graphics.Canvas):void");
    }

    public final void setPTextColor(int i16) {
        this.pTextColor = i16;
    }

    public final void setPTextSelectColor(int i16) {
        this.pTextSelectColor = i16;
    }

    public final void setPTextSelectMedium(boolean z16) {
        this.pTextSelectMedium = z16;
    }

    public /* synthetic */ PickerTextView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.pTextSelectColor = -16777216;
        this.pTextColor = -16777216;
        this.f200967m = new RectF();
    }
}

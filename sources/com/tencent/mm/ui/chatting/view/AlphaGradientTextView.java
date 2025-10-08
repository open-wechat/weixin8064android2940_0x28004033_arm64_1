package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/ui/chatting/view/AlphaGradientTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AlphaGradientTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public LinearGradient f190259g;

    /* renamed from: h, reason: collision with root package name */
    public final float f190260h;

    /* renamed from: i, reason: collision with root package name */
    public final int f190261i;

    /* renamed from: m, reason: collision with root package name */
    public final int f190262m;

    /* renamed from: n, reason: collision with root package name */
    public int f190263n;

    /* renamed from: o, reason: collision with root package name */
    public final int f190264o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaGradientTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            if (this.f190259g == null || (this.f190263n > 0 && Math.abs(getHeight() - this.f190263n) > this.f190264o)) {
                this.f190259g = new LinearGradient(0.0f, getHeight() * this.f190260h, 0.0f, getHeight(), this.f190262m, this.f190261i, Shader.TileMode.CLAMP);
            }
            this.f190263n = getHeight();
            getPaint().setShader(this.f190259g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaGradientTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f190260h = 0.24f;
        this.f190261i = x3.b.i(getCurrentTextColor(), 112);
        this.f190262m = x3.b.i(getCurrentTextColor(), 255);
        this.f190264o = 4;
    }
}

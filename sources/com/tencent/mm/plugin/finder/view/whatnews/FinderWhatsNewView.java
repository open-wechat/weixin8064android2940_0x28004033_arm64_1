package com.tencent.mm.plugin.finder.view.whatnews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ro2.b;
import ro2.c;
import ro2.e;
import ro2.f;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B%\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u0017\u0010\u001bR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/whatnews/FinderWhatsNewView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getDetachFinish", "()Ldi5/a;", "setDetachFinish", "(Ldi5/a;)V", "detachFinish", "", "e", "Z", "getWithEnterAnim", "()Z", "setWithEnterAnim", "(Z)V", "withEnterAnim", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderWhatsNewView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a detachFinish;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean withEnterAnim;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderWhatsNewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.d(context);
        setId(R.id.g57);
        int i16 = b.f347633a;
        LayoutInflater.from(getContext()).inflate(R.layout.f45158ba3, (ViewGroup) this, true);
        this.detachFinish = c.f347634d;
    }

    public final a getDetachFinish() {
        return this.detachFinish;
    }

    public final boolean getWithEnterAnim() {
        return this.withEnterAnim;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Button button = (Button) findViewById(R.id.dgt);
        int i16 = b.f347633a;
        button.setText(getContext().getResources().getString(R.string.f9z));
        button.setOnClickListener(new e(this));
        post(new f(this));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        requestLayout();
    }

    public final void setDetachFinish(a aVar) {
        o.g(aVar, "<set-?>");
        this.detachFinish = aVar;
    }

    public final void setWithEnterAnim(boolean z16) {
        this.withEnterAnim = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderWhatsNewView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.d(context);
        setId(R.id.g57);
        int i17 = b.f347633a;
        LayoutInflater.from(getContext()).inflate(R.layout.f45158ba3, (ViewGroup) this, true);
        this.detachFinish = c.f347634d;
    }
}

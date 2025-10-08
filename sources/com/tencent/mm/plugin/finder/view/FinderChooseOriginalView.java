package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"B%\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010#\u001a\u00020\u0002\u00a2\u0006\u0004\b!\u0010$J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderChooseOriginalView;", "Landroid/widget/LinearLayout;", "", "original", "Loh5/f0;", "setOriginalFlag", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getTipTv", "()Landroid/widget/TextView;", "setTipTv", "(Landroid/widget/TextView;)V", "tipTv", "e", "I", "getFlag", "()I", "setFlag", "(I)V", "flag", "Lkotlin/Function1;", "f", "Ldi5/l;", "getOnFlagChangedListener", "()Ldi5/l;", "setOnFlagChangedListener", "(Ldi5/l;)V", "onFlagChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderChooseOriginalView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public TextView tipTv;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int flag;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public di5.l onFlagChangedListener;

    public FinderChooseOriginalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flag = 1;
        setOrientation(1);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aew, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kmk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.tipTv = (TextView) viewFindViewById;
        setOnClickListener(new f3(this));
    }

    public final int getFlag() {
        return this.flag;
    }

    public final di5.l getOnFlagChangedListener() {
        return this.onFlagChangedListener;
    }

    public final TextView getTipTv() {
        return this.tipTv;
    }

    public final void setFlag(int i16) {
        this.flag = i16;
    }

    public final void setOnFlagChangedListener(di5.l lVar) {
        this.onFlagChangedListener = lVar;
    }

    public final void setOriginalFlag(int i16) {
        this.flag = i16;
        if (i16 == 1) {
            this.tipTv.setText(R.string.f47845et0);
        } else if (i16 == 2) {
            this.tipTv.setText(R.string.ere);
        } else {
            this.tipTv.setText("");
        }
        di5.l lVar = this.onFlagChangedListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
    }

    public final void setTipTv(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<set-?>");
        this.tipTv = textView;
    }

    public FinderChooseOriginalView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.flag = 1;
        setOrientation(1);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.aew, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kmk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.tipTv = (TextView) viewFindViewById;
        setOnClickListener(new f3(this));
    }
}

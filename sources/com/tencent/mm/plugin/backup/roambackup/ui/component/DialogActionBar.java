package com.tencent.mm.plugin.backup.roambackup.ui.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph1.b1;
import ph1.c1;
import ph1.d1;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0017\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/component/DialogActionBar;", "Landroid/widget/FrameLayout;", "", "resId", "Loh5/f0;", "setCancelButtonText", "Ljava/lang/Runnable;", "cb", "setCancelButtonCallback", "setCancelRadio", "setCancelBack", "setCancelClose", "textId", "setFinishButtonText", "setFinishCallback", "setTitle", "", "txt", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class DialogActionBar extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Runnable f87328d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f87329e;

    /* renamed from: f, reason: collision with root package name */
    public final Button f87330f;

    /* renamed from: g, reason: collision with root package name */
    public final Button f87331g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f87332h;

    /* renamed from: i, reason: collision with root package name */
    public final WeImageView f87333i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f87334m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogActionBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        LayoutInflater.from(context).inflate(R.layout.duq, (ViewGroup) this, true);
        View childAt = getChildAt(0);
        o.e(childAt, "null cannot be cast to non-null type android.widget.RelativeLayout");
        View viewFindViewById = findViewById(R.id.rih);
        o.f(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        this.f87330f = button;
        View viewFindViewById2 = findViewById(R.id.rif);
        o.f(viewFindViewById2, "findViewById(...)");
        Button button2 = (Button) viewFindViewById2;
        this.f87331g = button2;
        View viewFindViewById3 = findViewById(R.id.rig);
        o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        this.f87332h = weImageView;
        View viewFindViewById4 = findViewById(R.id.rii);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87333i = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rij);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87334m = (TextView) viewFindViewById5;
        button.setOnClickListener(new b1(this));
        button2.setOnClickListener(new c1(this));
        weImageView.setOnClickListener(new d1(this));
    }

    public final void a(int i16, Runnable cb6, int i17) {
        o.g(cb6, "cb");
        WeImageView weImageView = this.f87332h;
        weImageView.setVisibility(0);
        weImageView.s(i16, i17);
        this.f87331g.setVisibility(8);
        this.f87328d = cb6;
    }

    public final void setCancelBack(Runnable cb6) {
        o.g(cb6, "cb");
        a(R.drawable.bu7, cb6, R.color.FG_0);
    }

    public final void setCancelButtonCallback(Runnable cb6) {
        o.g(cb6, "cb");
        this.f87332h.setVisibility(8);
        this.f87331g.setVisibility(0);
        this.f87328d = cb6;
    }

    public final void setCancelButtonText(int i16) {
        this.f87331g.setText(getContext().getString(i16));
    }

    public final void setCancelClose(Runnable cb6) {
        o.g(cb6, "cb");
        a(R.drawable.bu9, cb6, R.color.FG_0);
    }

    public final void setCancelRadio(Runnable cb6) {
        o.g(cb6, "cb");
        a(oj.C() ? R.drawable.bdg : R.drawable.bdh, cb6, R.color.a9e);
    }

    public final void setFinishButtonText(int i16) {
        this.f87330f.setText(getContext().getString(i16));
    }

    public final void setFinishCallback(Runnable cb6) {
        o.g(cb6, "cb");
        this.f87333i.setVisibility(8);
        this.f87330f.setVisibility(0);
        this.f87329e = cb6;
    }

    public final void setTitle(int i16) {
        String string = getContext().getString(i16);
        TextView textView = this.f87334m;
        textView.setText(string);
        textView.setVisibility(0);
    }

    public final void setTitle(String txt) {
        o.g(txt, "txt");
        TextView textView = this.f87334m;
        textView.setText(txt);
        textView.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}

package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/ui/EndMaskView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class EndMaskView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f185049d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f185050e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f185051f;

    public EndMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.csj, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.qii);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f185049d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qih);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f185050e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qig);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f185051f = (WeImageView) viewFindViewById3;
        a();
    }

    public final void a() {
        pg pgVarA = qg.a(getContext());
        int iB = is4.a.b(getContext(), 32) * 2;
        int i16 = pgVarA.f196354a;
        int iB2 = (i16 - iB) - (is4.a.b(getContext(), 56) * 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EndMaskView", "changeTipsTvMaxHeight >> " + i16 + ". " + iB2, null);
        this.f185049d.setMaxWidth(iB2);
    }

    public final void b() {
        boolean zC = oj.C();
        WeImageView weImageView = this.f185051f;
        if (zC) {
            weImageView.s(R.raw.icons_filled_cresent, R.color.FG_4);
        } else {
            weImageView.setBackground(is4.a.i(getContext(), R.drawable.ayk));
        }
        weImageView.setVisibility(0);
        this.f185049d.setVisibility(8);
        this.f185050e.setVisibility(8);
    }

    public final void c(String tipsText, String linkText, View.OnClickListener linkClickListener) {
        kotlin.jvm.internal.o.g(tipsText, "tipsText");
        kotlin.jvm.internal.o.g(linkText, "linkText");
        kotlin.jvm.internal.o.g(linkClickListener, "linkClickListener");
        TextView textView = this.f185049d;
        textView.setText(tipsText);
        TextView textView2 = this.f185050e;
        textView2.setText(linkText);
        textView2.setOnClickListener(linkClickListener);
        this.f185051f.setVisibility(8);
        textView.setVisibility(0);
        textView.post(new u3(this));
    }

    public EndMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        LayoutInflater.from(getContext()).inflate(R.layout.csj, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.qii);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f185049d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qih);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f185050e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qig);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f185051f = (WeImageView) viewFindViewById3;
        a();
    }
}

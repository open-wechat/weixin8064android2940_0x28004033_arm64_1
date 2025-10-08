package com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.ad;
import cp0.r6;
import cp0.s6;
import cq0.e;
import gq0.t;
import gq0.u;
import gq0.v;
import gq0.w;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mr0.s;
import qo0.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView;", "Landroid/widget/FrameLayout;", "Lcq0/e;", "callback", "Loh5/f0;", "setTitleClickCallback", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "setTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SetTitleView extends FrameLayout {

    /* renamed from: d */
    public e f65255d;

    /* renamed from: e */
    public final TextView f65256e;

    /* renamed from: f */
    public final ImageView f65257f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SetTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void setTitle(String title) {
        float f16;
        o.g(title, "title");
        this.f65256e.setText(title);
        this.f65257f.setVisibility(title.length() > 0 ? 0 : 8);
        boolean z16 = title.length() > 0;
        if (z16) {
            r6 r6Var = s6.f205032d;
            f16 = 1.0f;
        } else {
            r6 r6Var2 = s6.f205032d;
            f16 = 0.3f;
        }
        a aVar = a.f338324w;
        View viewFindViewWithTag = findViewWithTag(aVar);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewWithTag, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView", "setTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewWithTag.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView", "setTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        findViewWithTag(aVar).setEnabled(z16);
        a aVar2 = a.f338323v;
        View viewFindViewWithTag2 = findViewWithTag(aVar2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewWithTag2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView", "setTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewWithTag2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewFindViewWithTag2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView", "setTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        findViewWithTag(aVar2).setEnabled(z16);
    }

    public final void setTitleClickCallback(e callback) {
        o.g(callback, "callback");
        this.f65255d = callback;
    }

    public /* synthetic */ SetTitleView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetTitleView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ad.b(context).inflate(R.layout.dgd, this);
        View viewFindViewById = findViewById(R.id.qb7);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f65256e = textView;
        View viewFindViewById2 = findViewById(R.id.q7u);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f65257f = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ps);
        s sVar = s.f306316a;
        o.d(viewGroup);
        viewGroup.addView(sVar.a(viewGroup, a.f338323v, R.string.iu, R.drawable.n3, context.getResources().getDimensionPixelSize(R.dimen.dv), new t(this)));
        viewGroup.addView(sVar.a(viewGroup, a.f338324w, R.string.l7, R.drawable.a8e, context.getResources().getDimensionPixelSize(R.dimen.dv), new u(this)));
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = sVar.b(this) + m.a(context).getDimensionPixelSize(R.dimen.ag2);
            viewGroup.setLayoutParams(layoutParams2);
            textView.setOnClickListener(new v(this));
            imageView.setOnClickListener(new w(this));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}

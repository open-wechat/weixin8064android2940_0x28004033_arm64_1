package com.tencent.mm.plugin.story.ui.view;

import ah0.v;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import di5.l;
import i24.m;
import i24.n;
import i24.p;
import i24.q;
import i24.r;
import i24.s;
import i24.t;
import i24.u;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wk5.n0;
import z14.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B!\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryActionView;", "Landroid/widget/RelativeLayout;", "Lz14/a;", FFmpegMetadataRetriever.METADATA_KEY_COMMENT, "Loh5/f0;", "setup", "Lkotlin/Function1;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ldi5/l;", "getOnActionClicked", "()Ldi5/l;", "setOnActionClicked", "(Ldi5/l;)V", "onActionClicked", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "i24/p", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryActionView extends RelativeLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public l onActionClicked;

    /* renamed from: d, reason: collision with root package name */
    public final float f162016d;

    /* renamed from: e, reason: collision with root package name */
    public final float f162017e;

    /* renamed from: f, reason: collision with root package name */
    public final int f162018f;

    /* renamed from: g, reason: collision with root package name */
    public final int f162019g;

    /* renamed from: h, reason: collision with root package name */
    public final int f162020h;

    /* renamed from: i, reason: collision with root package name */
    public final String f162021i;

    /* renamed from: m, reason: collision with root package name */
    public final String f162022m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f162023n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f162024o;

    /* renamed from: p, reason: collision with root package name */
    public final View f162025p;

    /* renamed from: q, reason: collision with root package name */
    public final View f162026q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f162027r;

    /* renamed from: s, reason: collision with root package name */
    public int f162028s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f162029t;

    /* renamed from: u, reason: collision with root package name */
    public float f162030u;

    /* renamed from: v, reason: collision with root package name */
    public int f162031v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f162032w;

    /* renamed from: x, reason: collision with root package name */
    public int f162033x;

    /* renamed from: y, reason: collision with root package name */
    public a f162034y;

    /* renamed from: z, reason: collision with root package name */
    public final p f162035z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryActionView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f162016d = lk.a(context, 17);
        this.f162017e = lk.a(context, 14);
        this.f162018f = Color.parseColor("#FFFFFFFF");
        this.f162019g = Color.parseColor("#7FFFFFFF");
        this.f162020h = 1;
        this.f162021i = "  ";
        this.f162022m = " ";
        this.f162030u = -1.0f;
        this.f162031v = -1;
        View.inflate(context, R.layout.f45534cw0, this);
        View viewFindViewById = findViewById(R.id.njm);
        o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f162023n = textView;
        View viewFindViewById2 = findViewById(R.id.njk);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f162024o = textView2;
        View viewFindViewById3 = findViewById(R.id.nlb);
        o.f(viewFindViewById3, "findViewById(...)");
        StoryCommentBubbleView storyCommentBubbleView = (StoryCommentBubbleView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.njo);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f162025p = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.njn);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f162026q = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.njl);
        o.f(viewFindViewById6, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.nlc);
        o.f(viewFindViewById7, "findViewById(...)");
        v.c((TextView) viewFindViewById7);
        Drawable drawable = context.getResources().getDrawable(R.drawable.b4d);
        drawable.setBounds(0, 0, lk.a(context, 8), lk.a(context, 8));
        this.f162035z = new p(drawable, 1);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = lk.a(context, 48);
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = lk.a(context, 48) + nk.c(context);
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById5.getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = lk.a(context, 48);
        ViewGroup.LayoutParams layoutParams4 = viewFindViewById5.getLayoutParams();
        o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = lk.a(context, 48) + nk.c(context);
        storyCommentBubbleView.setImageDrawable(gk.e(context, R.raw.icons_filled_chats, -1));
        textView.setOnClickListener(new m(this));
        textView2.setOnClickListener(new n(this));
        storyCommentBubbleView.setOnClickListener(new i24.o(this));
    }

    public final void a(TextView textView) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(textView.getCurrentTextColor(), this.f162018f);
        valueAnimatorOfArgb.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfArgb.addUpdateListener(new q(textView));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(textView.getTextSize(), this.f162016d);
        valueAnimatorOfFloat.addUpdateListener(new r(textView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether(valueAnimatorOfArgb, valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void b(TextView textView) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(textView.getCurrentTextColor(), this.f162018f);
        valueAnimatorOfArgb.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfArgb.addUpdateListener(new s(textView));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(textView.getTextSize(), this.f162017e);
        valueAnimatorOfFloat.addUpdateListener(new t(textView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether(valueAnimatorOfArgb, valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void c(TextView textView) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(textView.getCurrentTextColor(), this.f162019g);
        valueAnimatorOfArgb.setEvaluator(new ArgbEvaluator());
        valueAnimatorOfArgb.addUpdateListener(new u(textView));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(textView.getTextSize(), this.f162017e);
        valueAnimatorOfFloat.addUpdateListener(new i24.v(textView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playTogether(valueAnimatorOfArgb, valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void d(boolean z16, TextView textView) {
        CharSequence text = textView.getText();
        if (text == null) {
            text = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        boolean z17 = true;
        if (!z16) {
            p[] pVarArr = (p[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p.class);
            if (pVarArr != null) {
                if (!(pVarArr.length == 0)) {
                    z17 = false;
                }
            }
            if (z17) {
                return;
            }
            spannableStringBuilder.removeSpan(p.class);
            textView.setText(n0.q0(spannableStringBuilder));
            return;
        }
        p[] pVarArr2 = (p[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p.class);
        if (pVarArr2 != null) {
            if (!(pVarArr2.length == 0)) {
                z17 = false;
            }
        }
        if (z17) {
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) this.f162021i);
            String str = this.f162022m;
            spannableStringBuilderAppend.append((CharSequence) str);
            spannableStringBuilder.setSpan(this.f162035z, spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            textView.setText(spannableStringBuilder);
        }
    }

    public final void e(a comment) throws Resources.NotFoundException {
        o.g(comment, "comment");
        if (this.f162027r) {
            LinkedList linkedList = comment.f441062h;
            boolean z16 = linkedList == null || linkedList.isEmpty();
            TextView textView = this.f162024o;
            if (z16) {
                textView.setText(getContext().getResources().getString(R.string.jmr));
                return;
            }
            String string = getContext().getResources().getString(R.string.jmp);
            o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(linkedList.size())}, 1));
            o.f(str, "format(...)");
            textView.setText(str);
        }
    }

    public final l getOnActionClicked() {
        return this.onActionClicked;
    }

    public final void setOnActionClicked(l lVar) {
        this.onActionClicked = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setup(z14.a r28) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.story.ui.view.StoryActionView.setup(z14.a):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryActionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}

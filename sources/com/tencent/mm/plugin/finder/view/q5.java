package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f124818d;

    /* renamed from: e, reason: collision with root package name */
    public Object f124819e;

    /* renamed from: f, reason: collision with root package name */
    public int f124820f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCommentEditText f124821g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CharSequence f124822h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f124823i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(FinderCommentEditText finderCommentEditText, CharSequence charSequence, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f124821g = finderCommentEditText;
        this.f124822h = charSequence;
        this.f124823i = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f124821g, this.f124822h, this.f124823i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124820f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderCommentEditText finderCommentEditText = this.f124821g;
            TextView textView = new TextView(finderCommentEditText.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(finderCommentEditText.getWidth(), finderCommentEditText.getHeight());
            ViewGroup.LayoutParams layoutParams2 = finderCommentEditText.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            layoutParams.topMargin = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
            ViewGroup.LayoutParams layoutParams3 = finderCommentEditText.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            layoutParams.bottomMargin = marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0;
            ViewGroup.LayoutParams layoutParams4 = finderCommentEditText.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            layoutParams.leftMargin = marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams5 = finderCommentEditText.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            layoutParams.rightMargin = marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0;
            textView.setLayoutParams(layoutParams);
            textView.setTextSize(0, finderCommentEditText.getTextSize());
            textView.setText(this.f124822h);
            textView.setGravity(16);
            textView.setPadding(finderCommentEditText.getPaddingLeft(), finderCommentEditText.getPaddingTop(), finderCommentEditText.getPaddingRight(), finderCommentEditText.getPaddingBottom());
            textView.setTextColor(finderCommentEditText.getHintTextColors());
            textView.setAlpha(0.0f);
            ViewGroup viewGroup = this.f124823i;
            viewGroup.addView(textView, viewGroup.indexOfChild(finderCommentEditText) + 1);
            finderCommentEditText.getLocalVisibleRect(new Rect());
            textView.setTranslationX(r4.left);
            textView.setTranslationY(r4.top);
            this.f124818d = textView;
            this.f124819e = viewGroup;
            this.f124820f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            if (!textView.post(new p5(rVar, textView))) {
                viewGroup.removeView(textView);
                rVar.resumeWith(Result.m311constructorimpl(null));
            }
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}

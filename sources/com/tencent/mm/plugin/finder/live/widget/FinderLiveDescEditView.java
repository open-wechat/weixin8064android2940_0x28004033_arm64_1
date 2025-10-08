package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001a\u001a\u00020\n\u00a2\u0006\u0004\b\u0018\u0010\u001bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\b\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView;", "Landroid/widget/LinearLayout;", "", "d", "Z", "getIntecerptKeyBoardEvent", "()Z", "setIntecerptKeyBoardEvent", "(Z)V", "intecerptKeyBoardEvent", "", "e", "I", "getFromScene", "()I", "setFromScene", "(I)V", "fromScene", "isAssistant", "setAssistant", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveDescEditView extends LinearLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f111125o = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean intecerptKeyBoardEvent;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int fromScene;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f111128f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f111129g;

    /* renamed from: h, reason: collision with root package name */
    public final v72.n f111130h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f111131i;

    /* renamed from: m, reason: collision with root package name */
    public String f111132m;

    /* renamed from: n, reason: collision with root package name */
    public String f111133n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveDescEditView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111130h = v72.n.a(LayoutInflater.from(getContext()), this, true);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!k4Var.Z1(context2)) {
            setPadding(getPaddingLeft(), com.tencent.mm.ui.oj.p(getContext()), getPaddingRight(), getPaddingBottom());
        }
        b();
        this.f111132m = "";
        this.f111133n = "";
    }

    public final void a() {
        Object systemService = getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(this.f111130h.f379880d.getWindowToken(), 0);
        setVisibility(8);
    }

    public final void b() {
        v72.n nVar = this.f111130h;
        MMEditText mMEditText = nVar.f379882f;
        mMEditText.setFocusable(true);
        mMEditText.setFocusableInTouchMode(true);
        mMEditText.setCursorVisible(true);
        mMEditText.setRawInputType(1);
        com.tencent.mm.ui.oj.o0(mMEditText.getPaint(), 0.8f);
        mMEditText.addTextChangedListener(new pc(this, mMEditText));
        MMEditText mMEditText2 = nVar.f379880d;
        mMEditText2.setFocusable(true);
        mMEditText2.setFocusableInTouchMode(true);
        mMEditText2.setCursorVisible(true);
        mMEditText2.setRawInputType(1);
        com.tencent.mm.ui.oj.o0(mMEditText2.getPaint(), 0.8f);
        mMEditText2.addTextChangedListener(new qc(this, mMEditText2));
    }

    public final void c(boolean z16, String str, String str2, boolean z17, di5.l lVar, di5.a aVar, boolean z18) {
        String str3;
        this.f111131i = z16;
        this.f111128f = lVar;
        this.f111129g = aVar;
        v72.n nVar = this.f111130h;
        nVar.f379879c.setText(getContext().getResources().getString(z16 ? R.string.nid : R.string.dcc));
        nVar.f379878b.setOnClickListener(new rc(this));
        nVar.f379883g.setOnClickListener(new sc(this));
        if (z16) {
            nVar.f379882f.setVisibility(0);
            View view = nVar.f379881e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView", "show", "(ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView", "show", "(ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nVar.f379882f.requestFocus();
            nVar.f379882f.setHint(md2.j4.f304079a.n());
            nVar.f379880d.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        } else {
            nVar.f379882f.setVisibility(8);
            View view2 = nVar.f379881e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView", "show", "(ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView", "show", "(ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            nVar.f379880d.requestFocus();
            nVar.f379880d.setSingleLine();
            nVar.f379880d.setHint(md2.j4.f304079a.n());
        }
        if (z16) {
            if (str != null) {
                String str4 = str.length() > 0 ? str : null;
                if (str4 != null) {
                    nVar.f379882f.setText(str4);
                    nVar.f379882f.setSelection(str4.length());
                }
            }
            if (str2 != null) {
                str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    nVar.f379880d.setText(str3);
                }
            }
            this.f111132m = str == null ? "" : str;
            this.f111133n = str2 != null ? str2 : "";
        } else {
            if (str != null) {
                str3 = str.length() > 0 ? str : null;
                if (str3 != null) {
                    nVar.f379880d.setText(str3);
                    nVar.f379880d.setSelection(str3.length());
                }
            }
            this.f111133n = str != null ? str : "";
        }
        setVisibility(0);
        MMEditText mMEditText = this.f111131i ? nVar.f379882f : nVar.f379880d;
        kotlin.jvm.internal.o.d(mMEditText);
        uc ucVar = new uc(this, mMEditText);
        if (z18) {
            mMEditText.postDelayed(new tc(ucVar), 300L);
        } else {
            ucVar.invoke();
        }
    }

    public final int getFromScene() {
        return this.fromScene;
    }

    public final boolean getIntecerptKeyBoardEvent() {
        return this.intecerptKeyBoardEvent;
    }

    public final void setAssistant(boolean z16) {
    }

    public final void setFromScene(int i16) {
        this.fromScene = i16;
    }

    public final void setIntecerptKeyBoardEvent(boolean z16) {
        this.intecerptKeyBoardEvent = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveDescEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111130h = v72.n.a(LayoutInflater.from(getContext()), this, true);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!k4Var.Z1(context2)) {
            setPadding(getPaddingLeft(), com.tencent.mm.ui.oj.p(getContext()), getPaddingRight(), getPaddingBottom());
        }
        b();
        this.f111132m = "";
        this.f111133n = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveDescEditView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111130h = v72.n.a(LayoutInflater.from(getContext()), this, true);
        md2.k4 k4Var = md2.k4.f304092a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!k4Var.Z1(context2)) {
            setPadding(getPaddingLeft(), com.tencent.mm.ui.oj.p(getContext()), getPaddingRight(), getPaddingBottom());
        }
        b();
        this.f111132m = "";
        this.f111133n = "";
    }
}

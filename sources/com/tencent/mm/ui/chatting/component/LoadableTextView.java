package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00109\u001a\u000208\u0012\b\u0010;\u001a\u0004\u0018\u00010:\u00a2\u0006\u0004\b<\u0010=B#\b\u0016\u0012\u0006\u00109\u001a\u000208\u0012\b\u0010;\u001a\u0004\u0018\u00010:\u0012\u0006\u0010>\u001a\u00020\u0002\u00a2\u0006\u0004\b<\u0010?J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\u000bJ\"\u0010\u0012\u001a\u00020\u00042\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rR\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00108\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\"\u0010+\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006\u00a2\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00107\u001a\u0002028\u0006\u00a2\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/ui/chatting/component/LoadableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "maxLines", "Loh5/f0;", "setMaxLines", "maxPixels", "setMaxHeight", "", MimeTypes.BASE_TYPE_TEXT, "setOriginText", "", "getOriginText", "Lkotlin/Function2;", "Landroid/view/View;", "Landroid/view/MotionEvent;", "", "callback", "setOnDoubleClickListener", "h", "I", "getExpectWidth", "()I", "setExpectWidth", "(I)V", "expectWidth", "value", "m", "Z", "isLoading", "()Z", "setLoading", "(Z)V", "o", "getDotCounter", "setDotCounter", "dotCounter", "p", "Ljava/lang/String;", "getDotStr", "()Ljava/lang/String;", "setDotStr", "(Ljava/lang/String;)V", "dotStr", "Lcom/tencent/mm/sdk/platformtools/d4;", "q", "Lcom/tencent/mm/sdk/platformtools/d4;", "getUpdateDotCallback", "()Lcom/tencent/mm/sdk/platformtools/d4;", "updateDotCallback", "Lcom/tencent/mm/sdk/platformtools/e4;", "r", "Lcom/tencent/mm/sdk/platformtools/e4;", "getUpdateDotTimer", "()Lcom/tencent/mm/sdk/platformtools/e4;", "updateDotTimer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class LoadableTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public final GestureDetector f186923g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int expectWidth;

    /* renamed from: i, reason: collision with root package name */
    public di5.p f186925i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean isLoading;

    /* renamed from: n, reason: collision with root package name */
    public String f186927n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int dotCounter;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public String dotStr;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final com.tencent.mm.sdk.platformtools.d4 updateDotCallback;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final com.tencent.mm.sdk.platformtools.e4 updateDotTimer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final int getDotCounter() {
        return this.dotCounter;
    }

    public final String getDotStr() {
        return this.dotStr;
    }

    public final int getExpectWidth() {
        return this.expectWidth;
    }

    /* renamed from: getOriginText, reason: from getter */
    public final String getF186927n() {
        return this.f186927n;
    }

    public final com.tencent.mm.sdk.platformtools.d4 getUpdateDotCallback() {
        return this.updateDotCallback;
    }

    public final com.tencent.mm.sdk.platformtools.e4 getUpdateDotTimer() {
        return this.updateDotTimer;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.expectWidth;
        if (i18 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i18, 1073741824), i17);
        } else {
            super.onMeasure(i16, i17);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f186923g;
        kotlin.jvm.internal.o.d(motionEvent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/LoadableTextView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/chatting/component/LoadableTextView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (zOnTouchEvent) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setDotCounter(int i16) {
        this.dotCounter = i16;
    }

    public final void setDotStr(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.dotStr = str;
    }

    public final void setExpectWidth(int i16) {
        this.expectWidth = i16;
    }

    public final void setLoading(boolean z16) {
        this.isLoading = z16;
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.updateDotTimer;
        if (z16) {
            e4Var.f182048e = this.updateDotCallback;
            e4Var.c(0L, 500L);
        } else {
            e4Var.d();
            e4Var.f182048e = null;
        }
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int i16) {
        if (i16 != -1) {
            setSingleLine(false);
            setMovementMethod(ScrollingMovementMethod.getInstance());
            setVerticalScrollBarEnabled(true);
            setScrollbarFadingEnabled(true);
        }
        super.setMaxHeight(i16);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i16) {
        super.setMaxLines(i16);
        if (i16 == 1) {
            setMovementMethod(null);
            setVerticalScrollBarEnabled(false);
            setScrollbarFadingEnabled(false);
        } else {
            setMovementMethod(ScrollingMovementMethod.getInstance());
            setVerticalScrollBarEnabled(true);
            setScrollbarFadingEnabled(true);
        }
    }

    public final void setOnDoubleClickListener(di5.p pVar) {
        this.f186925i = pVar;
    }

    public final void setOriginText(CharSequence text) {
        kotlin.jvm.internal.o.g(text, "text");
        String string = text.toString();
        this.f186927n = string;
        setText(string);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (getMaxLines() == 1) {
            if (getText() != null) {
                CharSequence text = getText();
                kotlin.jvm.internal.o.f(text, "getText(...)");
                if (!(text.length() == 0)) {
                    float fMeasureText = getPaint().measureText(getText().toString());
                    if (fMeasureText > getWidth()) {
                        scrollBy(((int) (fMeasureText - getWidth())) - getScrollX(), 0);
                        return;
                    } else {
                        scrollTo(0, getScrollY());
                        return;
                    }
                }
            }
            scrollTo(0, getScrollY());
            return;
        }
        if (getMaxLines() > 1) {
            if (getText() != null) {
                CharSequence text2 = getText();
                kotlin.jvm.internal.o.f(text2, "getText(...)");
                if (!(text2.length() == 0) && getLineCount() > getMaxLines()) {
                    scrollBy(0, ((getLineCount() - getMaxLines()) * getLineHeight()) - getScrollY());
                    return;
                }
            }
            scrollTo(0, 0);
            return;
        }
        if (getMaxLines() == -1 && getMaxHeight() > 0) {
            post(new md(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoadableTextView", "LoadableTextView auto scroll error? maxLines=" + getMaxLines() + " maxHeight=" + getMaxHeight(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadableTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        GestureDetector gestureDetector = new GestureDetector(getContext(), new kd());
        gestureDetector.setOnDoubleTapListener(new ld(this));
        this.f186923g = gestureDetector;
        this.f186927n = "";
        this.dotStr = "";
        nd ndVar = new nd(this);
        this.updateDotCallback = ndVar;
        this.updateDotTimer = new com.tencent.mm.sdk.platformtools.e4(ndVar, true);
        setSingleLine();
    }
}

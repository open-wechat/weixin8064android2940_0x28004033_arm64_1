package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.InsectFrameLayout;
import di5.l;
import hj3.g1;
import hj3.h1;
import hj3.i1;
import hj3.j1;
import hj3.k1;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b \u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001e\u0010\t\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016R\"\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR*\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder;", "Lcom/tencent/mm/ui/widget/InsectFrameLayout;", "", "", "show", "Loh5/f0;", "setShow", "Lkotlin/Function1;", "callback", "setOnVisibleChangeCallback", "n", "Z", "getCoverByKeyboard", "()Z", "setCoverByKeyboard", "(Z)V", "coverByKeyboard", "o", "getCloseTouchOutside", "setCloseTouchOutside", "closeTouchOutside", "value", "p", "getOutsideTouchable", "setOutsideTouchable", "outsideTouchable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "video-recorder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class EditorPanelHolder extends InsectFrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public View f146767h;

    /* renamed from: i, reason: collision with root package name */
    public l f146768i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f146769m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean coverByKeyboard;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean closeTouchOutside;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public boolean outsideTouchable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorPanelHolder(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.closeTouchOutside = true;
        setOnClickListener(new g1(this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public static void k(EditorPanelHolder editorPanelHolder, View view, ViewGroup.LayoutParams layoutParams, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            layoutParams = null;
        }
        editorPanelHolder.getClass();
        o.g(view, "view");
        editorPanelHolder.f146767h = view;
        FrameLayout.LayoutParams layoutParams2 = layoutParams != null ? new FrameLayout.LayoutParams(layoutParams) : view.getLayoutParams() != null ? new FrameLayout.LayoutParams(view.getLayoutParams()) : new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        editorPanelHolder.addView(view, layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        KeyEvent.DispatcherState keyDispatcherState;
        o.g(event, "event");
        if (event.getKeyCode() == 4 && getKeyDispatcherState() != null) {
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(event, this);
                }
                return true;
            }
            if (event.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(event) || event.isCanceled()) {
                return super.dispatchKeyEvent(event);
            }
            setShow(false);
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // com.tencent.mm.ui.widget.InsectFrameLayout
    public boolean g(int i16) {
        View view;
        if ((!this.coverByKeyboard || (i16 <= 200 && i16 >= 0)) && (view = this.f146767h) != null && view.getPaddingBottom() != i16) {
            view.post(new h1(view, i16));
        }
        return true;
    }

    public final boolean getCloseTouchOutside() {
        return this.closeTouchOutside;
    }

    public final boolean getCoverByKeyboard() {
        return this.coverByKeyboard;
    }

    public final boolean getOutsideTouchable() {
        return this.outsideTouchable;
    }

    public boolean h() {
        return getVisibility() == 0 && !this.f146769m;
    }

    public final void setCloseTouchOutside(boolean z16) {
        this.closeTouchOutside = z16;
    }

    public final void setCoverByKeyboard(boolean z16) {
        this.coverByKeyboard = z16;
    }

    public void setOnVisibleChangeCallback(l lVar) {
        this.f146768i = lVar;
    }

    public final void setOutsideTouchable(boolean z16) {
        this.outsideTouchable = z16;
        if (!z16) {
            setOnClickListener(new i1(this));
        } else {
            setOnClickListener(null);
            setClickable(false);
        }
    }

    public void setShow(boolean z16) {
        if (!z16) {
            this.f146769m = true;
            l lVar = this.f146768i;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            View view = this.f146767h;
            if (view != null) {
                view.animate().cancel();
                view.animate().translationY(view.getHeight()).withEndAction(new k1(this)).start();
                return;
            }
            return;
        }
        setVisibility(0);
        l lVar2 = this.f146768i;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.TRUE);
        }
        View view2 = this.f146767h;
        if (view2 != null) {
            view2.animate().cancel();
            if (view2.getHeight() != 0) {
                view2.animate().translationY(0.0f).start();
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder", "setShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder", "setShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.post(new j1(view2));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorPanelHolder(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorPanelHolder(Context context) {
        this(context, null);
        o.g(context, "context");
    }
}

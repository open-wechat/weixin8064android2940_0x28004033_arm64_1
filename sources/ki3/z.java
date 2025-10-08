package ki3;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorFrameView;
import com.tencent.mm.plugin.recordvideo.ui.editor.item.EditorItemContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class z implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final EditorItemContainer f290329d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290330e;

    /* renamed from: f, reason: collision with root package name */
    public kj3.b0 f290331f;

    /* renamed from: g, reason: collision with root package name */
    public kj3.c0 f290332g;

    public z(EditorItemContainer view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290329d = view;
        this.f290330e = status;
        view.setOnTextClick(new u(this));
        view.setOnTipClick(new v(this));
        view.setOnLocationClick(new w(this));
        view.setDeleteStateListener(new x(this));
        view.setItemChangeListener(new y(this));
    }

    public final void a(String text, int i16, int i17) {
        kotlin.jvm.internal.o.g(text, "text");
        EditorItemContainer editorItemContainer = this.f290329d;
        kj3.c0 c0Var = editorItemContainer.tipItemView;
        if (c0Var != null) {
            editorItemContainer.f146882n.removeView(c0Var);
            editorItemContainer.tipItemView = null;
        }
        if (wk5.n0.K(text)) {
            return;
        }
        editorItemContainer.tipItemView = new kj3.c0(editorItemContainer.getContext());
        editorItemContainer.f146882n.addView(editorItemContainer.tipItemView, new RelativeLayout.LayoutParams(-2, -2));
        kj3.c0 c0Var2 = editorItemContainer.tipItemView;
        if (c0Var2 != null) {
            c0Var2.j(xh3.n.f423882c, xh3.n.f423885f);
        }
        kj3.c0 c0Var3 = editorItemContainer.tipItemView;
        if (c0Var3 != null) {
            c0Var3.setValidArea(xh3.n.f423883d);
        }
        kj3.c0 c0Var4 = editorItemContainer.tipItemView;
        if (c0Var4 != null) {
            jk3.s.i(c0Var4, editorItemContainer.displayArea, 0.0f, 2, null);
        }
        kj3.c0 c0Var5 = editorItemContainer.tipItemView;
        if (c0Var5 != null) {
            c0Var5.setStateResolve(editorItemContainer.K);
        }
        kj3.c0 c0Var6 = editorItemContainer.tipItemView;
        if (c0Var6 != null) {
            c0Var6.setText(new kj3.a0(text, i16, i17, editorItemContainer.getLocationItemHeight(), new Matrix()));
        }
        kj3.c0 c0Var7 = editorItemContainer.tipItemView;
        if (c0Var7 != null) {
            c0Var7.setOnClickListener(editorItemContainer.G);
        }
    }

    public final float[] b() {
        EditorItemContainer editorItemContainer = this.f290329d;
        return new float[]{editorItemContainer.getLeft(), editorItemContainer.getTop(), editorItemContainer.getRight(), editorItemContainer.getBottom()};
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.f290329d.getAllItemViews().iterator();
        while (it.hasNext()) {
            kj3.a aVarF = ((kj3.n) it.next()).f();
            if (aVarF != null) {
                arrayList.add(aVarF);
            }
        }
        return arrayList;
    }

    public final ArrayList d(Matrix matrix) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.f290329d.getAllItemViews().iterator();
        while (it.hasNext()) {
            lj3.a aVarO = ((kj3.n) it.next()).o(matrix);
            if (aVarO != null) {
                arrayList.add(aVarO);
            }
        }
        return arrayList;
    }

    public final int e() {
        Iterator<T> it = this.f290329d.getAllItemViews().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((kj3.n) it.next()) instanceof kj3.l) {
                i16++;
            }
        }
        return i16;
    }

    public final int f() {
        Iterator<T> it = this.f290329d.getAllItemViews().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((kj3.n) it.next()) instanceof kj3.b0) {
                i16++;
            }
        }
        return i16;
    }

    public final float[] g() {
        xh3.n nVar = xh3.n.f423880a;
        Rect rect = xh3.n.f423883d;
        return new float[]{rect.left, rect.top, rect.right, rect.bottom};
    }

    public final void h(float f16, float f17) {
        EditorItemContainer editorItemContainer = this.f290329d;
        Context context = editorItemContainer.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorFrameView editorFrameView = new EditorFrameView(context);
        editorItemContainer.f146887s = editorFrameView;
        editorFrameView.setPosition(hj3.p0.f262223e);
        EditorFrameView editorFrameView2 = editorItemContainer.f146887s;
        if (editorFrameView2 != null) {
            editorFrameView2.setVisibility(4);
        }
        int i16 = (int) f17;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, i16);
        layoutParams.addRule(10);
        editorItemContainer.addView(editorItemContainer.f146887s, layoutParams);
        Context context2 = editorItemContainer.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        EditorFrameView editorFrameView3 = new EditorFrameView(context2);
        editorItemContainer.f146889u = editorFrameView3;
        editorFrameView3.setPosition(hj3.p0.f262225g);
        EditorFrameView editorFrameView4 = editorItemContainer.f146889u;
        if (editorFrameView4 != null) {
            editorFrameView4.setVisibility(4);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, i16);
        layoutParams2.addRule(12);
        editorItemContainer.addView(editorItemContainer.f146889u, layoutParams2);
        Rect rect = xh3.n.f423882c;
        rect.top = i16;
        rect.bottom = i16 + ((int) f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditorItemContainer", "logStory: initHeightSafeArea safeAreaRect:" + rect, null);
    }

    public final void i(float f16, float f17) {
        EditorItemContainer editorItemContainer = this.f290329d;
        Context context = editorItemContainer.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorFrameView editorFrameView = new EditorFrameView(context);
        editorItemContainer.f146886r = editorFrameView;
        editorFrameView.setPosition(hj3.p0.f262222d);
        EditorFrameView editorFrameView2 = editorItemContainer.f146886r;
        if (editorFrameView2 != null) {
            editorFrameView2.setVisibility(4);
        }
        int i16 = (int) f17;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16, -1);
        layoutParams.addRule(20);
        editorItemContainer.addView(editorItemContainer.f146886r, layoutParams);
        Context context2 = editorItemContainer.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        EditorFrameView editorFrameView3 = new EditorFrameView(context2);
        editorItemContainer.f146888t = editorFrameView3;
        editorFrameView3.setPosition(hj3.p0.f262224f);
        EditorFrameView editorFrameView4 = editorItemContainer.f146888t;
        if (editorFrameView4 != null) {
            editorFrameView4.setVisibility(4);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i16, -1);
        layoutParams2.addRule(21);
        editorItemContainer.addView(editorItemContainer.f146888t, layoutParams2);
        Rect rect = xh3.n.f423882c;
        rect.left = i16;
        rect.right = i16 + ((int) f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditorItemContainer", "logStory: initWidthSafeArea safeAreaRect:" + rect, null);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // ki3.r2
    public void onPause() {
        EditorItemContainer editorItemContainer = this.f290329d;
        ViewGroup viewGroup = editorItemContainer.f146882n;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof kj3.l) {
                ((kj3.l) childAt).pause();
            }
        }
        yi3.h.f437076a.n("KEY_TEXT_WIDGET_CONTENT_STRING", editorItemContainer.getTextContents());
    }

    @Override // ki3.r2
    public void onResume() {
        ViewGroup viewGroup = this.f290329d.f146882n;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof kj3.l) {
                ((kj3.l) childAt).resume();
            }
        }
    }

    @Override // ki3.r2
    public void release() {
        EditorItemContainer editorItemContainer = this.f290329d;
        editorItemContainer.locationView = null;
        editorItemContainer.tipItemView = null;
        editorItemContainer.lyricsView = null;
        editorItemContainer.f146882n.removeAllViews();
    }

    @Override // ki3.r2
    public void reset() {
        EditorItemContainer editorItemContainer = this.f290329d;
        editorItemContainer.locationView = null;
        editorItemContainer.tipItemView = null;
        editorItemContainer.lyricsView = null;
        editorItemContainer.f146882n.removeAllViews();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290329d.setVisibility(i16);
    }
}

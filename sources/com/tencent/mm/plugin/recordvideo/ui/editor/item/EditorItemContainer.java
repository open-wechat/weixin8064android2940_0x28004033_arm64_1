package com.tencent.mm.plugin.recordvideo.ui.editor.item;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorFrameView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import di5.l;
import is4.a;
import j55.g;
import java.util.ArrayList;
import java.util.List;
import jk3.s;
import kj3.b0;
import kj3.c0;
import kj3.i;
import kj3.v;
import kj3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.r95;
import xh3.n;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001NB!\u0012\u0006\u0010G\u001a\u00020F\u0012\b\u0010I\u001a\u0004\u0018\u00010H\u0012\u0006\u0010J\u001a\u00020\u0003\u00a2\u0006\u0004\bK\u0010LB\u001b\b\u0016\u0012\u0006\u0010G\u001a\u00020F\u0012\b\u0010I\u001a\u0004\u0018\u00010H\u00a2\u0006\u0004\bK\u0010MJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0003J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR0\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R2\u0010-\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D\u00a8\u0006O"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/EditorItemContainer;", "Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "Lj55/g;", "", "type", "Loh5/f0;", "setSafeType", "Landroid/view/View$OnClickListener;", "locationClickListener", "setOnLocationClick", "textClickListener", "setOnTextClick", "tipClickListener", "setOnTipClick", "lyricsClickListener", "setOnLyricsClick", "", "Lkj3/n;", "getAllItemViews", "Landroid/view/ViewGroup;", "getItemLayout", "getLocationItemHeight", "", "enable", "setEnableTouch", "", "getTextContents", "Landroid/graphics/Rect;", "m", "Landroid/graphics/Rect;", "getDisplayArea", "()Landroid/graphics/Rect;", "displayArea", "Lkotlin/Function1;", "x", "Ldi5/l;", "getDeleteStateListener", "()Ldi5/l;", "setDeleteStateListener", "(Ldi5/l;)V", "deleteStateListener", "Landroid/view/View;", "y", "getItemChangeListener", "setItemChangeListener", "itemChangeListener", "Lkj3/z;", "B", "Lkj3/z;", "getLocationView", "()Lkj3/z;", "setLocationView", "(Lkj3/z;)V", "locationView", "Lkj3/v;", "C", "Lkj3/v;", "getLyricsView", "()Lkj3/v;", "setLyricsView", "(Lkj3/v;)V", "lyricsView", "Lkj3/c0;", "D", "Lkj3/c0;", "getTipItemView", "()Lkj3/c0;", "setTipItemView", "(Lkj3/c0;)V", "tipItemView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "kj3/f", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorItemContainer extends InsectRelativeLayout implements g {
    public final Runnable A;

    /* renamed from: B, reason: from kotlin metadata */
    public z locationView;

    /* renamed from: C, reason: from kotlin metadata */
    public v lyricsView;

    /* renamed from: D, reason: from kotlin metadata */
    public c0 tipItemView;
    public View.OnClickListener E;
    public View.OnClickListener F;
    public View.OnClickListener G;
    public int H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f146880J;
    public final i K;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Rect displayArea;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f146882n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f146883o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f146884p;

    /* renamed from: q, reason: collision with root package name */
    public final ViewGroup f146885q;

    /* renamed from: r, reason: collision with root package name */
    public EditorFrameView f146886r;

    /* renamed from: s, reason: collision with root package name */
    public EditorFrameView f146887s;

    /* renamed from: t, reason: collision with root package name */
    public EditorFrameView f146888t;

    /* renamed from: u, reason: collision with root package name */
    public EditorFrameView f146889u;

    /* renamed from: v, reason: collision with root package name */
    public RecordConfigProvider f146890v;

    /* renamed from: w, reason: collision with root package name */
    public View f146891w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public l deleteStateListener;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public l itemChangeListener;

    /* renamed from: z, reason: collision with root package name */
    public View f146894z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorItemContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.displayArea = new Rect();
        this.A = new kj3.g(this);
        this.I = 0.5f;
        this.f146880J = true;
        View.inflate(context, R.layout.cw8, this);
        View viewFindViewById = findViewById(R.id.d8h);
        o.f(viewFindViewById, "findViewById(...)");
        this.f146882n = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40767d82);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f146883o = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f40769d84);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f146884p = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f40768d83);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f146885q = (ViewGroup) viewFindViewById4;
        n nVar = n.f423880a;
        n.f423882c.set(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        this.K = new i(this);
    }

    @Override // com.tencent.mm.ui.widget.InsectRelativeLayout
    public boolean a(int i16) {
        ViewGroup viewGroup = this.f146885q;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i16 + a.b(getContext(), 32);
        viewGroup.setLayoutParams(marginLayoutParams);
        return true;
    }

    public final void b(boolean z16) {
        this.f146885q.setActivated(z16);
        ImageView imageView = this.f146884p;
        TextView textView = this.f146883o;
        if (z16) {
            textView.setText(R.string.btx);
            imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_delete_on, -1));
        } else {
            textView.setText(R.string.btw);
            imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_delete, -1));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f146880J) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e(r95 sl6) {
        o.g(sl6, "sl");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = new z(context);
        this.locationView = zVar;
        n nVar = n.f423880a;
        zVar.j(n.f423882c, n.f423885f);
        z zVar2 = this.locationView;
        if (zVar2 != null) {
            n nVar2 = n.f423880a;
            zVar2.setValidArea(n.f423883d);
        }
        z zVar3 = this.locationView;
        if (zVar3 != null) {
            zVar3.h(this.displayArea, this.I);
        }
        z zVar4 = this.locationView;
        if (zVar4 != null) {
            zVar4.setLocation(sl6);
        }
        z zVar5 = this.locationView;
        if (zVar5 != null) {
            zVar5.setStateResolve(this.K);
        }
        z zVar6 = this.locationView;
        if (zVar6 != null) {
            zVar6.setOnClickListener(this.E);
        }
        this.f146882n.addView(this.locationView, layoutParams);
        z zVar7 = this.locationView;
        o.d(zVar7);
        i(zVar7, false);
        Runnable runnable = this.A;
        removeCallbacks(runnable);
        postDelayed(runnable, 1500L);
    }

    public final void f(List lyricsItemInfos) {
        o.g(lyricsItemInfos, "lyricsItemInfos");
        this.lyricsView = new v(getContext());
        this.f146882n.addView(this.lyricsView, new RelativeLayout.LayoutParams(-1, -1));
        v vVar = this.lyricsView;
        if (vVar != null) {
            n nVar = n.f423880a;
            vVar.j(n.f423882c, n.f423885f);
        }
        v vVar2 = this.lyricsView;
        if (vVar2 != null) {
            n nVar2 = n.f423880a;
            vVar2.setValidArea(n.f423883d);
        }
        v vVar3 = this.lyricsView;
        if (vVar3 != null) {
            s.i(vVar3, this.displayArea, 0.0f, 2, null);
        }
        v vVar4 = this.lyricsView;
        if (vVar4 != null) {
            vVar4.setStateResolve(this.K);
        }
        v vVar5 = this.lyricsView;
        if (vVar5 != null) {
            vVar5.p(lyricsItemInfos);
        }
    }

    public final void g() {
        c0 c0Var = this.tipItemView;
        if (c0Var != null && c0Var != null) {
            c0Var.bringToFront();
        }
        z zVar = this.locationView;
        if (zVar != null && zVar != null) {
            zVar.bringToFront();
        }
        v vVar = this.lyricsView;
        if (vVar == null || vVar == null) {
            return;
        }
        vVar.bringToFront();
    }

    public final List<kj3.n> getAllItemViews() {
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroup = this.f146882n;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof kj3.n) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public final l getDeleteStateListener() {
        return this.deleteStateListener;
    }

    public final Rect getDisplayArea() {
        return this.displayArea;
    }

    public final l getItemChangeListener() {
        return this.itemChangeListener;
    }

    /* renamed from: getItemLayout, reason: from getter */
    public final ViewGroup getF146882n() {
        return this.f146882n;
    }

    public final int getLocationItemHeight() {
        Bitmap bitmap;
        z zVar = this.locationView;
        if (zVar == null || (bitmap = zVar.getBitmap()) == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    public final z getLocationView() {
        return this.locationView;
    }

    public final v getLyricsView() {
        return this.lyricsView;
    }

    public final String getTextContents() {
        ViewGroup viewGroup = this.f146882n;
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return "";
        }
        int i16 = 0;
        String str = "";
        while (true) {
            if (viewGroup.getChildAt(i16) instanceof b0) {
                View childAt = viewGroup.getChildAt(i16);
                o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.item.TextItemView");
                String strValueOf = String.valueOf(((b0) childAt).getText());
                if (!x8.K0(strValueOf)) {
                    if (o.b(str, "")) {
                        str = strValueOf;
                    } else {
                        str = str + '#' + strValueOf;
                    }
                }
            }
            if (i16 == childCount) {
                return str;
            }
            i16++;
        }
    }

    public final c0 getTipItemView() {
        return this.tipItemView;
    }

    public final void i(View itemView, boolean z16) {
        o.g(itemView, "itemView");
        if (z16) {
            if (!o.b(itemView, this.f146894z)) {
                View view = this.f146894z;
                if (view != null) {
                    view.setActivated(false);
                }
                this.f146894z = itemView;
            }
        } else if (o.b(itemView, this.f146894z)) {
            this.f146894z = null;
        }
        itemView.setActivated(z16);
    }

    @Override // j55.g
    public void onScroll(float f16, float f17) {
        ViewGroup viewGroup = this.f146882n;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof kj3.l) {
                ((kj3.l) childAt).getTouchTracker().f270595g.postTranslate(f16, f17);
                childAt.invalidate();
            }
            if (childAt instanceof b0) {
                ((b0) childAt).getTouchTracker().f270595g.postTranslate(f16, f17);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j("MicroMsg.EditorItemContainer", "onSizeChanged, w:" + i16 + ", h:" + i17, null);
        this.displayArea.set(0, 0, i16, i17);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View view;
        o.g(event, "event");
        if (event.getActionMasked() == 0 && (view = this.f146894z) != null) {
            o.d(view);
            i(view, false);
        }
        return super.onTouchEvent(event);
    }

    public final void setDeleteStateListener(l lVar) {
        this.deleteStateListener = lVar;
    }

    public final void setEnableTouch(boolean z16) {
        this.f146880J = z16;
    }

    public final void setItemChangeListener(l lVar) {
        this.itemChangeListener = lVar;
    }

    public final void setLocationView(z zVar) {
        this.locationView = zVar;
    }

    public final void setLyricsView(v vVar) {
        this.lyricsView = vVar;
    }

    public final void setOnLocationClick(View.OnClickListener locationClickListener) {
        o.g(locationClickListener, "locationClickListener");
        this.E = locationClickListener;
    }

    public final void setOnLyricsClick(View.OnClickListener lyricsClickListener) {
        o.g(lyricsClickListener, "lyricsClickListener");
    }

    public final void setOnTextClick(View.OnClickListener textClickListener) {
        o.g(textClickListener, "textClickListener");
        this.F = textClickListener;
    }

    public final void setOnTipClick(View.OnClickListener tipClickListener) {
        o.g(tipClickListener, "tipClickListener");
        this.G = tipClickListener;
    }

    public final void setSafeType(int i16) {
        this.H = i16;
        if (i16 == 0) {
            this.I = 0.7f;
        } else if (i16 == 1) {
            this.I = 0.5f;
        }
    }

    public final void setTipItemView(c0 c0Var) {
        this.tipItemView = c0Var;
    }

    @Override // j55.g
    public void w(float f16, float f17, float f18) {
        ViewGroup viewGroup = this.f146882n;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof kj3.l) {
                ((kj3.l) childAt).getTouchTracker().f270595g.postScale(f16, f16, f17, f18);
                childAt.invalidate();
            } else if (childAt instanceof b0) {
                ((b0) childAt).getTouchTracker().f270595g.postScale(f16, f16, f17, f18);
                childAt.invalidate();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorItemContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}

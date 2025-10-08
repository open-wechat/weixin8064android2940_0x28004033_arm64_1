package com.tencent.mm.ui.widget.pulldown;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.j;
import p55.x;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u00a2\u0006\u0004\b6\u00107J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010)\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\"\u0010-\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\"\u00101\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$\u00a8\u00068"}, d2 = {"Lcom/tencent/mm/ui/widget/pulldown/WeUIBounceViewV2;", "Lcom/tencent/mm/ui/widget/pulldown/NestedBounceView;", "Lp55/j;", "Landroid/view/View;", "contentView", "Loh5/f0;", "setView", "", "enabled", "setBounceEnabled", "", "color", "setStart2EndBgColor", "setEnd2StartBgColor", "setBgColor", "Landroid/graphics/drawable/Drawable;", "drawable", "setStart2EndBg", "setEnd2StartBg", "setStart2EndBgColorByActionBar", "setEnd2StartBgColorByNavigationBar", "setBg", "getView", "getOffset", "H", "Landroid/view/View;", "getMContentView", "()Landroid/view/View;", "setMContentView", "(Landroid/view/View;)V", "mContentView", "J", "Landroid/graphics/drawable/Drawable;", "getMStart2EndBg", "()Landroid/graphics/drawable/Drawable;", "setMStart2EndBg", "(Landroid/graphics/drawable/Drawable;)V", "mStart2EndBg", "K", "getMEnd2StartBg", "setMEnd2StartBg", "mEnd2StartBg", "L", "getMStart2EndBgByActionBar", "setMStart2EndBgByActionBar", "mStart2EndBgByActionBar", "M", "getMEnd2StartBgByNavigationBar", "setMEnd2StartBgByNavigationBar", "mEnd2StartBgByNavigationBar", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class WeUIBounceViewV2 extends NestedBounceView implements j {
    public View G;

    /* renamed from: H, reason: from kotlin metadata */
    public View mContentView;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public Drawable mStart2EndBg;

    /* renamed from: K, reason: from kotlin metadata */
    public Drawable mEnd2StartBg;

    /* renamed from: L, reason: from kotlin metadata */
    public Drawable mStart2EndBgByActionBar;

    /* renamed from: M, reason: from kotlin metadata */
    public Drawable mEnd2StartBgByNavigationBar;
    public int N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeUIBounceViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.mStart2EndBgByActionBar = new ColorDrawable(0);
        this.mEnd2StartBgByNavigationBar = new ColorDrawable(0);
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        if (getMIsEnabled()) {
            return super.C(child, target, i16, i17);
        }
        if (!x.f324510j) {
            return false;
        }
        getMIsEnabled();
        return false;
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, p55.l
    public void a(View view, int i16) {
        if (i16 < 0) {
            if ((getMPullDownEnableFlag() & 2) == 0) {
                i16 = 0;
            }
            if (this.N != -1) {
                this.N = -1;
                View view2 = this.G;
                if (view2 != null) {
                    Drawable drawable = this.mEnd2StartBg;
                    if (drawable == null) {
                        drawable = this.mEnd2StartBgByNavigationBar;
                    }
                    view2.setBackground(drawable);
                }
            }
        } else if (i16 > 0) {
            if ((getMPullDownEnableFlag() & 1) == 0) {
                i16 = 0;
            }
            if (this.N != 1) {
                this.N = 1;
                View view3 = this.G;
                if (view3 != null) {
                    Drawable drawable2 = this.mStart2EndBg;
                    if (drawable2 == null) {
                        drawable2 = this.mStart2EndBgByActionBar;
                    }
                    view3.setBackground(drawable2);
                }
            }
        } else {
            this.N = 0;
            View view4 = this.G;
            if (view4 != null) {
                view4.setBackground(null);
            }
        }
        if (x.f324510j) {
            getMPullDownEnableFlag();
        }
        (x.f324506f == 1 ? x.f324508h : x.f324507g).a(this.I, i16);
        i(i16);
    }

    @Override // com.tencent.mm.ui.widget.pulldown.NestedBounceView, p55.l
    public int d(View view) {
        return (x.f324506f == 1 ? x.f324508h : x.f324507g).d(this.I);
    }

    public final View getMContentView() {
        return this.mContentView;
    }

    public final Drawable getMEnd2StartBg() {
        return this.mEnd2StartBg;
    }

    public final Drawable getMEnd2StartBgByNavigationBar() {
        return this.mEnd2StartBgByNavigationBar;
    }

    public final Drawable getMStart2EndBg() {
        return this.mStart2EndBg;
    }

    public final Drawable getMStart2EndBgByActionBar() {
        return this.mStart2EndBgByActionBar;
    }

    @Override // p55.j
    public int getOffset() {
        return d(null);
    }

    @Override // p55.j
    public View getView() {
        return this;
    }

    public void p() {
        View view = this.mContentView;
        if (view instanceof ViewGroup) {
            ArrayList arrayList = new ArrayList(32);
            arrayList.add(view);
            while (!arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                View view2 = (View) arrayList.remove(0);
                if (view2 instanceof AbsListView) {
                    AbsListView absListView = (AbsListView) view2;
                    absListView.setNestedScrollingEnabled(true);
                    absListView.setOverScrollMode(2);
                } else if (view2 instanceof RecyclerView) {
                    RecyclerView recyclerView = (RecyclerView) view2;
                    recyclerView.setNestedScrollingEnabled(true);
                    recyclerView.setOverScrollMode(2);
                } else if (view2 instanceof ScrollView) {
                    ScrollView scrollView = (ScrollView) view2;
                    scrollView.setNestedScrollingEnabled(true);
                    scrollView.setOverScrollMode(2);
                    if (getMCompatScrollViewChild() == null) {
                        setMCompatScrollViewChild(scrollView);
                    }
                } else if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i16 = 0; i16 < childCount; i16++) {
                        if (viewGroup.getChildAt(i16) instanceof ViewGroup) {
                            View childAt = viewGroup.getChildAt(i16);
                            o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                            arrayList.add((ViewGroup) childAt);
                        }
                    }
                }
            }
        }
    }

    public void setBg(Drawable drawable) {
        o.g(drawable, "drawable");
        setStart2EndBg(drawable);
        setEnd2StartBg(drawable);
    }

    @Override // p55.j
    public void setBgColor(int i16) {
        setStart2EndBgColor(i16);
        setEnd2StartBgColor(i16);
    }

    @Override // p55.j
    public void setBounceEnabled(boolean z16) {
        setMIsEnabled(z16);
    }

    public void setEnd2StartBg(Drawable drawable) {
        o.g(drawable, "drawable");
        this.mEnd2StartBg = drawable;
    }

    @Override // p55.j
    public void setEnd2StartBgColor(int i16) {
        this.mEnd2StartBg = new ColorDrawable(i16);
    }

    @Override // p55.j
    public void setEnd2StartBgColorByNavigationBar(int i16) {
        this.mEnd2StartBgByNavigationBar = new ColorDrawable(i16);
    }

    public final void setMContentView(View view) {
        this.mContentView = view;
    }

    public final void setMEnd2StartBg(Drawable drawable) {
        this.mEnd2StartBg = drawable;
    }

    public final void setMEnd2StartBgByNavigationBar(Drawable drawable) {
        o.g(drawable, "<set-?>");
        this.mEnd2StartBgByNavigationBar = drawable;
    }

    public final void setMStart2EndBg(Drawable drawable) {
        this.mStart2EndBg = drawable;
    }

    public final void setMStart2EndBgByActionBar(Drawable drawable) {
        o.g(drawable, "<set-?>");
        this.mStart2EndBgByActionBar = drawable;
    }

    public void setStart2EndBg(Drawable drawable) {
        o.g(drawable, "drawable");
        this.mStart2EndBg = drawable;
    }

    @Override // p55.j
    public void setStart2EndBgColor(int i16) {
        this.mStart2EndBg = new ColorDrawable(i16);
    }

    @Override // p55.j
    public void setStart2EndBgColorByActionBar(int i16) {
        this.mStart2EndBgByActionBar = new ColorDrawable(i16);
    }

    @Override // p55.j
    public void setView(View view) {
        this.mContentView = view;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.I = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.width) : null;
            int i16 = numValueOf == null || numValueOf.intValue() == 0 ? -1 : layoutParams.width;
            Integer numValueOf2 = layoutParams != null ? Integer.valueOf(layoutParams.height) : null;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i16, numValueOf2 == null || numValueOf2.intValue() == 0 ? -1 : layoutParams.height);
            FrameLayout frameLayout2 = this.I;
            if (frameLayout2 != null) {
                frameLayout2.addView(view, layoutParams2);
            }
        }
        NestedScrollView nestedScrollView = new NestedScrollView(getContext(), null);
        nestedScrollView.setOverScrollMode(2);
        nestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        nestedScrollView.addView(new LinearLayout(getContext()), new ViewGroup.LayoutParams(-1, -1));
        nestedScrollView.setImportantForAccessibility(2);
        this.G = nestedScrollView;
        addView(nestedScrollView);
        addView(this.I);
    }
}

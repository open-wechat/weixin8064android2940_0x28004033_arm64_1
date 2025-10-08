package com.tencent.mm.plugin.appbrand.widget.desktop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import td1.g;
import td1.h;
import td1.i;
import td1.j;
import td1.k;
import td1.k0;
import td1.l0;
import td1.m0;
import td1.z;
import ud1.c;
import ud1.f;

/* loaded from: classes9.dex */
public class AppBrandDesktopDragView extends DragFeatureView implements m0 {
    public List G;
    public k0 H;
    public l0 I;

    /* renamed from: J, reason: collision with root package name */
    public int f85825J;
    public boolean K;
    public boolean L;
    public final Rect M;

    public AppBrandDesktopDragView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = null;
        this.I = null;
        this.f85825J = 0;
        this.K = true;
        this.L = false;
        this.M = new Rect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getOffsetX() {
        return (-this.f85825J) / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getOffsetY() {
        return ((-0.0f) - a.b(getContext(), 40)) - (((j.a(getContext()) * 1.5f) + (a.b(getContext(), 8) * 2)) / 2.0f);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView
    public c a(h3 h3Var) {
        f fVar = new f(this, this.G, new g(this));
        getRecyclerScrollComputer();
        fVar.f372174d = new h(this);
        return fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView
    public boolean b(MotionEvent motionEvent) {
        if (this.f85857i.getItemViewType() == 1) {
            return false;
        }
        return super.b(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView
    public h3 f(float f16, float f17, boolean z16) {
        h3 h3VarV0;
        RecyclerView recyclerView = getRecyclerView();
        Rect rect = this.C;
        recyclerView.getGlobalVisibleRect(rect);
        int i16 = (int) f16;
        int i17 = (int) f17;
        if (!rect.contains(i16, i17)) {
            return null;
        }
        boolean z17 = false;
        int i18 = 0;
        h3 h3Var = null;
        while (true) {
            if (i18 >= getRecyclerView().getChildCount()) {
                h3VarV0 = null;
                break;
            }
            h3VarV0 = getRecyclerView().v0(getRecyclerView().getChildAt(i18));
            if (h3VarV0.getItemViewType() != 5 && h3VarV0.getItemViewType() != 3) {
                h3VarV0.itemView.getGlobalVisibleRect(rect);
                if (rect.contains(i16, i17)) {
                    z17 = true;
                    h3Var = h3VarV0;
                    break;
                }
                h3Var = h3VarV0;
            }
            i18++;
        }
        if (z17) {
            return h3VarV0;
        }
        if (z16 || ((f16 <= rect.right || f17 <= rect.top) && f17 <= rect.bottom)) {
            return null;
        }
        return h3Var;
    }

    public View m(RecyclerView recyclerView, z zVar) {
        View viewInflate = ad.b(getContext()).inflate(R.layout.bno, (ViewGroup) null, false);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
        z zVar2 = new z(viewInflate);
        View view = zVar2.itemView;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int[] iArr = new int[2];
        zVar.f363679f.getLocationOnScreen(iArr);
        ImageView imageView = zVar.f363679f;
        Drawable drawable = imageView.getDrawable();
        ImageView imageView2 = zVar2.f363679f;
        imageView2.setImageDrawable(drawable);
        imageView2.setBackground(imageView.getBackground());
        TextView textView = zVar.f363683m;
        CharSequence text = textView.getText();
        TextView textView2 = zVar2.f363683m;
        textView2.setText(text);
        textView2.setVisibility(textView.getVisibility());
        ImageView imageView3 = zVar2.f363684n;
        imageView3.setVisibility(4);
        float fA = j.a(getContext());
        float fB = (fA * 1.5f) + (a.b(getContext(), 8) * 2);
        m2.j("MicroMsg.AppBrandDesktopDragView", "fillFloatView iconLayout: %f", Float.valueOf(fB));
        int i16 = (int) fB;
        view.findViewById(R.id.h7g).getLayoutParams().height = i16;
        ViewGroup viewGroup = zVar2.f363681h;
        viewGroup.getLayoutParams().height = i16;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        int i17 = (int) fA;
        layoutParams.width = ((int) (a.f(getContext(), R.dimen.f36735j3) * 2 * k.a(getContext()))) + i17;
        imageView2.getLayoutParams().width = i17;
        imageView2.getLayoutParams().height = i17;
        ImageView imageView4 = zVar2.f363680g;
        imageView4.getLayoutParams().width = i17;
        imageView4.getLayoutParams().height = i17;
        ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams2).topMargin = a.b(getContext(), 6) + ((int) ((fA * 0.5f) / 2.0f));
            layoutParams2.width = (int) (getContext().getResources().getDimensionPixelSize(R.dimen.f36677hf) * k.a(getContext()));
            layoutParams2.height = (int) (getContext().getResources().getDimensionPixelSize(R.dimen.f36677hf) * k.a(getContext()));
        }
        float f16 = fA / 2.0f;
        int i18 = (int) (iArr[0] + f16);
        iArr[0] = i18;
        iArr[1] = (int) (iArr[1] + f16);
        float offsetX = i18 + getOffsetX();
        float offsetY = iArr[1] + getOffsetY();
        View viewFindViewById = view.findViewById(R.id.a0k);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopDragView", "fillFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;Lcom/tencent/mm/plugin/appbrand/widget/desktop/AppBrandItemHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.findViewById(R.id.f41756h75).animate().alpha(0.5f).setDuration(300L).setListener(null).start();
        m2.j("MicroMsg.DragFeatureView", "enableScroll %b", Boolean.FALSE);
        this.f85871z = false;
        view.findViewById(R.id.f41756h75).animate().scaleX(1.5f).scaleY(1.5f).setDuration(300L).setListener(new i(this)).start();
        ImageView imageView5 = (ImageView) view.findViewById(R.id.nhu);
        imageView5.getLayoutParams().height = (int) (a.b(getContext(), 24) * k.a(getContext()));
        imageView5.getLayoutParams().width = (int) (a.b(getContext(), 24) * k.a(getContext()));
        imageView5.setTranslationY(((-fA) * 0.5f) / 2.0f);
        imageView5.setTranslationX((fA * 0.5f) / 2.0f);
        view.setTranslationX(offsetX);
        view.setTranslationY(offsetY);
        m2.j("MicroMsg.AppBrandDesktopDragView", "fillFloatView offsetX: %f, transX: %f, transY: %f", Float.valueOf(getOffsetX()), Float.valueOf(offsetX), Float.valueOf(offsetY));
        return view;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        Rect rect = this.f85861p;
        getGlobalVisibleRect(rect);
        int i26 = rect.left;
        int i27 = rect.bottom;
        int i28 = this.f85852d;
        rect.set(i26, ((i27 - i28) - ((int) (getContext().getResources().getDimensionPixelSize(R.dimen.a2a) * 1.0f))) - 40, rect.right, rect.bottom - i28);
        m2.j("MicroMsg.AppBrandDesktopDragView", "bottomRect: %s", rect);
        RecyclerView recyclerView = getRecyclerView();
        Rect rect2 = this.f85862q;
        recyclerView.getGlobalVisibleRect(rect2);
        rect2.set(rect2.left, 0, rect2.right, rect2.top + i28);
    }

    @Override // td1.m0
    public void setAppBrandDragCallback(k0 k0Var) {
        this.H = k0Var;
    }

    @Override // td1.m0
    public void setCanMyWeAppMove(boolean z16) {
        this.K = z16;
    }

    @Override // td1.m0
    public void setList(List list) {
        this.G = list;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView
    public void setRubbishViewVisible(int i16) {
        super.setRubbishViewVisible(i16);
    }

    @Override // td1.m0
    public void setSectionCallback(l0 l0Var) {
        this.I = l0Var;
    }

    @Override // td1.m0
    public void setShouldDoDeleteAnimation(boolean z16) {
        this.L = z16;
    }

    @Override // td1.m0
    public void setViewWidth(int i16) {
        this.f85825J = i16;
    }

    public AppBrandDesktopDragView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.H = null;
        this.I = null;
        this.f85825J = 0;
        this.K = true;
        this.L = false;
        this.M = new Rect();
    }
}

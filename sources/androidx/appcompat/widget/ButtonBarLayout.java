package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f5243d;

    /* renamed from: e, reason: collision with root package name */
    public int f5244e;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5244e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234466l);
        this.f5243d = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setStacked(boolean z16) {
        setOrientation(z16 ? 1 : 0);
        setGravity(z16 ? 5 : 80);
        View viewFindViewById = findViewById(R.id.nei);
        if (viewFindViewById != null) {
            int i16 = z16 ? 8 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "androidx/appcompat/widget/ButtonBarLayout", "setStacked", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "androidx/appcompat/widget/ButtonBarLayout", "setStacked", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
            bringChildToFront(getChildAt(childCount));
        }
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return Math.max(0, super.getMinimumHeight());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec;
        boolean z16;
        int i18;
        int size = View.MeasureSpec.getSize(i16);
        if (this.f5243d) {
            if (size > this.f5244e) {
                if (getOrientation() == 1) {
                    setStacked(false);
                }
            }
            this.f5244e = size;
        }
        if ((getOrientation() == 1) || View.MeasureSpec.getMode(i16) != 1073741824) {
            iMakeMeasureSpec = i16;
            z16 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z16 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i17);
        if (this.f5243d) {
            if (!(getOrientation() == 1)) {
                if ((getMeasuredWidthAndState() & (-16777216)) == 16777216) {
                    setStacked(true);
                    z16 = true;
                }
            }
        }
        if (z16) {
            super.onMeasure(i16, i17);
        }
        int childCount = getChildCount();
        int i19 = 0;
        while (true) {
            i18 = -1;
            if (i19 >= childCount) {
                i19 = -1;
                break;
            } else if (getChildAt(i19).getVisibility() == 0) {
                break;
            } else {
                i19++;
            }
        }
        if (i19 >= 0) {
            View childAt = getChildAt(i19);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin + 0;
            if ((getOrientation() == 1 ? 1 : 0) != 0) {
                int i26 = i19 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i26 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i26).getVisibility() == 0) {
                        i18 = i26;
                        break;
                    }
                    i26++;
                }
                if (i18 >= 0) {
                    paddingTop += getChildAt(i18).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.x0.d(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
        }
    }

    public void setAllowStacking(boolean z16) {
        if (this.f5243d != z16) {
            this.f5243d = z16;
            if (!z16 && getOrientation() == 1) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}

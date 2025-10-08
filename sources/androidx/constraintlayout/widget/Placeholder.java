package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class Placeholder extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f6604d;

    /* renamed from: e, reason: collision with root package name */
    public View f6605e;

    /* renamed from: f, reason: collision with root package name */
    public int f6606f;

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6604d = -1;
        this.f6605e = null;
        this.f6606f = 4;
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f6606f);
        this.f6604d = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == R$styleable.ConstraintLayout_placeholder_content) {
                    this.f6604d = typedArrayObtainStyledAttributes.getResourceId(index, this.f6604d);
                } else if (index == R$styleable.ConstraintLayout_placeholder_emptyVisibility) {
                    this.f6606f = typedArrayObtainStyledAttributes.getInt(index, this.f6606f);
                }
            }
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f6604d == -1 && !isInEditMode()) {
            setVisibility(this.f6606f);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f6604d);
        this.f6605e = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).Z = true;
            View view = this.f6605e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "androidx/constraintlayout/widget/Placeholder", "updatePreLayout", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "androidx/constraintlayout/widget/Placeholder", "updatePreLayout", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f6605e;
    }

    public int getEmptyVisibility() {
        return this.f6606f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i16) {
        View viewFindViewById;
        if (this.f6604d == i16) {
            return;
        }
        View view = this.f6605e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "androidx/constraintlayout/widget/Placeholder", "setContentId", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "androidx/constraintlayout/widget/Placeholder", "setContentId", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((ConstraintLayout.LayoutParams) this.f6605e.getLayoutParams()).Z = false;
            this.f6605e = null;
        }
        this.f6604d = i16;
        if (i16 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i16)) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "androidx/constraintlayout/widget/Placeholder", "setContentId", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "androidx/constraintlayout/widget/Placeholder", "setContentId", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setEmptyVisibility(int i16) {
        this.f6606f = i16;
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f6604d = -1;
        this.f6605e = null;
        this.f6606f = 4;
        a(attributeSet);
    }
}

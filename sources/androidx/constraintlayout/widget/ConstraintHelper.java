package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import gl.d4;
import java.util.Arrays;
import java.util.HashMap;
import o3.i;
import o3.m;

/* loaded from: classes15.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: d, reason: collision with root package name */
    public int[] f6533d;

    /* renamed from: e, reason: collision with root package name */
    public int f6534e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f6535f;

    /* renamed from: g, reason: collision with root package name */
    public m f6536g;

    /* renamed from: h, reason: collision with root package name */
    public String f6537h;

    public ConstraintHelper(Context context) throws IllegalAccessException, IllegalArgumentException {
        super(context);
        this.f6533d = new int[32];
        this.f6535f = context;
        b(null);
    }

    private void setIds(String str) throws IllegalAccessException, IllegalArgumentException {
        if (str == null) {
            return;
        }
        int i16 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i16);
            if (iIndexOf == -1) {
                a(str.substring(i16));
                return;
            } else {
                a(str.substring(i16, iIndexOf));
                i16 = iIndexOf + 1;
            }
        }
    }

    public final void a(String str) throws IllegalAccessException, IllegalArgumentException {
        Context context;
        int iIntValue;
        HashMap map;
        if (str == null || (context = this.f6535f) == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = R$id.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = context.getResources().getIdentifier(strTrim, d4.COL_ID, context.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            constraintLayout.getClass();
            Object obj = ((strTrim instanceof String) && (map = constraintLayout.f6550s) != null && map.containsKey(strTrim)) ? constraintLayout.f6550s.get(strTrim) : null;
            if (obj != null && (obj instanceof Integer)) {
                iIntValue = ((Integer) obj).intValue();
            }
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
        }
    }

    public void b(AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == R$styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f6537h = string;
                    setIds(string);
                }
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
    }

    public void d(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f6537h);
        }
        m mVar = this.f6536g;
        if (mVar == null) {
            return;
        }
        mVar.f316213j0 = 0;
        for (int i16 = 0; i16 < this.f6534e; i16++) {
            View view = (View) constraintLayout.f6538d.get(this.f6533d[i16]);
            if (view != null) {
                m mVar2 = this.f6536g;
                i iVarE = constraintLayout.e(view);
                int i17 = mVar2.f316213j0 + 1;
                i[] iVarArr = mVar2.f316212i0;
                if (i17 > iVarArr.length) {
                    mVar2.f316212i0 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
                }
                i[] iVarArr2 = mVar2.f316212i0;
                int i18 = mVar2.f316213j0;
                iVarArr2[i18] = iVarE;
                mVar2.f316213j0 = i18 + 1;
            }
        }
    }

    public void e() {
        if (this.f6536g == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).f6575k0 = this.f6536g;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f6533d, this.f6534e);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(0, 0);
    }

    public void setReferencedIds(int[] iArr) {
        this.f6534e = 0;
        for (int i16 : iArr) {
            setTag(i16, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i16, Object obj) {
        int i17 = this.f6534e + 1;
        int[] iArr = this.f6533d;
        if (i17 > iArr.length) {
            this.f6533d = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f6533d;
        int i18 = this.f6534e;
        iArr2[i18] = i16;
        this.f6534e = i18 + 1;
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        super(context, attributeSet);
        this.f6533d = new int[32];
        this.f6535f = context;
        b(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i16) throws IllegalAccessException, IllegalArgumentException {
        super(context, attributeSet, i16);
        this.f6533d = new int[32];
        this.f6535f = context;
        b(attributeSet);
    }
}

package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes15.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: i, reason: collision with root package name */
    public int f6530i;

    /* renamed from: m, reason: collision with root package name */
    public int f6531m;

    /* renamed from: n, reason: collision with root package name */
    public o3.b f6532n;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void b(AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        super.b(attributeSet);
        this.f6532n = new o3.b();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f6532n.f316102m0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                }
            }
        }
        this.f6536g = this.f6532n;
        e();
    }

    public int getType() {
        return this.f6530i;
    }

    public void setAllowsGoneWidget(boolean z16) {
        this.f6532n.f316102m0 = z16;
    }

    public void setType(int i16) {
        this.f6530i = i16;
        this.f6531m = i16;
        if (1 == getResources().getConfiguration().getLayoutDirection()) {
            int i17 = this.f6530i;
            if (i17 == 5) {
                this.f6531m = 1;
            } else if (i17 == 6) {
                this.f6531m = 0;
            }
        } else {
            int i18 = this.f6530i;
            if (i18 == 5) {
                this.f6531m = 0;
            } else if (i18 == 6) {
                this.f6531m = 1;
            }
        }
        this.f6532n.f316100k0 = this.f6531m;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        super.setVisibility(8);
    }
}

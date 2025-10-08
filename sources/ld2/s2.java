package ld2;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.ViewTreeObserver;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class s2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f297794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n2 f297795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f297796f;

    public s2(TextView textView, n2 n2Var, int[] iArr) {
        this.f297794d = textView;
        this.f297795e = n2Var;
        this.f297796f = iArr;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        float width;
        float height;
        float f16;
        float height2;
        TextView textView = this.f297794d;
        textView.getViewTreeObserver().removeOnPreDrawListener(this);
        int iOrdinal = this.f297795e.ordinal();
        if (iOrdinal != 0) {
            height = 0.0f;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    f16 = 0.0f;
                    height2 = 0.0f;
                } else {
                    height2 = textView.getHeight();
                    f16 = 0.0f;
                }
                textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, f16, height2, this.f297796f, (float[]) null, Shader.TileMode.CLAMP));
                return true;
            }
            width = textView.getWidth();
        } else {
            width = textView.getWidth();
            height = textView.getHeight();
        }
        f16 = width;
        height2 = height;
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, f16, height2, this.f297796f, (float[]) null, Shader.TileMode.CLAMP));
        return true;
    }
}

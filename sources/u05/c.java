package u05;

import android.content.Context;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import kotlin.jvm.internal.o;
import z05.d;

/* loaded from: classes12.dex */
public final class c implements TransformationMethod {

    /* renamed from: d, reason: collision with root package name */
    public final TransformationMethod f368923d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f368924e;

    public c(TransformationMethod transformationMethod, float f16, Context mContext) {
        o.g(mContext, "mContext");
        this.f368923d = transformationMethod;
        this.f368924e = mContext;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        o.g(view, "view");
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f368923d;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null) {
            return charSequence;
        }
        charSequence.toString();
        return d.a(this.f368924e, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z16, int i16, Rect rect) {
        TransformationMethod transformationMethod = this.f368923d;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z16, i16, rect);
        }
    }
}

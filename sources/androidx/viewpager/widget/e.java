package androidx.viewpager.widget;

import android.content.Context;
import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import java.util.Locale;

/* loaded from: classes12.dex */
public class e extends SingleLineTransformationMethod {

    /* renamed from: d, reason: collision with root package name */
    public final Locale f8118d;

    public e(Context context) {
        this.f8118d = context.getResources().getConfiguration().locale;
    }

    @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        CharSequence transformation = super.getTransformation(charSequence, view);
        if (transformation != null) {
            return transformation.toString().toUpperCase(this.f8118d);
        }
        return null;
    }
}

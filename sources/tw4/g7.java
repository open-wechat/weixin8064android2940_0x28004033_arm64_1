package tw4;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.ui.ij;

/* loaded from: classes14.dex */
public class g7 {

    /* renamed from: a */
    public h7 f367638a;

    /* renamed from: b */
    public Context f367639b;

    /* renamed from: c */
    public final ij f367640c = new ij();

    public g7(Context context) {
        this.f367639b = context;
    }

    public h7 a() {
        ImageView imageView;
        Context context = this.f367639b;
        ij ijVar = this.f367640c;
        h7 h7Var = new h7(context, ijVar.f195754a, ijVar.f195755b);
        CharSequence charSequence = ijVar.f195756c;
        if (charSequence != null && charSequence.length() > 0) {
            h7Var.f367672d.setText(ijVar.f195756c);
        }
        Drawable drawable = ijVar.f195757d;
        if (drawable != null && (imageView = h7Var.f367673e) != null) {
            imageView.setImageDrawable(drawable);
        }
        h7Var.setCanceledOnTouchOutside(ijVar.f195758e);
        DialogInterface.OnDismissListener onDismissListener = ijVar.f195759f;
        if (onDismissListener != null) {
            h7Var.setOnDismissListener(onDismissListener);
        }
        DialogInterface.OnCancelListener onCancelListener = ijVar.f195760g;
        if (onCancelListener != null) {
            h7Var.setOnCancelListener(onCancelListener);
        }
        return h7Var;
    }
}

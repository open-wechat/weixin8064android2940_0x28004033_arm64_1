package bk1;

import android.content.Context;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a */
    public static final /* synthetic */ int f16623a = 0;

    static {
        new q3(Looper.getMainLooper());
    }

    public static void a(ImageView imageView, d3 d3Var, String str, boolean z16) {
        if (!z16 && d3Var.u2()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).ga(imageView, d3Var.h1());
        } else {
            wu0.f fVar = new wu0.f();
            fVar.f417294o = R.drawable.bgo;
            fVar.f417282c = true;
            fVar.f417299t = true;
            vu0.a.b().h(str, imageView, fVar.a());
        }
    }

    public static boolean b(TextView textView, CharSequence charSequence) {
        if (textView == null) {
            return false;
        }
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return false;
        }
        textView.setVisibility(0);
        textView.setText(charSequence);
        return true;
    }

    public static Spanned c(Context context, String str, List list, int i16) {
        if (x8.K0(str)) {
            return null;
        }
        if (context == null || list == null) {
            return new SpannableString(str);
        }
        fs2.j jVarD = es2.q.d(fs2.i.e(str, x8.c1(list, " "), false, false));
        CharSequence charSequence = jVarD.f233078a;
        return charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(jVarD.f233078a);
    }
}

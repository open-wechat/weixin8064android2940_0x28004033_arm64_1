package com.tencent.mm.plugin.textstatus.ui;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.ui.gk;
import java.text.SimpleDateFormat;

/* loaded from: classes7.dex */
public final class o7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164215d;

    public o7(TextStatusEditActivity textStatusEditActivity) {
        this.f164215d = textStatusEditActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        TextStatusEditActivity textStatusEditActivity = this.f164215d;
        boolean z16 = false;
        g4Var.p(R.id.jgs, textStatusEditActivity.getString(R.string.jun), textStatusEditActivity.getString(R.string.f46383u9), 0);
        g4Var.f(R.id.jgx, textStatusEditActivity.getString(R.string.ipw));
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa()) {
            textStatusEditActivity.getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawable = textStatusEditActivity.getDrawable(R.drawable.bqx);
            gk.f(drawable, Color.parseColor("#F99234"));
            int dimensionPixelSize = textStatusEditActivity.getResources().getDimensionPixelSize(R.dimen.f36664h1);
            o64.a aVar = new o64.a(drawable, 1);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            spannableStringBuilder.append('\u2007');
            spannableStringBuilder.setSpan(aVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
            spannableStringBuilder.append((CharSequence) textStatusEditActivity.getString(R.string.gup));
            g4Var.f(R.id.jgw, spannableStringBuilder);
        }
        k7 k7VarU6 = textStatusEditActivity.U6();
        if (!k7VarU6.f164112f && !TextUtils.isEmpty(k7VarU6.f164108b)) {
            z16 = true;
        }
        if (z16 || textStatusEditActivity.G != null) {
            g4Var.d(R.id.jgv, textStatusEditActivity.getResources().getColor(R.color.f35373ac), textStatusEditActivity.getString(R.string.gut));
        }
    }
}

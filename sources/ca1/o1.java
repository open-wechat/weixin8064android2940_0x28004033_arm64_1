package ca1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes.dex */
public class o1 extends bv4.w implements vt0.o0 {
    public final SpannableString aa(Context context, int i16, Bitmap bitmap) throws Resources.NotFoundException {
        Drawable bitmapDrawable;
        if (bitmap == null) {
            bitmapDrawable = context.getResources().getDrawable(i16 == 1 ? R.raw.spannable_wxa_game_link_logo : R.raw.spannable_app_brand_link_logo);
        } else {
            bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        }
        bitmapDrawable.setBounds(0, 0, zc1.m0.a(16), zc1.m0.a(16));
        pe1.b bVar = new pe1.b(bitmapDrawable, 1);
        SpannableString spannableString = new SpannableString("@ ");
        spannableString.setSpan(bVar, 0, 1, 33);
        return spannableString;
    }
}

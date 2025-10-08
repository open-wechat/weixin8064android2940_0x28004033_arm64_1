package l62;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f296145a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f296146b = oh5.h.a(b.f296144d);

    public final String a(Context context, int i16, int i17) throws Resources.NotFoundException {
        o.g(context, "context");
        if (i17 == 2) {
            int i18 = i16 % 3600;
            if (i18 == 0) {
                String string = context.getResources().getString(R.string.d8v);
                o.f(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600)}, 1));
                o.f(str, "format(...)");
                return str;
            }
            if (i16 > 3600) {
                String string2 = context.getResources().getString(R.string.d8u);
                o.f(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600), Integer.valueOf(i18 / 60)}, 2));
                o.f(str2, "format(...)");
                return str2;
            }
            String string3 = context.getResources().getString(R.string.d8x);
            o.f(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 60)}, 1));
            o.f(str3, "format(...)");
            return str3;
        }
        int i19 = i16 % 3600;
        if (i19 == 0) {
            String string4 = context.getResources().getString(R.string.f47439dg0);
            o.f(string4, "getString(...)");
            String str4 = String.format(string4, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600)}, 1));
            o.f(str4, "format(...)");
            return str4;
        }
        if (i16 > 3600) {
            String string5 = context.getResources().getString(R.string.dfz);
            o.f(string5, "getString(...)");
            String str5 = String.format(string5, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600), Integer.valueOf(i19 / 60)}, 2));
            o.f(str5, "format(...)");
            return str5;
        }
        String string6 = context.getResources().getString(R.string.f47440dg1);
        o.f(string6, "getString(...)");
        String str6 = String.format(string6, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 60)}, 1));
        o.f(str6, "format(...)");
        return str6;
    }

    public final String b(Context context, int i16) throws Resources.NotFoundException {
        o.g(context, "context");
        int i17 = i16 % 3600;
        if (i17 == 0) {
            String string = context.getResources().getString(R.string.f47439dg0);
            o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600)}, 1));
            o.f(str, "format(...)");
            return str;
        }
        if (i16 > 3600) {
            String string2 = context.getResources().getString(R.string.dfz);
            o.f(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 3600), Integer.valueOf(i17 / 60)}, 2));
            o.f(str2, "format(...)");
            return str2;
        }
        String string3 = context.getResources().getString(R.string.f47440dg1);
        o.f(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 60)}, 1));
        o.f(str3, "format(...)");
        return str3;
    }

    public final void c(TextView tv5) throws Resources.NotFoundException {
        o.g(tv5, "tv");
        String string = tv5.getContext().getResources().getString(R.string.ehd);
        o.f(string, "getString(...)");
        String string2 = tv5.getContext().getResources().getString(R.string.eh_);
        o.f(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        o.f(str, "format(...)");
        int I = n0.I(str, string, 0, false, 6, null);
        int length = string.length() + I;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new a(), I, length, 33);
        tv5.setHighlightColor(tv5.getContext().getResources().getColor(android.R.color.transparent));
        tv5.setMovementMethod(LinkMovementMethod.getInstance());
        tv5.setText(spannableString);
    }
}

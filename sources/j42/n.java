package j42;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f276632a = oh5.h.a(l.f276626d);

    public static final void a(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "<this>");
        view.post(new m(view, i16, i17));
    }

    public static final void b(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        try {
            textView.setTypeface(Typeface.createFromAsset(a3.f181960a.getAssets(), z16 ? "fonts/WeChatSansSS-Medium.ttf" : "fonts/WeChatSansStd-Medium.ttf"));
        } catch (Exception e16) {
            m2.e("FinderExt", "setTypeface() Exception:" + e16.getMessage(), null);
        }
    }

    public static final void c(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        try {
            textView.setTypeface(Typeface.createFromAsset(a3.f181960a.getAssets(), "fonts/WeChatSansStd-Regular.ttf"));
        } catch (Exception e16) {
            m2.e("FinderExt", "setTypeface() Exception:" + e16.getMessage(), null);
        }
    }
}

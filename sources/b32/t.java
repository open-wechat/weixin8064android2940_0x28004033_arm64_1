package b32;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import tw4.l4;

/* loaded from: classes.dex */
public final class t implements l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f11640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11641b;

    public t(CharSequence charSequence, Context context) {
        this.f11640a = charSequence;
        this.f11641b = context;
    }

    @Override // tw4.l4
    public final void a(TextView titleTV, MenuItem menuItem) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(titleTV, "titleTV");
        titleTV.setText(this.f11640a);
        titleTV.setMaxLines(1);
        titleTV.setEllipsize(TextUtils.TruncateAt.END);
        ViewGroup.LayoutParams layoutParams = titleTV.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f11641b.getResources().getDimensionPixelSize(R.dimen.f36462bl);
        }
    }
}

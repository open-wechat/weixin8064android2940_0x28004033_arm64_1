package bk3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes12.dex */
public final class h extends d {

    /* renamed from: i, reason: collision with root package name */
    public final int f16842i;

    public h(di5.p pVar, pj3.b bVar, boolean z16) {
        super(pVar, bVar, z16);
        this.f16842i = is4.a.d(a3.f181960a, R.color.FG_2);
    }

    @Override // bk3.d
    public void q(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        if (z16) {
            super.q(textView, true);
        } else {
            textView.setTextColor(this.f16842i);
        }
    }

    @Override // bk3.d
    public void r(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        if (z16) {
            super.r(textView, true);
        } else {
            textView.setTextColor(this.f16842i);
        }
    }

    @Override // bk3.d
    public void v(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        if (z16) {
            super.v(textView, true);
        } else {
            textView.setTextColor(this.f16842i);
        }
    }
}

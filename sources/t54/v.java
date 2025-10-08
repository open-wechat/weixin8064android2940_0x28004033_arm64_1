package t54;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;

/* loaded from: classes9.dex */
public final class v extends r {

    /* renamed from: d, reason: collision with root package name */
    public final String f361659d;

    /* renamed from: e, reason: collision with root package name */
    public final s44.d f361660e;

    /* renamed from: f, reason: collision with root package name */
    public final s44.c f361661f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String userName, TextView iconTV, s44.d iconType, s44.c iconScene) {
        super(iconTV, userName, null, 4, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(iconTV, "iconTV");
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        this.f361659d = userName;
        this.f361660e = iconType;
        this.f361661f = iconScene;
        b();
    }

    @Override // t54.r
    public void b() {
        Object obj = a().get();
        TextView textView = obj instanceof TextView ? (TextView) obj : null;
        if (textView == null) {
            return;
        }
        if (this.f361661f == s44.c.SNS_FEED) {
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293214a, null, new u(textView, this, null), 2, null);
            return;
        }
        CharSequence charSequenceN = p64.i.a().N(textView, this.f361650a, textView.getText(), is4.a.b(a3.f181960a, 20), this.f361660e, this.f361661f);
        if (charSequenceN == null || kotlin.jvm.internal.o.b(textView.getText(), charSequenceN)) {
            return;
        }
        textView.setText(charSequenceN);
    }
}

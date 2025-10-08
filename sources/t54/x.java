package t54;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.base.NoMeasuredTextView;

/* loaded from: classes9.dex */
public final class x extends r {

    /* renamed from: d, reason: collision with root package name */
    public final s44.c f361665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String userName, NoMeasuredTextView iconTV, s44.c iconScene) {
        super(iconTV, userName, null, 4, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(iconTV, "iconTV");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        this.f361665d = iconScene;
        b();
    }

    @Override // t54.r
    public void b() {
        Object obj = a().get();
        NoMeasuredTextView noMeasuredTextView = obj instanceof NoMeasuredTextView ? (NoMeasuredTextView) obj : null;
        if (noMeasuredTextView == null) {
            return;
        }
        CharSequence charSequenceN = p64.i.a().N(noMeasuredTextView, this.f361650a, noMeasuredTextView.getText(), is4.a.b(a3.f181960a, 20), s44.d.OUTLINED, this.f361665d);
        if (charSequenceN == null || kotlin.jvm.internal.o.b(noMeasuredTextView.getText(), charSequenceN)) {
            return;
        }
        ue.e.e(new w(noMeasuredTextView, this, charSequenceN));
    }
}

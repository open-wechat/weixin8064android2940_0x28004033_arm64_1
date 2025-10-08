package am1;

import android.widget.TextView;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(0);
        this.f4363d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        for (int i16 = 0; i16 < 7; i16++) {
            TextView[] textViewArr = this.f4363d.f4387f;
            if (textViewArr == null) {
                kotlin.jvm.internal.o.o("charViews");
                throw null;
            }
            TextView textView = textViewArr[i16];
            kotlin.jvm.internal.o.d(textView);
            CharSequence text = textView.getText();
            if (text == null || text.length() == 0) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }
}

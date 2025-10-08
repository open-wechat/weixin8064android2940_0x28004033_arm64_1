package am1;

import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import java.io.IOException;
import y45.b2;

/* loaded from: classes12.dex */
public final class d extends b2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4330d;

    public d(l lVar) {
        this.f4330d = lVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws IOException {
        l lVar = this.f4330d;
        TextView[] textViewArr = lVar.f4387f;
        if (textViewArr == null) {
            kotlin.jvm.internal.o.o("charViews");
            throw null;
        }
        boolean z16 = false;
        String strY = ph5.z.Y(textViewArr, "", null, null, 0, null, k.f4370d, 30, null);
        lVar.f4385d = strY;
        j jVar = new j(lVar);
        int length = strY.length();
        if ((7 <= length && length < 9) && ((Boolean) jVar.invoke()).booleanValue()) {
            z16 = true;
        }
        a aVar = lVar.f4384c;
        if (aVar != null) {
            String text = lVar.f4385d;
            kotlin.jvm.internal.o.g(text, "text");
            View view = ((t) aVar).f4424a.f89242h;
            if (view != null) {
                view.setEnabled(z16);
            } else {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
        }
    }
}

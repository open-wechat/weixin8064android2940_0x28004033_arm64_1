package wl2;

import android.widget.TextView;
import com.tencent.mm.R;
import oh5.f0;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f393444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar) {
        super(0);
        this.f393444d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f393444d;
        if (Math.max(wVar.f393452h - wVar.f393454m, 0) > 0) {
            wVar.f393453i = false;
            TextView textView = wVar.f393451g;
            if (textView != null) {
                textView.setText(wVar.getResources().getString(R.string.f47191ck1, String.valueOf(Math.max(wVar.f393452h - wVar.f393454m, 0))));
            }
        } else {
            wVar.f393453i = true;
            TextView textView2 = wVar.f393451g;
            if (textView2 != null) {
                textView2.setText(wVar.getResources().getString(R.string.f47192ck2));
            }
        }
        return f0.f319900a;
    }
}

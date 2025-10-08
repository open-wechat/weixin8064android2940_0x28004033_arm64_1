package uz4;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class n implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f377253a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f377254b;

    public n(i iVar, String str) {
        this.f377253a = iVar;
        this.f377254b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            TextView textView = this.f377253a.f377233k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            f0.f377207g.putBoolean(this.f377254b, false);
        }
        return oh5.f0.f319900a;
    }
}

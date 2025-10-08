package p62;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public final class lb implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f324956a;

    public lb(di5.l lVar) {
        this.f324956a = lVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        di5.l lVar = this.f324956a;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(num != null && num.intValue() == 0));
        }
    }
}

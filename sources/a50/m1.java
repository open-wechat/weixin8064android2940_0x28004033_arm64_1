package a50;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.lang.ref.WeakReference;
import xp4.l3;

/* loaded from: classes.dex */
public class m1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f1161e;

    /* renamed from: f */
    public final /* synthetic */ String f1162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, int i16, l3 l3Var, WeakReference weakReference, String str) {
        super(i16, l3Var);
        this.f1161e = weakReference;
        this.f1162f = str;
    }

    @Override // p53.a
    public void a(View view) {
        Context context = (Context) this.f1161e.get();
        if (context != null) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", this.f1162f);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}

package k21;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f285804e;

    public z(Context context, String str) {
        this.f285803d = context;
        this.f285804e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/custom_loading/MagicGameLoadingImpl$setAgeAppropriateImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq4.l.j(this.f285803d, "webview", ".ui.tools.WebViewUI", new Intent().putExtra("rawUrl", this.f285804e).putExtra("forceHideShare", true), null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/custom_loading/MagicGameLoadingImpl$setAgeAppropriateImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

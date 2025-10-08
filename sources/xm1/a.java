package xm1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import oq4.l;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final a f424794d = new a();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/cast/banner/ScreenCastBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l.j(a3.f181960a, "cast", ".ui.ScreenCastActivity", new Intent(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/cast/banner/ScreenCastBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

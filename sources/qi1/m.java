package qi1;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f337276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f337277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m90.e f337278f;

    public m(Context context, int i16, String str, m90.e eVar) {
        this.f337276d = context;
        this.f337277e = str;
        this.f337278f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/base/model/ShortcutUtil$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d.a(this.f337276d, false, 1, this.f337277e, this.f337278f);
        ie0.a.h(this, "com/tencent/mm/plugin/base/model/ShortcutUtil$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

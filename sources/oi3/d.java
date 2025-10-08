package oi3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final View f319981a;

    /* renamed from: b, reason: collision with root package name */
    public final int f319982b;

    /* renamed from: c, reason: collision with root package name */
    public final l f319983c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f319984d;

    /* renamed from: e, reason: collision with root package name */
    public final View f319985e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f319986f;

    public d(View effectLayout, int i16, String effectName, l onSelect) {
        o.g(effectLayout, "effectLayout");
        o.g(effectName, "effectName");
        o.g(onSelect, "onSelect");
        this.f319981a = effectLayout;
        this.f319982b = i16;
        this.f319983c = onSelect;
        View viewFindViewById = effectLayout.findViewById(R.id.kv6);
        o.f(viewFindViewById, "findViewById(...)");
        this.f319984d = (ImageView) viewFindViewById;
        View viewFindViewById2 = effectLayout.findViewById(R.id.kv8);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f319985e = viewFindViewById2;
        View viewFindViewById3 = effectLayout.findViewById(R.id.kv9);
        o.f(viewFindViewById3, "findViewById(...)");
        effectLayout.setOnClickListener(new c(this));
        ((TextView) viewFindViewById3).setText(effectName);
    }

    public final void a() {
        View view = this.f319985e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/filter/PhotoFilterPlugin$ViewHolder", "selected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/filter/PhotoFilterPlugin$ViewHolder", "selected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f319983c.invoke(Integer.valueOf(this.f319982b));
    }
}

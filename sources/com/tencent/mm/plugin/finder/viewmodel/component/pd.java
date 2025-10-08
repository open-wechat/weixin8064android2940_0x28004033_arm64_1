package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class pd extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f127382d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f127383e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127383e = new HashMap();
    }

    public final boolean B3(long j16) {
        Object obj = this.f127383e.get(Long.valueOf(j16));
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127383e = new HashMap();
    }
}

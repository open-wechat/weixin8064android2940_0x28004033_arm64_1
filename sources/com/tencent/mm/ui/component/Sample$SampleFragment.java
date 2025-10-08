package com.tencent.mm.ui.component;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import d05.j;
import d05.k;
import d05.l;
import d05.m;
import ie0.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/ui/component/Sample$SampleFragment", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class Sample$SampleFragment extends UIComponentFragment {
    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{j.class, k.class, m.class, l.class});
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/ui/component/Sample$SampleFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        a.h(this, "com/tencent/mm/ui/component/Sample$SampleFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/ui/component/Sample$SampleFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/ui/component/Sample$SampleFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((k) d05.z.f207384a.b(this).a(k.class)).getClass();
        Context contextRequireContext = requireContext();
        o.f(contextRequireContext, "requireContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(contextRequireContext instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((m) zVar.a((AppCompatActivity) contextRequireContext).a(m.class)).getClass();
    }
}

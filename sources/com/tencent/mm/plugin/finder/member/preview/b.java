package com.tencent.mm.plugin.finder.member.preview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class b extends ff2.i {

    /* renamed from: r */
    public String f114249r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114249r = "";
    }

    @Override // ff2.i
    public z12.g K3() {
        return new gf2.e(getActivity(), this.f114249r);
    }

    @Override // ff2.i
    public String L3() {
        jn0 jn0Var = (jn0) this.f228684d;
        String str = jn0Var != null ? jn0Var.f402547e : null;
        return str == null ? "" : str;
    }

    @Override // ff2.i, ff2.j, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114249r = stringExtra;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f114249r = "";
    }
}

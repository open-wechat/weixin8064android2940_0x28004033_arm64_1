package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class xr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ks f109048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr(ks ksVar) {
        super(0);
        this.f109048d = ksVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI = this.f109048d.i();
        if (viewI != null) {
            return (CheckBox) viewI.findViewById(R.id.btf);
        }
        return null;
    }
}

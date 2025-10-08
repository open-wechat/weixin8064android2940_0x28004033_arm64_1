package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class de extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ge f163884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ge geVar) {
        super(0);
        this.f163884d = geVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f163884d.f164005a.f219940f;
        if (view != null) {
            return (TextView) view.findViewById(R.id.okm);
        }
        return null;
    }
}

package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class ee extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f163965d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ge geVar) {
        super(0);
        this.f163965d = geVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f163965d.f164005a.f219940f;
        if (view != null) {
            return (TextView) view.findViewById(R.id.okp);
        }
        return null;
    }
}

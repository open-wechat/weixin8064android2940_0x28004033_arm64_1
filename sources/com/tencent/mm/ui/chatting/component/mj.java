package com.tencent.mm.ui.chatting.component;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class mj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TranslateControllerView f187795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(TranslateControllerView translateControllerView) {
        super(0);
        this.f187795d = translateControllerView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f187795d.findViewById(R.id.bld);
    }
}

package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f101484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(MMActivity mMActivity) {
        super(0);
        this.f101484d = mMActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f101484d.findViewById(R.id.f39287hd);
    }
}

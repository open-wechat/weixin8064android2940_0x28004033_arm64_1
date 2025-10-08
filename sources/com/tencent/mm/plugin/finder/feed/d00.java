package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class d00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f100666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d00(MMActivity mMActivity) {
        super(0);
        this.f100666d = mMActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f100666d.findViewById(R.id.f39287hd);
    }
}

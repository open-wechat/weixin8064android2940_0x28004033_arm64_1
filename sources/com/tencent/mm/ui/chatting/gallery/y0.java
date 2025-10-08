package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class y0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f189538a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f189539b;

    public y0(boolean z16, Context context) {
        this.f189538a = z16;
        this.f189539b = context;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        if (this.f189538a && str == null) {
            Context context = this.f189539b;
            context.getString(R.string.f47105c61, context.getString(R.string.k7a));
        }
    }
}

package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f188785d;

    public a1(Context context) {
        this.f188785d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f188785d;
        tw4.u7.i(context, context.getString(R.string.nan), R.raw.icons_filled_done);
    }
}

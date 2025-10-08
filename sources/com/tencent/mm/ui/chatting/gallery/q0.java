package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f189264d;

    public q0(Context context) {
        this.f189264d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f189264d;
        tw4.u7.i(context, context.getString(R.string.nan), R.raw.icons_filled_done);
    }
}

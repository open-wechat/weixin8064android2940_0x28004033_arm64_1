package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f190009d;

    public t0(u1 u1Var) {
        this.f190009d = u1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f190009d.f190017f;
        co.a.makeText(context, context.getString(R.string.i88), 1).show();
    }
}

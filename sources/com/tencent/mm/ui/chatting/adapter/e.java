package com.tencent.mm.ui.chatting.adapter;

import android.content.res.Resources;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.mg;
import hx4.j1;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f186755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f186756e;

    public e(k kVar, i8 i8Var) {
        this.f186755d = kVar;
        this.f186756e = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        nx4.c cVar = this.f186755d.I;
        if (cVar == null) {
            return;
        }
        ((mg) ((j1) cVar.f315255c.a(j1.class))).i0(this.f186756e, "");
    }
}

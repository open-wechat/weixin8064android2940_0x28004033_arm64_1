package com.tencent.mm.roomsdk.model.factory;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.app.b0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;
import rg0.j1;
import s53.f0;
import s53.i0;
import tw4.e1;

/* loaded from: classes7.dex */
public class f extends a {

    /* renamed from: f */
    public i0 f181779f;

    /* renamed from: g */
    public boolean f181780g = false;

    /* renamed from: h */
    public final IListener f181781h = new RoomOpLogCallbackFactory$1(this, b0.f50648d);

    /* renamed from: i */
    public final f0 f181782i = new e(this);

    public f(boolean z16) {
        this.f181768a = z16;
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void a() {
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).p(this.f181779f);
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).o(this.f181779f.b(), this.f181782i);
        this.f181781h.dead();
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void b() {
        m2.j("MicroMsg.RoomCallbackFactory", "request oplog %s", this.f181779f);
        if (this.f181769b != null || this.f181770c != null || this.f181771d != null) {
            this.f181781h.alive();
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).b(this.f181779f.b(), this.f181782i);
        }
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(this.f181779f);
    }

    @Override // com.tencent.mm.roomsdk.model.factory.a
    public void c(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        this.f181772e = e1.P(context, str, str2, z16, z17, onCancelListener);
        b();
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ua implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f192788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192789b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f192790c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192792e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ss f192793f;

    public ua(boolean z16, rn0.q qVar, View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        this.f192788a = z16;
        this.f192789b = qVar;
        this.f192790c = view;
        this.f192791d = cVar;
        this.f192792e = i8Var;
        this.f192793f = ssVar;
    }

    @Override // i40.f0
    public void fail() {
        boolean z16 = this.f192788a;
        nx4.c cVar = this.f192791d;
        if (!z16) {
            tw4.u7.makeText(cVar.g(), R.string.ggb, 0).show();
            return;
        }
        h2.e0(this.f192789b, this.f192790c, cVar, this.f192792e, this.f192793f);
    }

    @Override // i40.f0
    public void success() {
    }
}

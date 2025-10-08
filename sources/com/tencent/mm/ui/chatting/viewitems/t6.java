package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import org.json.JSONException;
import wq4.nm2;

/* loaded from: classes7.dex */
public class t6 implements pp2.x5 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192637a;

    /* renamed from: b */
    public final /* synthetic */ nm2 f192638b;

    public t6(u6 u6Var, com.tencent.mm.storage.i8 i8Var, nm2 nm2Var) {
        this.f192637a = i8Var;
        this.f192638b = nm2Var;
    }

    @Override // pp2.x5
    public void a(int i16, View view) throws JSONException {
        x6.b(view.getContext(), this.f192637a, this.f192638b);
    }
}

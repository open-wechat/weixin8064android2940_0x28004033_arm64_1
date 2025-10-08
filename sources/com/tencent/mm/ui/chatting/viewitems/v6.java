package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import org.json.JSONException;
import wq4.nm2;

/* loaded from: classes7.dex */
public class v6 implements pp2.x5 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192850a;

    /* renamed from: b */
    public final /* synthetic */ nm2 f192851b;

    public v6(w6 w6Var, com.tencent.mm.storage.i8 i8Var, nm2 nm2Var) {
        this.f192850a = i8Var;
        this.f192851b = nm2Var;
    }

    @Override // pp2.x5
    public void a(int i16, View view) throws JSONException {
        x6.b(view.getContext(), this.f192850a, this.f192851b);
    }
}

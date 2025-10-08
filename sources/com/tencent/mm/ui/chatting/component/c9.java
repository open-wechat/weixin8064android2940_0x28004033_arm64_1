package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class c9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d9 f187169d;

    public c9(d9 d9Var) {
        this.f187169d = d9Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        d9 d9Var = this.f187169d;
        d9Var.f187257c.p0(d9Var.f187255a, d9Var.f187256b, new ArrayList());
        com.tencent.mm.sdk.platformtools.x3.h(new b9(this));
    }

    public String toString() {
        return super.toString() + "|getContactCallBack";
    }
}

package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class v0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f189416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f189417e;

    public v0(List list, Context context) {
        this.f189416d = list;
        this.f189417e = context;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        List<com.tencent.mm.storage.i8> list = this.f189416d;
        boolean z16 = false;
        boolean z17 = list.size() <= 1;
        for (com.tencent.mm.storage.i8 i8Var : list) {
            boolean zO = n0.O(i8Var);
            Context context = this.f189417e;
            boolean zL = zO ? n0.l(context, i8Var, z17) : n0.j(context, i8Var, z17);
            if (!z16 && zL) {
                z16 = true;
            }
        }
        if (z17) {
            return "";
        }
        if (z16) {
            return "Success";
        }
        return null;
    }
}

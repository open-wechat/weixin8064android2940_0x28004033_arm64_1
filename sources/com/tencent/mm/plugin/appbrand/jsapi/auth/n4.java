package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.graphics.drawable.Drawable;
import java.util.LinkedList;
import wq4.js3;
import wq4.ri6;
import wq4.si6;

/* loaded from: classes8.dex */
public final class n4 implements ie.i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ js3 f75186d;

    public n4(js3 js3Var) {
        this.f75186d = js3Var;
    }

    @Override // ie.i
    public Drawable i7() {
        return null;
    }

    @Override // ie.i
    public void y1(ie.h callback) {
        LinkedList linkedList;
        si6 si6Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        ri6 ri6Var = this.f75186d.f402669q;
        String str = (ri6Var == null || (linkedList = ri6Var.f409084d) == null || (si6Var = (si6) linkedList.peekFirst()) == null) ? null : si6Var.f409893f;
        if (str == null || str.length() == 0) {
            callback.a(null);
        } else {
            wt0.d0.f417016a.m(new m4(callback), str, null);
        }
    }

    @Override // ie.i
    public String zg() {
        LinkedList linkedList;
        si6 si6Var;
        ri6 ri6Var = this.f75186d.f402669q;
        if (ri6Var == null || (linkedList = ri6Var.f409084d) == null || (si6Var = (si6) linkedList.peekFirst()) == null) {
            return null;
        }
        return si6Var.f409892e;
    }
}

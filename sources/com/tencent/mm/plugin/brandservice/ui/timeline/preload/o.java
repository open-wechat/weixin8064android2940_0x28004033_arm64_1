package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.net.Uri;
import java.util.concurrent.ConcurrentHashMap;
import wq4.lz2;
import wq4.m96;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f89016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(kotlin.jvm.internal.h0 h0Var) {
        super(2);
        this.f89016d = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String path;
        String url = (String) obj;
        m96 tmpl = (m96) obj2;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(tmpl, "tmpl");
        mz2 mz2Var = new mz2();
        ConcurrentHashMap concurrentHashMap = d.f88843a;
        try {
            path = Uri.parse(vk4.i.h(url)).getPath();
        } catch (Exception unused) {
        }
        if (path == null) {
            path = "";
        }
        mz2Var.f405265d = path;
        mz2Var.f405266e = ((m96) this.f89016d.f292782d).f404792p;
        lz2 lz2Var = new lz2();
        lz2Var.f404521d = d.j(url);
        lz2Var.f404523f.add(mz2Var);
        return new lh4.a(lz2Var, mz2Var, null, 0, 0, false, lh4.a0.a(mz2Var.f405270i + '-' + mz2Var.f405266e), 60, null);
    }
}

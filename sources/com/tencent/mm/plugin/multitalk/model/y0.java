package com.tencent.mm.plugin.multitalk.model;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.ui.tools.ob;
import com.tencent.mm.ui.tools.pb;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkGroup f141399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f141400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f141401f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f141402g;

    public y0(v0 v0Var, MultiTalkGroup multiTalkGroup, Intent intent, String str) {
        this.f141402g = v0Var;
        this.f141399d = multiTalkGroup;
        this.f141400e = intent;
        this.f141401f = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        v0 v0Var = this.f141402g;
        com.tencent.mm.plugin.multitalk.ui.h hVar = v0Var.S;
        hVar.f141477x = this.f141399d;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = this.f141400e;
        kotlin.jvm.internal.o.g(intent, "intent");
        String toUser = this.f141401f;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        hVar.v(context, intent, 0L, 0, toUser, false);
        boolean z16 = pb.f197343a;
        pb.f197343a = true;
        ob observer = v0Var.Z;
        kotlin.jvm.internal.o.g(observer, "observer");
        ArrayList arrayList = (ArrayList) pb.f197344b;
        if (!arrayList.contains(observer)) {
            arrayList.add(observer);
        }
        v0Var.U(false);
    }
}

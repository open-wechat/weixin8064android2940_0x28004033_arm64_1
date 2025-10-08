package com.tencent.mm.ui.contact;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class p3 extends LinearLayout implements bu0.v {

    /* renamed from: d, reason: collision with root package name */
    public final Context f194142d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f194143e;

    /* renamed from: f, reason: collision with root package name */
    public List f194144f;

    /* renamed from: g, reason: collision with root package name */
    public Map f194145g;

    /* renamed from: h, reason: collision with root package name */
    public List f194146h;

    /* renamed from: i, reason: collision with root package name */
    public final o3 f194147i;

    public p3(Context context, o3 o3Var) {
        super(context);
        this.f194143e = null;
        this.f194142d = context;
        this.f194147i = o3Var;
        b();
    }

    @Override // bu0.v
    public void a(bu0.u uVar) {
        vj.o oVar = uVar.f17951c;
        if (oVar == null) {
            return;
        }
        if (oVar.P0()) {
            com.tencent.mm.sdk.platformtools.x3.h(new n3(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseBizView", "onEvent, not enterprise father", null);
        }
    }

    public void b() {
        ((rd5.t0) rd5.t0.f344539d).g(new m3(this));
    }

    public int getEnterpriseFriendCount() {
        List list = this.f194144f;
        if (list == null || this.f194146h == null) {
            return 0;
        }
        return list.size() + this.f194146h.size();
    }
}

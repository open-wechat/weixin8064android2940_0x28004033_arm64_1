package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class a0 implements de5.j {

    /* renamed from: d */
    public final /* synthetic */ c0 f140704d;

    public a0(c0 c0Var) {
        this.f140704d = c0Var;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "ILinkMemberMgr-mCheckMemberChangeTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        i4.INSTANCE.H(new z(this));
    }
}

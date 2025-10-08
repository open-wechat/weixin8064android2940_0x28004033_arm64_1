package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class g2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ b f90474a;

    /* renamed from: b */
    public final /* synthetic */ boolean f90475b;

    /* renamed from: c */
    public final /* synthetic */ o2 f90476c;

    public g2(o2 o2Var, b bVar, boolean z16) {
        this.f90476c = o2Var;
        this.f90474a = bVar;
        this.f90475b = z16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f90476c.m(new f2(this, i16, i17, oVar, str));
    }
}

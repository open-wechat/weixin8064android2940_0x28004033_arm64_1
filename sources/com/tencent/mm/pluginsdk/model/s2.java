package com.tencent.mm.pluginsdk.model;

/* loaded from: classes10.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f179148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f179149e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f179150f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(kotlin.jvm.internal.c0 c0Var, String str, Object obj) {
        super(1);
        this.f179148d = c0Var;
        this.f179149e = str;
        this.f179150f = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f179148d.f292771d = ((Boolean) obj).booleanValue();
        fs4.d0.f233201a.d(this.f179149e);
        Object obj2 = this.f179150f;
        synchronized (obj2) {
            try {
                obj2.notifyAll();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImportVideoTransfer", e16, "", new Object[0]);
            }
        }
        return oh5.f0.f319900a;
    }
}

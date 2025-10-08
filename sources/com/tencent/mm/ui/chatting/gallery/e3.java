package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f188879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(h3 h3Var) {
        super(2);
        this.f188879d = h3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        h3 h3Var = this.f188879d;
        if (str == null || str2 == null) {
            h3Var.f188979a.f215235t.setVisibility(8);
        } else {
            h3Var.f188979a.f215235t.setVisibility(0);
        }
        h3Var.f188979a.f215233r.setText(str);
        h3Var.f188979a.f215234s.setText(str2);
        return oh5.f0.f319900a;
    }
}

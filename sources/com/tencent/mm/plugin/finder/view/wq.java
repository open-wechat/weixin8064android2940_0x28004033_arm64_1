package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class wq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleTouchableLayout f125287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq(SimpleTouchableLayout simpleTouchableLayout) {
        super(0);
        this.f125287d = simpleTouchableLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SimpleTouchableLayout simpleTouchableLayout = this.f125287d;
        return new r0(simpleTouchableLayout.getContext(), new vq(simpleTouchableLayout), null, "MicroMsg.TouchableLayout#simultaneousLongPressDetector");
    }
}

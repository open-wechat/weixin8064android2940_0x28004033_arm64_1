package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class m80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m80 f127092d = new m80();

    public m80() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getIsShouldPlayResume()) {
            it.setIsShouldPlayResume(false);
        }
        return Boolean.FALSE;
    }
}

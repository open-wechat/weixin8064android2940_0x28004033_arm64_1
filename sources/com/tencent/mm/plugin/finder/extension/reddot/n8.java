package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes4.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f99946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(int[] iArr) {
        super(1);
        this.f99946d = iArr;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra ctrlInfo = (ra) obj;
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        int[] iArr = this.f99946d;
        return Boolean.valueOf(iArr == null || ph5.z.D(iArr, ctrlInfo.field_ctrInfo.f404135e));
    }
}

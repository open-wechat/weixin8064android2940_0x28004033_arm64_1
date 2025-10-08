package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes4.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f163777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(String str) {
        super(1);
        this.f163777d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b64.f item = (b64.f) obj;
        kotlin.jvm.internal.o.g(item, "item");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(item.field_StatusID, this.f163777d));
    }
}

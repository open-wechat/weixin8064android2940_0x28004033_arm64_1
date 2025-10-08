package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(2);
        this.f163955d = textStatusDoWhatActivityV2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String customIconId = (String) obj;
        String customStatusWord = (String) obj2;
        kotlin.jvm.internal.o.g(customIconId, "customIconId");
        kotlin.jvm.internal.o.g(customStatusWord, "customStatusWord");
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163955d;
        textStatusDoWhatActivityV2.getClass();
        textStatusDoWhatActivityV2.f163603m = customStatusWord;
        TextStatusDoWhatActivityV2.O6(this.f163955d, customIconId, false, false, 6, null);
        return oh5.f0.f319900a;
    }
}

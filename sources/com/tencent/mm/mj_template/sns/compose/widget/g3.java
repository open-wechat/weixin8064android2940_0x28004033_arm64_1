package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes3.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g3 f65861d = new g3();

    public g3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        StringBuilder sb6 = new StringBuilder("@@@loading_more_template_placeholder_item_last@@@_");
        long j16 = d1.f65814a;
        d1.f65814a = 1 + j16;
        sb6.append(j16);
        return sb6.toString();
    }
}

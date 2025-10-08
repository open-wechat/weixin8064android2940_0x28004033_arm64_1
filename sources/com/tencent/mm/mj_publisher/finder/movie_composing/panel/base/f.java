package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import java.util.Iterator;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseComposingPanel f65153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BaseComposingPanel baseComposingPanel) {
        super(2);
        this.f65153d = baseComposingPanel;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        BaseComposingPanel baseComposingPanel = this.f65153d;
        Iterator it = baseComposingPanel.f65127i.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(fFloatValue, fFloatValue2, baseComposingPanel);
        }
        return f0.f319900a;
    }
}

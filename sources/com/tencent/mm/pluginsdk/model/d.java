package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f178973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(3);
        this.f178973d = fVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (x8.K0((String) obj2)) {
            f fVar = this.f178973d;
            fVar.b();
            if (zBooleanValue) {
                int i16 = fVar.f179002a;
                if (i16 == 4) {
                    z.f179182a.s(13L);
                } else if (i16 == 8) {
                    z.f179182a.s(14L);
                } else if (i16 == 9) {
                    z.f179182a.s(15L);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

package mi3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f305529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(2);
        this.f305529d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iRound;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        l lVar = this.f305529d;
        fn0.b bVar = lVar.f305538o;
        if (bVar != null) {
            float f16 = bVar.f231927e - bVar.f231926d;
            float f17 = (fFloatValue2 - fFloatValue) * f16;
            RecordConfigProvider recordConfigProvider = lVar.f305539p;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            int i16 = recordConfigProvider.f146471w + 250;
            fn0.b bVar2 = lVar.f305538o;
            kotlin.jvm.internal.o.d(bVar2);
            int i17 = bVar2.f231927e;
            if (i16 > i17) {
                i16 = i17;
            }
            float f18 = f17 - i16;
            if (f18 < 0.0f) {
                f18 = 0.0f;
            }
            int i18 = ((int) f18) / 2;
            iRound = (Math.round(f16 * fFloatValue2) - i18) - (Math.round(fFloatValue * f16) + i18);
        } else {
            iRound = 0;
        }
        return Integer.valueOf(iRound);
    }
}

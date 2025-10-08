package i74;

import android.media.AudioDeviceInfo;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f268099d;

    /* renamed from: e, reason: collision with root package name */
    public Object f268100e;

    /* renamed from: f, reason: collision with root package name */
    public Object f268101f;

    /* renamed from: g, reason: collision with root package name */
    public int f268102g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TingAudioPushConfigLogic f268103h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AudioDeviceInfo[] f268104i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TingAudioPushConfigLogic tingAudioPushConfigLogic, AudioDeviceInfo[] audioDeviceInfoArr, Continuation continuation) {
        super(2, continuation);
        this.f268103h = tingAudioPushConfigLogic;
        this.f268104i = audioDeviceInfoArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f268103h, this.f268104i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        TingAudioPushConfigLogic tingAudioPushConfigLogic;
        kotlinx.coroutines.sync.d dVar;
        AudioDeviceInfo[] audioDeviceInfoArr;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268102g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TingAudioPushConfigLogic tingAudioPushConfigLogic2 = this.f268103h;
            kotlinx.coroutines.sync.d dVar2 = tingAudioPushConfigLogic2.f164642J;
            this.f268099d = dVar2;
            AudioDeviceInfo[] audioDeviceInfoArr2 = this.f268104i;
            this.f268100e = audioDeviceInfoArr2;
            this.f268101f = tingAudioPushConfigLogic2;
            this.f268102g = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar2;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            tingAudioPushConfigLogic = tingAudioPushConfigLogic2;
            dVar = kVar;
            audioDeviceInfoArr = audioDeviceInfoArr2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tingAudioPushConfigLogic = (TingAudioPushConfigLogic) this.f268101f;
            audioDeviceInfoArr = (AudioDeviceInfo[]) this.f268100e;
            dVar = (kotlinx.coroutines.sync.d) this.f268099d;
            ResultKt.throwOnFailure(obj);
        }
        if (audioDeviceInfoArr != null) {
            try {
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 8) {
                        CharSequence productName = audioDeviceInfo.getProductName();
                        kotlin.jvm.internal.o.f(productName, "getProductName(...)");
                        if (n0.y(productName, "car", true)) {
                            Integer num = new Integer(3);
                            int i17 = TingAudioPushConfigLogic.N;
                            tingAudioPushConfigLogic.e(num);
                        } else {
                            Integer num2 = new Integer(2);
                            int i18 = TingAudioPushConfigLogic.N;
                            tingAudioPushConfigLogic.e(num2);
                        }
                    }
                    if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11) {
                        Integer num3 = new Integer(1);
                        int i19 = TingAudioPushConfigLogic.N;
                        tingAudioPushConfigLogic.e(num3);
                    }
                }
            } catch (Throwable th6) {
                ((kotlinx.coroutines.sync.k) dVar).d(null);
                throw th6;
            }
        }
        ((kotlinx.coroutines.sync.k) dVar).d(null);
        return f0.f319900a;
    }
}

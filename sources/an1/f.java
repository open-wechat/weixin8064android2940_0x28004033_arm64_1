package an1;

import android.media.AudioRecord;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import ph5.v;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f4613d;

    /* renamed from: e */
    public final /* synthetic */ g f4614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f4614e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f4614e, continuation);
        fVar.f4613d = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f4613d;
        g gVar = this.f4614e;
        AudioRecord audioRecord = gVar.f4619e;
        f0 f0Var = f0.f319900a;
        if (audioRecord != null) {
            if (audioRecord.getState() != 1) {
                m2.e("ScreenCastDirectlyEncoder", "createRecorder-audio ar.state != STATE_INITIALIZED", null);
                return f0Var;
            }
            ie0.a.j(audioRecord, "com/tencent/mm/plugin/cast/encoder/ScreenCastDirectlyEncoder$startRecord$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/media/AudioRecord", "startRecording", "()V");
            ym1.a aVar2 = gVar.f4616b;
            int minBufferSize = AudioRecord.getMinBufferSize(aVar2.f437779b, aVar2.f437780c == 2 ? 12 : 16, 2);
            byte[] bArr = new byte[minBufferSize];
            while (true) {
                if (!y0.h(x0Var)) {
                    m2.j("ScreenCastDirectlyEncoder", "#createRecorder-audio launch job is end.", null);
                    break;
                }
                int i16 = audioRecord.read(bArr, 0, bArr.length);
                if (i16 < 0) {
                    m2.e("ScreenCastDirectlyEncoder", "#createRecorder-audio something wrong. readSize=" + i16, null);
                    break;
                }
                if (i16 > 0) {
                    gVar.f4617c.invoke(v.p(bArr, 0, i16));
                }
                bArr = new byte[minBufferSize];
            }
        }
        return f0Var;
    }
}

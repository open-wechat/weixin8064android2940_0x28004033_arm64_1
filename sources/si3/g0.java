package si3;

import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f356559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f356560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f356561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f356562g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i16, n0 n0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f356560e = i16;
        this.f356561f = n0Var;
        this.f356562g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f356560e, this.f356561f, this.f356562g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalStateException {
        Boolean bool;
        boolean z16;
        RecordConfigProvider recordConfigProvider;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356559d;
        n0 n0Var = this.f356561f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("angel >> ");
            int i17 = this.f356560e;
            sb6.append(i17);
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", sb6.toString(), null);
            yf.e eVar = yf.e.H264;
            yf.a aVar2 = yf.a.MPEG4AAC;
            yf.d dVar = yf.d.MP4;
            t0 t0Var = n0Var.f356601o;
            MJRecordingSettings mJRecordingSettings = new MJRecordingSettings(eVar, aVar2, dVar, t0Var.f356632a, t0Var.f356634c, t0Var.f356635d, t0Var.f356636e);
            mJRecordingSettings.f29608m = i17;
            if (n0Var.f356608v) {
                mJRecordingSettings.f29606k = com.tencent.maas.instamovie.d.Disabled;
            }
            zj0.p0 p0Var = n0Var.f356595f;
            if (p0Var == null) {
                bool = null;
                m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "startRecord >> " + bool, null);
                if ((n0Var.f356597h == 1 || n0Var.f356598i != null) && !(z16 = n0Var.f356608v) && !z16 && (recordConfigProvider = n0Var.f356600n) != null) {
                    VideoTransPara videoTransPara = recordConfigProvider.f146462n;
                    s0 s0Var = new s0(new a(videoTransPara.f66761o, videoTransPara.f66762p));
                    n0Var.f356609w = s0Var;
                    s0Var.a(new f0(n0Var));
                    m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "startAudioRecord", null);
                }
                return oh5.f0.f319900a;
            }
            this.f356559d = 1;
            obj = p0Var.C(this.f356562g, mJRecordingSettings, null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        bool = (Boolean) obj;
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "startRecord >> " + bool, null);
        if (n0Var.f356597h == 1) {
            VideoTransPara videoTransPara2 = recordConfigProvider.f146462n;
            s0 s0Var2 = new s0(new a(videoTransPara2.f66761o, videoTransPara2.f66762p));
            n0Var.f356609w = s0Var2;
            s0Var2.a(new f0(n0Var));
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "startAudioRecord", null);
        } else {
            VideoTransPara videoTransPara22 = recordConfigProvider.f146462n;
            s0 s0Var22 = new s0(new a(videoTransPara22.f66761o, videoTransPara22.f66762p));
            n0Var.f356609w = s0Var22;
            s0Var22.a(new f0(n0Var));
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "startAudioRecord", null);
        }
        return oh5.f0.f319900a;
    }
}

package sy3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f359606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f359606d = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        i iVar = new i(this.f359606d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NoSuchAlgorithmException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j jVar = this.f359606d;
        int i16 = Integer.parseInt(wk5.i0.t(j.a(jVar), "Locall_path", "", false, 4, null));
        m2.j("MicroMag.BackgroundVideoFinishUploader", "clearFakeVideo: " + j.a(jVar) + ", " + i16, null);
        h2 h2VarMc = l4.mc();
        String strZ = pw3.x0.Z(j.a(jVar));
        String strD0 = pw3.x0.d0(j.a(jVar));
        String strE0 = pw3.x0.e0(j.a(jVar));
        String strB0 = pw3.x0.b0(j.a(jVar));
        String strX1 = h2VarMc.X1(j.a(jVar));
        kotlin.jvm.internal.o.f(strX1, "getMediaPath(...)");
        w6.h(strX1 + strZ);
        w6.h(strX1 + strD0);
        w6.h(strX1 + strE0);
        w6.h(strX1 + strB0);
        m2.j("MicroMag.BackgroundVideoFinishUploader", "clearFakeVideo >> cntPath: " + strX1 + ", newMediaName: " + strZ + ", newThumbMediaName: " + strD0 + ", newGridMediaName: " + strE0 + ", newSightMediaName: " + strB0, null);
        SnsMethodCalculate.markStartTimeMs("deleteByLocalMediaId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append((long) i16);
        h2VarMc.f156285d.delete("SnsMedia", "local_id=?", new String[]{sb6.toString()});
        SnsMethodCalculate.markEndTimeMs("deleteByLocalMediaId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFinishUploader$clearFakeVideo$1");
        return f0Var;
    }
}

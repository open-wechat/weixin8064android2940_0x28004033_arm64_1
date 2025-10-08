package xq0;

import android.content.Context;
import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.c40;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class h6 extends vh5.l implements di5.q {

    /* renamed from: d */
    public int f426401d;

    /* renamed from: e */
    public /* synthetic */ Object f426402e;

    /* renamed from: f */
    public /* synthetic */ Object f426403f;

    /* renamed from: g */
    public final /* synthetic */ RecordConfigProvider f426404g;

    /* renamed from: h */
    public final /* synthetic */ ShootComposingPluginLayout f426405h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(RecordConfigProvider recordConfigProvider, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(3, continuation);
        this.f426404g = recordConfigProvider;
        this.f426405h = shootComposingPluginLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        h6 h6Var = new h6(this.f426404g, this.f426405h, (Continuation) obj3);
        h6Var.f426402e = (String) obj;
        h6Var.f426403f = (cr0.j) obj2;
        return h6Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String resultMediaFilePath;
        Object objE;
        cr0.j jVar;
        com.tencent.mm.protobuf.g gVarB;
        MJTime mJTime;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426401d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            resultMediaFilePath = (String) this.f426402e;
            cr0.j jVar2 = (cr0.j) this.f426403f;
            ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
            kotlin.jvm.internal.o.g(resultMediaFilePath, "resultMediaFilePath");
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            m7Var.Na("Completed", resultMediaFilePath);
            m7Var.lb(9);
            qq1.c cVar = qq1.c.MainUI;
            m7Var.hb(30097);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapDa = m7Var.da();
            mapDa.put("view_id", "sc_asset_generate_complete");
            ((kq1.a) vVar).Qb("sc_asset_generate_complete", null, mapDa, 6, false);
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("SCAssetGenerateToPost", "MJShootComposing", m7Var.ma(), 0);
            StringBuilder sb6 = new StringBuilder("jump2VideoPostPageForMaterialImportPreview: cover start time: ");
            MJTime mJTime2 = jVar2.f205497g;
            sb6.append(mJTime2 != null ? new Double(mJTime2.toSeconds()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", sb6.toString(), null);
            hi3.k kVar = hi3.k.f261943a;
            kVar.b(ph5.b0.c(resultMediaFilePath), 4, true);
            this.f426402e = resultMediaFilePath;
            this.f426403f = jVar2;
            this.f426401d = 1;
            objE = kVar.e(this);
            if (objE == aVar) {
                return aVar;
            }
            jVar = jVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (cr0.j) this.f426403f;
            resultMediaFilePath = (String) this.f426402e;
            ResultKt.throwOnFailure(obj);
            objE = obj;
        }
        ByteBuffer byteBuffer = (ByteBuffer) objE;
        if (byteBuffer != null) {
            byte[] bArr = new byte[byteBuffer.capacity()];
            byteBuffer.rewind();
            byteBuffer.get(bArr);
            gVarB = com.tencent.mm.protobuf.g.b(bArr);
        } else {
            gVarB = null;
        }
        hi3.k.f261943a.d();
        vt2 vt2Var = jVar.f205494d;
        MJRecordingFinishInfo mJRecordingFinishInfo = jVar.f205493c;
        Number num = (mJRecordingFinishInfo == null || (mJTime = mJRecordingFinishInfo.f29332c) == null) ? new Integer(0) : new Double(mJTime.toMilliseconds());
        zn0.c cVar2 = new zn0.c();
        long jLongValue = num.longValue();
        RecordConfigProvider configProvider = this.f426404g;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        c40 c40VarA = qq0.b.f338873a.a(resultMediaFilePath, resultMediaFilePath, ao0.k0.b(configProvider, jLongValue, false));
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (c40VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingPluginLayout", "jump2VideoPostPageForMaterialImportPreview: compositionInfo == null", null);
            return f0Var;
        }
        yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(0));
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426405h;
        RecordConfigProvider recordConfigProvider = this.f426404g;
        MJCamMusicDesc mJCamMusicDesc = shootComposingPluginLayout.f65472v.Q;
        cVar2.b(shootComposingPluginLayout.N0(recordConfigProvider, mJCamMusicDesc != null ? mJCamMusicDesc.getMusicID() : null, this.f426405h.f65472v.R));
        zn0.f fVar = new zn0.f(resultMediaFilePath, c40VarA);
        Context context = this.f426405h.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        cVar2.a(context, num.doubleValue(), this.f426404g, vt2Var, false, fVar, jVar.f205497g, null, null, null, null, null, gVarB);
        bv4.m mVarC = bv4.n0.c(m00.k0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        bv4.m mVarC2 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        if (ap.n0.b((ap.i) mVarC2)) {
            bv4.m mVarC3 = bv4.n0.c(jb0.v.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((f12.o2) ((jb0.v) mVarC3)).Ia(resultMediaFilePath);
        }
        return f0Var;
    }
}

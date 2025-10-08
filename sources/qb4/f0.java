package qb4;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f335270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ lt2.f f335271g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f335272h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f335273i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f335274m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f335275n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, String str, lt2.f fVar, String[] strArr, ArrayList arrayList, ArrayList arrayList2, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Continuation continuation) {
        super(2, continuation);
        this.f335269e = multiVideoFullScreenPluginLayout;
        this.f335270f = str;
        this.f335271g = fVar;
        this.f335272h = strArr;
        this.f335273i = arrayList;
        this.f335274m = arrayList2;
        this.f335275n = captureDataManager$CaptureVideoNormalModel;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f335269e, this.f335270f, this.f335271g, this.f335272h, this.f335273i, this.f335274m, this.f335275n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335268d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335269e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = multiVideoFullScreenPluginLayout.f165789w;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            AudioCacheInfo audioCacheInfo = kVar.f335321r;
            FinderObject finderObject = audioCacheInfo != null ? audioCacheInfo.f146513y : null;
            if (finderObject != null) {
                this.f335268d = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new h(this.f335270f, finderObject, kVar, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            gi3.e.f247261c.d(true, yi3.h.f437076a.l());
            int i17 = MultiVideoFullScreenPluginLayout.M1;
            multiVideoFullScreenPluginLayout.G(1L);
            this.f335269e.A(this.f335271g, this.f335272h, this.f335273i, this.f335274m, this.f335275n, 0);
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.MultiVideoFullScreenPluginLayout", "appendFinderMusicInfo fail, return", null);
            multiVideoFullScreenPluginLayout.B.z();
            return f0Var;
        }
        gi3.e.f247261c.d(true, yi3.h.f437076a.l());
        int i172 = MultiVideoFullScreenPluginLayout.M1;
        multiVideoFullScreenPluginLayout.G(1L);
        this.f335269e.A(this.f335271g, this.f335272h, this.f335273i, this.f335274m, this.f335275n, 0);
        return f0Var;
    }
}

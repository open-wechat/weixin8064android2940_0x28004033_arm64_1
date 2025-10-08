package qb4;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f335296d;

    /* renamed from: e, reason: collision with root package name */
    public int f335297e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335298f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335299g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f335300h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.q f335301i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, kotlin.jvm.internal.h0 h0Var, String str, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f335298f = multiVideoFullScreenPluginLayout;
        this.f335299g = h0Var;
        this.f335300h = str;
        this.f335301i = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f335298f, this.f335299g, this.f335300h, this.f335301i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.jvm.internal.h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335297e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        kotlin.jvm.internal.h0 h0Var2 = this.f335299g;
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335298f;
        boolean z16 = true;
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
                this.f335296d = h0Var2;
                this.f335297e = 1;
                obj = kotlinx.coroutines.l.g(p1.f293216c, new h(this.f335300h, finderObject, kVar, null), this);
                if (obj == aVar) {
                    return aVar;
                }
                h0Var = h0Var2;
            }
            String str = (String) h0Var2.f292782d;
            int i17 = MultiVideoFullScreenPluginLayout.M1;
            multiVideoFullScreenPluginLayout.z(str, this.f335301i);
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h0Var = (kotlin.jvm.internal.h0) this.f335296d;
        ResultKt.throwOnFailure(obj);
        h0Var.f292782d = obj;
        CharSequence charSequence = (CharSequence) h0Var2.f292782d;
        if (charSequence != null && charSequence.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.MultiVideoFullScreenPluginLayout", "appendFinderMusicInfo fail, return", null);
            multiVideoFullScreenPluginLayout.B.z();
            return f0Var;
        }
        String str2 = (String) h0Var2.f292782d;
        int i172 = MultiVideoFullScreenPluginLayout.M1;
        multiVideoFullScreenPluginLayout.z(str2, this.f335301i);
        return f0Var;
    }
}

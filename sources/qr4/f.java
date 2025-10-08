package qr4;

import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import di5.p;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import l65.j;
import l65.r;
import l65.w;
import oh5.f0;
import th5.n;
import um0.q;
import vh5.l;

/* loaded from: classes13.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f339417d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339418e;

    /* renamed from: f, reason: collision with root package name */
    public int f339419f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l53.d f339420g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l53.e f339421h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l53.d dVar, l53.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f339420g = dVar;
        this.f339421h = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f339420g, this.f339421h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339419f;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        l53.d dVar = this.f339420g;
        this.f339417d = dVar;
        l53.e eVar = this.f339421h;
        this.f339418e = eVar;
        this.f339419f = 1;
        n nVar = new n(uh5.f.b(this));
        ArrayList arrayList = new ArrayList();
        for (MediaSingleInfo mediaSingleInfo : dVar.f296030a) {
            if (e.f339416a[mediaSingleInfo.f139835d.ordinal()] == 1) {
                j jVar = new j(mediaSingleInfo.f139836e, 2);
                jVar.f(1.0f);
                jVar.e(mediaSingleInfo.f139837f.f139826d);
                jVar.d(Math.min(mediaSingleInfo.f139837f.f139827e, jVar.f296195j));
                jVar.c(0L);
                jVar.b(jVar.f296192g - jVar.f296191f);
                arrayList.add(jVar);
            }
        }
        w wVar = new w(arrayList);
        VideoTransPara videoTransPara = eVar.f296032a;
        wVar.f296264k = new m65.b(new pr4.b(videoTransPara.f66761o, videoTransPara.f66762p));
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(((j) arrayList.get(0)).f296186a, true);
        if (bVarC == null) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(l53.h.f296035d, -1, "remux error", null, 8, null)));
        } else {
            int i17 = bVarC.f152643n;
            int i18 = (i17 == 0 || i17 == 180) ? bVarC.f152632c : bVarC.f152633d;
            int i19 = (i17 == 0 || i17 == 180) ? bVarC.f152633d : bVarC.f152632c;
            wVar.m(i18, i19);
            wVar.n(new Rect(0, 0, i18, i19));
            wVar.e(true);
            VideoTransPara videoTransPara2 = eVar.f296032a;
            r rVar = new r(new Size(videoTransPara2.f66753d, videoTransPara2.f66754e), videoTransPara2.f66756g, videoTransPara2.f66755f, videoTransPara2.f66759m, videoTransPara2.f66760n, videoTransPara2.f66761o, videoTransPara2.f66762p, true, ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mediacodec_level_limit, true), false, false, 0, null, 6144, null);
            String src = ((j) arrayList.get(0)).f296186a;
            o.g(src, "src");
            q qVarA = um0.r.f374280a.a(src);
            if (qVarA != null) {
                rVar.f296236n = qVarA.f374276a;
                rVar.f296237o = qVarA.f374277b;
                rVar.f296238p = qVarA.f374278c;
            }
            d dVar2 = new d(SystemClock.elapsedRealtime(), new c0(), wVar, nVar);
            String strB = eVar.b();
            o.d(strB);
            w.f(wVar, strB, rVar, true, dVar2, null, 16, null);
        }
        Object objA = nVar.a();
        uh5.a aVar2 = uh5.a.f373049d;
        return objA == aVar ? aVar : objA;
    }
}

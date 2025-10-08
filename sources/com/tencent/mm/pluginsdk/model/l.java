package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import vj.ma;
import wq4.hj;

/* loaded from: classes6.dex */
public final class l implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f179062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.wx_extension.v f179063b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f179064c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179065d;

    public l(kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ipcinvoker.wx_extension.v vVar, Continuation continuation, int i16) {
        this.f179062a = c0Var;
        this.f179063b = vVar;
        this.f179064c = continuation;
        this.f179065d = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "getBizFinderLives callback " + i16 + ", " + i17, null);
        kotlin.jvm.internal.c0 c0Var = this.f179062a;
        if (c0Var.f292771d) {
            return;
        }
        boolean z16 = true;
        c0Var.f292771d = true;
        com.tencent.mm.ipcinvoker.wx_extension.v vVar = this.f179063b;
        if (vVar != null) {
            vVar.a(i17, i17, str, rr5);
        }
        Continuation continuation = this.f179064c;
        try {
            if (i16 != 0 || i17 != 0) {
                z.f179182a.s(2L);
                continuation.resumeWith(Result.m311constructorimpl(null));
                return;
            }
            z zVar = z.f179182a;
            zVar.s(1L);
            com.tencent.mm.protobuf.f fVar = rr5.f66621b.f66604a;
            if (!(fVar instanceof hj)) {
                continuation.resumeWith(Result.m311constructorimpl(null));
                return;
            }
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizFinderLiveResp");
            hj hjVar = (hj) fVar;
            LinkedList linkedList = hjVar.f400818d;
            if (ma.a()) {
                r4 r4VarM = r4.M("brandService");
                if (r4VarM == null || r4VarM.n("BizTimeLineFinderLiveStatus", 1) != 0) {
                    z16 = false;
                }
                if (z16) {
                    linkedList.clear();
                }
            }
            StringBuilder sb6 = new StringBuilder("getBizFinderLives card scene = ");
            sb6.append(this.f179065d);
            sb6.append(" size=");
            sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
            sb6.append(" interval=");
            sb6.append(hjVar.f400821g);
            sb6.append(" funcFlag=");
            sb6.append(hjVar.f400823i);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", sb6.toString(), null);
            com.tencent.mm.protobuf.g gVar = hjVar.f400819e;
            if (gVar != null && gVar.f181696a.length > 0) {
                zVar.g().D("FinderLiveBuffer", hjVar.f400819e.g());
            }
            continuation.resumeWith(Result.m311constructorimpl(hjVar));
        } catch (Exception e16) {
            z.f179182a.s(3L);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFinderLiveLogic", "callback ex " + e16.getMessage(), null);
        }
    }
}

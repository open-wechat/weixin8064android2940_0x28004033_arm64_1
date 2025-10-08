package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ad2;
import wq4.vq0;
import wq4.wm0;

/* loaded from: classes2.dex */
public final class ua extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f98988d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f98989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f98990f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f98991g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98992h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MMActivity f98993i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98994m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(List list, int i16, BaseFinderFeed baseFinderFeed, MMActivity mMActivity, c75.s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f98990f = list;
        this.f98991g = i16;
        this.f98992h = baseFinderFeed;
        this.f98993i = mMActivity;
        this.f98994m = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ua uaVar = new ua(this.f98990f, this.f98991g, this.f98992h, this.f98993i, this.f98994m, continuation);
        uaVar.f98989e = obj;
        return uaVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ua) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        kotlinx.coroutines.x0 x0Var;
        Object objA;
        Object next;
        LinkedList list;
        Object next2;
        long jOptLong;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f98988d;
        BaseFinderFeed baseFinderFeed = this.f98992h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f98989e;
            wm0 wm0VarCe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ce();
            bv4.m mVarC = bv4.n0.c(dz0.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qp2.j jVarWd = dz0.qa.wd((dz0.qa) mVarC, this.f98990f, 0, 0, this.f98991g, null, null, null, null, 0, baseFinderFeed.getProductExtra(), wm0VarCe, new Integer(com.tencent.mm.plugin.finder.assist.n3.f96932a.b(wm0VarCe, 1.0E-5f, new Integer(68109), 0)), "Finder.FeedFullConvert_openProductIfNeeded", ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(this.f98993i), null, 16886, null);
            this.f98989e = x0Var;
            this.f98988d = 1;
            objA = ch0.h.a(jVarWd, 0L, null, this, 3, null);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f98989e;
            ResultKt.throwOnFailure(obj);
            x0Var = x0Var2;
            objA = obj;
        }
        vq0 vq0Var = (vq0) objA;
        if (kotlinx.coroutines.y0.h(x0Var)) {
            LinkedList list2 = vq0Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getObject_async_info_map(...)");
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ad2) next).getLong(0) == baseFinderFeed.getItemId()) {
                    break;
                }
            }
            ad2 ad2Var = (ad2) next;
            if (ad2Var != null && (list = ad2Var.getList(11)) != null) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (((FinderJumpInfo) next2).getBusiness_type() == 1) {
                        break;
                    }
                }
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) next2;
                if (finderJumpInfo != null) {
                    try {
                        String ext_info = finderJumpInfo.getExt_info();
                        if (ext_info == null) {
                            ext_info = "";
                        }
                        jOptLong = new JSONObject(ext_info).optLong("product_id", -1L);
                    } catch (Exception unused) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "parse ext_info failed", null);
                        jOptLong = -1;
                    }
                    if (jOptLong != baseFinderFeed.getAutoShowProductId()) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "get productId " + jOptLong + " does not match " + baseFinderFeed.getAutoShowProductId(), null);
                    } else {
                        baseFinderFeed.L0(-1L);
                        y42.l0 l0Var = new y42.l0(finderJumpInfo);
                        l0Var.f429616f = baseFinderFeed;
                        y42.t2 t2Var = y42.t2.f429717a;
                        c75.s0 s0Var = this.f98994m;
                        Context context = s0Var.f20431e;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        y42.t2.R(t2Var, context, l0Var, s0Var, 0, true, false, 8, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.live.viewmodel;

import android.graphics.Point;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.dq;
import com.tencent.mm.plugin.finder.live.widget.rp;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.a72;
import wq4.ex0;
import wq4.ji1;
import wq4.sw0;
import wq4.td2;
import x52.nl;
import y62.ag;

/* loaded from: classes3.dex */
public final class k7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110743d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f110744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w7 f110745f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f110746g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(w7 w7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f110745f = w7Var;
        this.f110746g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k7 k7Var = new k7(this.f110745f, this.f110746g, continuation);
        k7Var.f110744e = obj;
        return k7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Point point;
        Boolean boolValueOf;
        w4 w4Var;
        ag agVar;
        rp rpVar;
        int i16;
        sw0 sw0Var;
        String nickname;
        kotlinx.coroutines.flow.i2 i2Var;
        dq dqVar;
        kotlinx.coroutines.flow.i2 i2Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f110743d;
        w7 w7Var = this.f110745f;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.e1 e1VarB = kotlinx.coroutines.l.b((kotlinx.coroutines.x0) this.f110744e, kotlinx.coroutines.p1.f293216c, null, new j7(w7Var, null), 2, null);
            this.f110743d = 1;
            obj = ((kotlinx.coroutines.f1) e1VarB).f(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c6 c6Var = (c6) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "all upload end", null);
        if (c6Var != null) {
            w7Var.getClass();
            FinderMedia finderMedia = new FinderMedia();
            FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
            tb2.e eVar = w7Var.A;
            finderObjectDesc.setDescription((eVar == null || (i2Var2 = ((zd2.z0) eVar.a(zd2.z0.class)).f444370q) == null) ? null : (String) ((kotlinx.coroutines.flow.g3) i2Var2).getValue());
            finderObjectDesc.setMediaType(9);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = w7Var.f111027g;
            finderObjectDesc.setLocation((iVar == null || (dqVar = (dq) iVar.T0(dq.class)) == null) ? null : dqVar.P3());
            finderObjectDesc.setExtReading(new ex0());
            ji1 ji1Var = new ji1();
            String str = c6Var.f110534a;
            ji1Var.set(0, str);
            tb2.e eVar2 = w7Var.A;
            ji1Var.set(1, (eVar2 == null || (i2Var = ((zd2.z0) eVar2.a(zd2.z0.class)).f444371r) == null) ? null : (String) ((kotlinx.coroutines.flow.g3) i2Var).getValue());
            finderObjectDesc.setLiveDesc(ji1Var);
            finderMedia.setUrl(str);
            finderMedia.setMediaType(9);
            finderMedia.setThumbUrl(c6Var.f110535b);
            finderMedia.setVideoDuration(0);
            String filePath = c6Var.f110536c;
            if (com.tencent.mm.sdk.platformtools.x8.K0(filePath)) {
                point = w7Var.E3() != null ? new Point(300, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE) : null;
            } else {
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                kotlin.jvm.internal.o.g(filePath, "filePath");
                point = im2.e0.f270956a.h(filePath);
            }
            finderMedia.setWidth(point != null ? point.x : 0.0f);
            finderMedia.setHeight(point != null ? point.y : 0.0f);
            String str2 = c6Var.f110537d;
            finderMedia.setMd5sum(str2 == null ? "" : str2);
            finderMedia.setCoverUrl(str);
            finderObjectDesc.getMedia().add(finderMedia);
            zd2.l1 l1Var = (zd2.l1) nc.f334681a.i(zd2.l1.class);
            if (l1Var != null && (sw0Var = l1Var.f443920y) != null) {
                td2 td2Var = new td2();
                td2Var.set(0, Long.valueOf(sw0Var.getLong(0)));
                td2Var.set(1, sw0Var.getString(2));
                FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                    nickname = "";
                }
                td2Var.set(2, nickname);
                finderObjectDesc.setEvent(td2Var);
            }
            StringBuilder sb6 = new StringBuilder("desc coverUrl:");
            FinderMedia first = finderObjectDesc.getMedia().getFirst();
            sb6.append(first != null ? first.getCoverUrl() : null);
            sb6.append(",thumbUrl:");
            FinderMedia first2 = finderObjectDesc.getMedia().getFirst();
            sb6.append(first2 != null ? first2.getThumbUrl() : null);
            sb6.append(",md5:");
            sb6.append(str2);
            sb6.append(", selfContact.anchorFlag:");
            b32.s1 s1VarF3 = w7Var.F3();
            sb6.append(s1VarF3 != null ? Long.valueOf(s1VarF3.field_liveAnchorStatusFlag) : null);
            sb6.append(", selfContact.switchFlag:");
            b32.s1 s1VarF32 = w7Var.F3();
            sb6.append(s1VarF32 != null ? Long.valueOf(s1VarF32.field_liveSwitchFlag) : null);
            sb6.append(", linkMic:");
            tb2.e eVar3 = w7Var.A;
            if (eVar3 != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                boolValueOf = Boolean.valueOf(ah0.v.y(((zd2.v0) eVar3.a(zd2.v0.class)).f444195p, 64));
            } else {
                boolValueOf = null;
            }
            sb6.append(boolValueOf);
            sb6.append(", gift:");
            md2.k4 k4Var2 = md2.k4.f304092a;
            sb6.append(k4Var2.U1(w7Var.A));
            sb6.append(", comment:");
            tb2.e eVar4 = w7Var.A;
            sb6.append(eVar4 != null ? Boolean.valueOf(k4Var2.H1(eVar4)) : null);
            sb6.append(",location:");
            a72 location = finderObjectDesc.getLocation();
            sb6.append(ah0.b0.g(location != null ? location : ""));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", sb6.toString(), null);
            tb2.e eVar5 = w7Var.A;
            zd2.v0 v0Var = eVar5 != null ? (zd2.v0) eVar5.a(zd2.v0.class) : null;
            b32.s1 s1VarF33 = w7Var.F3();
            if (v0Var != null && s1VarF33 != null) {
                y62.f4 f4Var = y62.u4.f431880n;
                tb2.e eVar6 = w7Var.A;
                boolean zC = f4Var.c(eVar6);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "checkAutoEnableGestureEffect enable:" + zC, null);
                if (eVar6 != null) {
                    zd2.v0 v0Var2 = (zd2.v0) eVar6.a(zd2.v0.class);
                    if (zC) {
                        int i18 = v0Var2.f444195p;
                        Pattern pattern = ah0.v.f3296a;
                        i16 = i18 | 131072;
                    } else {
                        int i19 = v0Var2.f444195p;
                        Pattern pattern2 = ah0.v.f3296a;
                        i16 = i19 & (-131073);
                    }
                    v0Var2.n5(i16);
                }
                LiveRoomControllerStore liveRoomControllerStore = nc.F;
                y62.e4 e4Var = liveRoomControllerStore != null ? (y62.e4) liveRoomControllerStore.controller(y62.e4.class) : null;
                if (e4Var != null) {
                    e4Var.N3(zC);
                }
                s1VarF33.field_liveAnchorStatusFlag = v0Var.f444195p;
                b32.h.f11556a.o(s1VarF33);
                v0Var.Y6(v0Var.f444195p);
                v0Var.Z6(s1VarF33.field_liveSwitchFlag);
            }
            com.tencent.mm.plugin.finder.live.plugin.i iVar2 = w7Var.f111027g;
            if (iVar2 != null && (rpVar = (rp) iVar2.T0(rp.class)) != null) {
                nl.f420402a.s(rpVar.P3());
            }
            if (!w7Var.G3() || this.f110746g) {
                di5.l lVar = w7Var.C;
                if (lVar != null) {
                    lVar.invoke(finderObjectDesc);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "postGameLive", null);
                com.tencent.mm.plugin.finder.live.plugin.i iVar3 = w7Var.f111027g;
                if (iVar3 != null && (agVar = (ag) iVar3.T0(ag.class)) != null) {
                    agVar.f430233q = finderMedia;
                    agVar.f430232p = finderObjectDesc;
                    agVar.N3(finderObjectDesc, finderMedia);
                }
            }
            com.tencent.mm.plugin.finder.live.plugin.i iVar4 = w7Var.f111027g;
            if (iVar4 != null && (w4Var = (w4) iVar4.T0(w4.class)) != null) {
                w4Var.f111019q = null;
            }
        }
        return oh5.f0.f319900a;
    }
}

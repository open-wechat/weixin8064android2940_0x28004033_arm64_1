package v30;

import bv4.n0;
import c30.i;
import com.tencent.mm.api.EmotionStrategyInfo;
import com.tencent.mm.modelimage.r2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import d30.c0;
import d30.o0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import m70.g;
import n70.d0;
import nt0.u6;
import o30.r;
import oh5.f0;
import sn0.g0;
import ti1.d1;
import tv.y;
import un4.m;
import un4.q;
import vh5.l;
import vj.e0;
import yy0.x0;

/* loaded from: classes7.dex */
public final class d extends l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f377992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f377993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i30.a f377994f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h0 h0Var, e eVar, i30.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f377992d = h0Var;
        this.f377993e = eVar;
        this.f377994f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new d(this.f377992d, this.f377993e, this.f377994f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((d) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        String strA;
        q qVarU;
        i8 i8VarK;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h0 h0Var = this.f377992d;
        h30.l lVar = (h30.l) h0Var.f292782d;
        i30.a aVar2 = this.f377994f;
        if (lVar == null) {
            ((HashMap) aVar2.f266528f).put("prepare_ret_code", new Integer(-9895));
            return new i30.b(i30.c.f266535f);
        }
        WeakReference weakReference = aVar2.f266529g;
        if (weakReference != null) {
        }
        sn0.f0 f0Var = g0.U0;
        String str2 = lVar.f258667d;
        long j16 = lVar.f258664a;
        i8 i8VarK2 = f0Var.k(str2, j16);
        o0 o0Var = aVar2.f266526d;
        String str3 = "";
        if (i8VarK2 != null) {
            u6 u6Var = o0Var.f207693o;
            if (((d1) on.a.f321068a).c(i8VarK2.V0())) {
                ((y) ((uv.f0) n0.c(uv.f0.class))).ma(i8VarK2, u6Var);
                ((y) ((uv.f0) n0.c(uv.f0.class))).aa();
                strA = ((d1) on.a.f321068a).a(i8VarK2);
                str = "";
            } else {
                un4.b bVar = new un4.b();
                bVar.J(new q());
                if (u6Var != null) {
                    q qVarU2 = bVar.u();
                    if (qVarU2 != null) {
                        qVarU2.Y(u6Var.f314490e);
                    }
                    q qVarU3 = bVar.u();
                    String strD = qVarU3 != null ? qVarU3.D() : null;
                    if (strD == null || wk5.n0.K(strD)) {
                        long j17 = u6Var.f314487b;
                        if (j17 > 0 && (i8VarK = f0Var.k(u6Var.f314488c, j17)) != null) {
                            String str4 = i8VarK.G;
                            if (!(str4 == null || str4.length() == 0)) {
                                un4.b bVar2 = new un4.b();
                                String str5 = i8VarK.G;
                                o.f(str5, "getMsgSource(...)");
                                bVar2.fromXml(str5);
                                q qVarU4 = bVar.u();
                                if (qVarU4 != null) {
                                    q qVarU5 = bVar2.u();
                                    qVarU4.Y(qVarU5 != null ? qVarU5.D() : null);
                                }
                                bVar.E(bVar2.s());
                                String str6 = o0Var.f207695q;
                                if (str6 == null || wk5.n0.K(str6)) {
                                    o0Var.f207695q = bVar2.x();
                                }
                                if (o0Var.f207689k == null) {
                                    o0Var.f207689k = bVar2.y();
                                }
                            }
                        }
                    }
                }
                q qVarU6 = bVar.u();
                String strD2 = qVarU6 != null ? qVarU6.D() : null;
                if ((strD2 == null || wk5.n0.K(strD2)) && (qVarU = bVar.u()) != null) {
                    d0 d0Var = (d0) n0.c(d0.class);
                    String str7 = lVar.f258674k;
                    ((g) d0Var).getClass();
                    qVarU.Y(x0.f440511a.a(str7));
                }
                List listA = e0.a(aVar2.f266523a);
                if (!(!listA.isEmpty())) {
                    listA = null;
                }
                if (listA != null) {
                    m mVarS = bVar.s();
                    if (mVarS == null) {
                        mVarS = new m();
                    }
                    HashSet hashSet = new HashSet();
                    Iterator it = mVarS.k().iterator();
                    while (it.hasNext()) {
                        un4.f fVar = (un4.f) it.next();
                        hashSet.add(fVar.getMd5() + '_' + fVar.k());
                        it = it;
                        str3 = str3;
                    }
                    str = str3;
                    Iterator it5 = listA.iterator();
                    while (it5.hasNext()) {
                        EmotionStrategyInfo emotionStrategyInfo = (EmotionStrategyInfo) it5.next();
                        StringBuilder sb6 = new StringBuilder();
                        Iterator it6 = it5;
                        sb6.append(emotionStrategyInfo.f50553d);
                        sb6.append('_');
                        String str8 = emotionStrategyInfo.f50554e;
                        sb6.append(str8);
                        if (hashSet.add(sb6.toString())) {
                            un4.f fVar2 = new un4.f();
                            fVar2.m(emotionStrategyInfo.f50553d);
                            fVar2.o(str8);
                            mVarS.k().add(fVar2);
                        }
                        it5 = it6;
                    }
                    bVar.E(mVarS);
                } else {
                    str = "";
                }
                ((i) ((c0) n0.c(c0.class))).getClass();
                if (!r2.a()) {
                    bVar.M(o0Var.f207689k);
                }
                bVar.A(o0Var.f207694p);
                bVar.D(o0Var.f207690l);
                bVar.L(o0Var.f207695q);
                i8VarK2.r3(bVar.toXml());
                ((y) ((uv.f0) n0.c(uv.f0.class))).ma(i8VarK2, u6Var);
                ((y) ((uv.f0) n0.c(uv.f0.class))).aa();
                strA = i8VarK2.G;
                if (strA == null) {
                    strA = str;
                }
            }
        } else {
            str = "";
            strA = null;
        }
        o0Var.f207684f = strA == null ? str : strA;
        boolean zK = w6.k(lVar.f258669f);
        boolean zK2 = w6.k(lVar.f258670g);
        boolean zK3 = w6.k(lVar.f258673j);
        boolean zK4 = w6.k(lVar.f258671h);
        ((r) n0.c(r.class)).Pa().put(str2 + '_' + j16, new Float(0.0f));
        m2.j("MicroMsg.ImgUpload.MsgImgPrepareFSC", "prepareImgMsgForSend[" + aVar2.f266527e + "] msgId:" + j16 + " imgId:" + lVar.f258666c + " compressType:" + aVar2.f266524b + " thumbExist:" + zK + " midExist:" + zK2 + " midHevcExist:" + zK3 + " bigExist:" + zK4 + " prepareInputImgResult:" + h0Var.f292782d, null);
        i30.b bVar3 = new i30.b(i30.c.f266533d);
        bVar3.f266532b = lVar;
        return bVar3;
    }
}

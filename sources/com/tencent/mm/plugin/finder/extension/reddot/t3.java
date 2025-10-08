package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.bn3;
import wq4.cn3;
import wq4.s14;
import wq4.t14;

/* loaded from: classes9.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f100135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(r4 r4Var) {
        super(3);
        this.f100135d = r4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        oh5.f0 f0Var;
        Object next;
        oh5.f0 f0Var2;
        String key = (String) obj;
        String path = (String) obj2;
        ra raVar = (ra) obj3;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(path, "path");
        String redDotDicPath = r4.H.c(path, raVar);
        xa xaVar = (xa) this.f100135d.x().remove(redDotDicPath);
        f5 f5VarA = this.f100135d.A();
        f5VarA.getClass();
        kotlin.jvm.internal.o.g(redDotDicPath, "redDotDicPath");
        if (!(f5VarA.f99705e.length() > 0)) {
            if ((key.length() > 0) && kotlin.jvm.internal.o.b(key, f5VarA.f99704d)) {
                f5VarA.f99717q = xaVar;
            }
        } else if (kotlin.jvm.internal.o.b(f5VarA.f99705e, redDotDicPath)) {
            f5VarA.f99717q = xaVar;
        }
        if (xaVar != null) {
            xa.E0(xaVar, this.f100135d.f100025b, false, 2, null);
        }
        s14 s14Var = (s14) this.f100135d.y().remove(redDotDicPath);
        this.f100135d.b(redDotDicPath, b5.f99608f);
        if (raVar != null) {
            int i16 = raVar.field_businessType;
            a6 a6VarB = this.f100135d.B();
            String str = raVar.field_tips_uuid;
            if (str == null) {
                str = "";
            }
            a6VarB.getClass();
            if (a6VarB.f99590m) {
                a6VarB.a(str, i16);
                List listF = a6VarB.f();
                kotlin.jvm.internal.o.f(listF, "<get-historyRecords>(...)");
                synchronized (listF) {
                    Iterator it = listF.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((bn3) next).getInteger(0) == i16) {
                            break;
                        }
                    }
                }
                bn3 bn3Var = (bn3) next;
                if (bn3Var != null) {
                    int iE = kc.e();
                    if (!a6VarB.j(a6VarB.f99585h * 1000, iE * 1000)) {
                        a6VarB.k(bn3Var);
                    }
                    LinkedList list = bn3Var.getList(1);
                    kotlin.jvm.internal.o.f(list, "getRecord_items(...)");
                    cn3 cn3Var = (cn3) ph5.n0.X(list);
                    if (cn3Var != null) {
                        cn3Var.set(2, Integer.valueOf(cn3Var.getInteger(2) + 1));
                    }
                    d6.f99655a.c(bn3Var, iE);
                    a6VarB.l("click", iE, i16, bn3Var);
                    f0Var2 = oh5.f0.f319900a;
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotFreqCtrlXStrategy", "[click] but businessType=" + i16 + " record is null!", null);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(key);
        sb6.append(" entry click more than ");
        sb6.append(this.f100135d.v().getInteger(1));
        sb6.append("s,path=");
        sb6.append(path);
        sb6.append(",tipUuid=");
        sb6.append(raVar != null ? raVar.field_tips_uuid : null);
        sb6.append(",dicPath=");
        sb6.append(redDotDicPath);
        sb6.append(",remove n/m=");
        sb6.append(xaVar);
        sb6.append(",remove penalized=");
        sb6.append(s14Var);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
        r4 r4Var = this.f100135d;
        r5 r5Var = r4Var.f100046w;
        if (r5Var != null) {
            r5Var.g(r4Var, r4Var.v(), this.f100135d.x(), this.f100135d.y(), this.f100135d.o(), (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? null : null, (224 & 128) != 0 ? null : null);
        }
        r4 r4Var2 = this.f100135d;
        r4Var2.getClass();
        if (path.length() > 0) {
            xa xaVar2 = (xa) r4Var2.o().get(path);
            if (xaVar2 != null) {
                t14 t14Var = xaVar2.field_businessTypeBanModel;
                if (t14Var != null && t14Var.getList(1).contains(redDotDicPath)) {
                    xaVar2.y0(redDotDicPath);
                    xa.G0(xaVar2, "banRemove", r4Var2.f100025b, false, 4, null);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "removeBusinessTypePenalizedPath " + redDotDicPath + '!', null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotFreqControlHandler", "removeBusinessTypePenalizedPath but " + redDotDicPath + " not exist!", null);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotFreqControlHandler", "removeBusinessTypePenalizedPath " + redDotDicPath + " but " + path + " 's penalized path is empty!", null);
            }
        }
        return oh5.f0.f319900a;
    }
}

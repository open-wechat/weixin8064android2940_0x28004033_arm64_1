package vz1;

import com.tencent.mm.sdk.platformtools.da;
import java.util.LinkedList;
import wq4.fc2;
import wq4.gc2;
import wq4.qm2;
import wq4.sm2;
import wq4.um2;
import wq4.zj4;

/* loaded from: classes7.dex */
public abstract class c3 {
    public static final dn4.l a(um2 finderShareObj) {
        dn4.i iVar;
        kotlin.jvm.internal.o.g(finderShareObj, "finderShareObj");
        dn4.l lVar = new dn4.l();
        lVar.k0(finderShareObj.getString(0));
        int i16 = 1;
        lVar.n0(finderShareObj.getString(1));
        lVar.j0(finderShareObj.getString(2));
        lVar.M(finderShareObj.getString(3));
        lVar.Z(finderShareObj.getString(4));
        lVar.b0(finderShareObj.getInteger(5));
        lVar.g0(finderShareObj.getInteger(6));
        LinkedList<sm2> list = finderShareObj.getList(7);
        if (list != null) {
            for (sm2 sm2Var : list) {
                LinkedList mediaList = lVar.getMediaList();
                if (mediaList != null) {
                    kotlin.jvm.internal.o.d(sm2Var);
                    dn4.a aVar = new dn4.a();
                    aVar.u(sm2Var.getInteger(0));
                    String string = sm2Var.getString(i16);
                    if (string == null) {
                        string = "";
                    }
                    aVar.set(aVar.f437858d + 9, string);
                    String string2 = sm2Var.getString(2);
                    if (string2 == null) {
                        string2 = "";
                    }
                    aVar.w(string2);
                    aVar.y(sm2Var.getFloat(3));
                    aVar.t(sm2Var.getFloat(4));
                    aVar.x(sm2Var.getInteger(5));
                    String string3 = sm2Var.getString(6);
                    if (string3 == null) {
                        string3 = "";
                    }
                    aVar.s(string3);
                    String string4 = sm2Var.getString(7);
                    if (string4 == null) {
                        string4 = "";
                    }
                    aVar.r(string4);
                    String string5 = sm2Var.getString(8);
                    if (string5 == null) {
                        string5 = "";
                    }
                    aVar.p(string5);
                    mediaList.add(aVar);
                }
                i16 = 1;
            }
        }
        lVar.l0(finderShareObj.getString(8));
        lVar.f0(finderShareObj.getLong(9));
        dn4.p pVar = new dn4.p();
        pVar.o(finderShareObj.getString(10));
        pVar.p(finderShareObj.getString(11));
        lVar.h0(pVar);
        lVar.S(finderShareObj.getString(12));
        lVar.K(finderShareObj.getInteger(13));
        lVar.L(finderShareObj.getString(14));
        lVar.R(finderShareObj.getString(15));
        lVar.Q(finderShareObj.getString(16));
        lVar.U(finderShareObj.getString(17));
        lVar.O(finderShareObj.getInteger(18));
        lVar.P(finderShareObj.getString(19));
        lVar.Y(finderShareObj.getInteger(20));
        lVar.X(finderShareObj.getString(21));
        lVar.c0(finderShareObj.getString(22));
        lVar.W(finderShareObj.getString(23));
        lVar.a0(finderShareObj.getString(24));
        lVar.e0(finderShareObj.getString(27));
        dn4.q qVar = new dn4.q();
        dn4.h hVar = new dn4.h();
        zj4 zj4Var = (zj4) finderShareObj.getCustom(28);
        if (zj4Var != null) {
            hVar.t(zj4Var.getInteger(0));
            hVar.s(zj4Var.getInteger(4));
            hVar.r(zj4Var.getInteger(5));
            hVar.w(zj4Var.getInteger(6));
            fc2 fc2Var = (fc2) zj4Var.getCustom(2);
            if (fc2Var != null) {
                iVar = new dn4.i();
                iVar.s(fc2Var.getInteger(3));
                iVar.t((float) fc2Var.getDouble(2));
                iVar.u((float) fc2Var.getDouble(6));
                iVar.w(fc2Var.getString(0));
                iVar.x(fc2Var.getString(1));
            } else {
                iVar = null;
            }
            hVar.u(iVar);
        }
        qVar.m(hVar);
        lVar.i0(qVar);
        lVar.m0(finderShareObj.getInteger(29));
        qm2 qm2Var = (qm2) finderShareObj.getCustom(30);
        if (qm2Var != null) {
            lVar.d0(da.a(qm2Var.toJSON().toString()));
        }
        return lVar;
    }

    public static final um2 b(dn4.l finderFeed) {
        dn4.h hVarK;
        kotlin.jvm.internal.o.g(finderFeed, "finderFeed");
        um2 um2Var = new um2();
        um2Var.set(0, finderFeed.H());
        um2Var.set(1, finderFeed.getUsername());
        um2Var.set(2, finderFeed.getNickname());
        um2Var.set(3, finderFeed.k());
        um2Var.set(4, finderFeed.w());
        um2Var.set(5, Integer.valueOf(finderFeed.y()));
        um2Var.set(6, Integer.valueOf(finderFeed.D()));
        LinkedList<dn4.a> mediaList = finderFeed.getMediaList();
        if (mediaList != null) {
            for (dn4.a aVar : mediaList) {
                LinkedList list = um2Var.getList(7);
                kotlin.jvm.internal.o.g(aVar, "<this>");
                sm2 sm2Var = new sm2();
                sm2Var.set(0, Integer.valueOf(aVar.getMediaType()));
                sm2Var.set(1, aVar.getString(aVar.f437858d + 9));
                sm2Var.set(2, aVar.getThumbUrl());
                sm2Var.set(3, Float.valueOf(aVar.getWidth()));
                sm2Var.set(4, Float.valueOf(aVar.getHeight()));
                sm2Var.set(5, Integer.valueOf(aVar.o()));
                sm2Var.set(6, aVar.m());
                sm2Var.set(7, aVar.k());
                sm2Var.set(8, aVar.getCoverUrl());
                list.add(sm2Var);
            }
        }
        um2Var.set(8, finderFeed.getObjectNonceId());
        um2Var.set(9, Long.valueOf(finderFeed.C()));
        dn4.p pVarE = finderFeed.E();
        um2Var.set(10, pVarE != null ? pVarE.m() : null);
        dn4.p pVarE2 = finderFeed.E();
        um2Var.set(11, pVarE2 != null ? pVarE2.getObjectNonceId() : null);
        um2Var.set(12, finderFeed.getBizUsername());
        um2Var.set(13, Integer.valueOf(finderFeed.getAuthIconType()));
        um2Var.set(14, finderFeed.getAuthIconUrl());
        um2Var.set(15, finderFeed.getBizNickname());
        um2Var.set(16, finderFeed.p());
        um2Var.set(17, finderFeed.r());
        um2Var.set(18, Integer.valueOf(finderFeed.m()));
        um2Var.set(19, finderFeed.o());
        um2Var.set(20, Integer.valueOf(finderFeed.u()));
        um2Var.set(21, finderFeed.t());
        um2Var.set(22, finderFeed.z());
        um2Var.set(23, finderFeed.s());
        um2Var.set(24, finderFeed.x());
        um2Var.set(27, finderFeed.B());
        dn4.q qVarG = finderFeed.G();
        if (qVarG != null && (hVarK = qVarG.k()) != null) {
            zj4 zj4Var = new zj4();
            zj4Var.set(0, Integer.valueOf(hVarK.getCreateTime()));
            zj4Var.set(4, Integer.valueOf(hVarK.m()));
            zj4Var.set(5, Integer.valueOf(hVarK.k()));
            zj4Var.set(6, Integer.valueOf(hVarK.p()));
            dn4.i iVarO = hVarK.o();
            if (iVarO != null) {
                zj4Var.set(2, new fc2());
                fc2 fc2Var = (fc2) zj4Var.getCustom(2);
                if (fc2Var != null) {
                    fc2Var.set(3, Integer.valueOf(iVarO.k()));
                }
                fc2 fc2Var2 = (fc2) zj4Var.getCustom(2);
                if (fc2Var2 != null) {
                    fc2Var2.set(2, Double.valueOf(iVarO.m()));
                }
                fc2 fc2Var3 = (fc2) zj4Var.getCustom(2);
                if (fc2Var3 != null) {
                    fc2Var3.set(6, Double.valueOf(iVarO.o()));
                }
                fc2 fc2Var4 = (fc2) zj4Var.getCustom(2);
                if (fc2Var4 != null) {
                    fc2Var4.set(0, iVarO.p());
                }
                fc2 fc2Var5 = (fc2) zj4Var.getCustom(2);
                if (fc2Var5 != null) {
                    fc2Var5.set(1, iVarO.r());
                }
            }
            zj4Var.set(1, new gc2());
            um2Var.set(28, zj4Var);
        }
        um2Var.set(29, Integer.valueOf(finderFeed.J()));
        return um2Var;
    }
}

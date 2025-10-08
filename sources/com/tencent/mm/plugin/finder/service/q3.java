package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.rc0;
import dz0.w6;
import java.util.LinkedList;
import wq4.k31;
import wq4.xa2;

/* loaded from: classes7.dex */
public final class q3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.r f118740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f118741b;

    public q3(di5.r rVar, Context context) {
        this.f118740a = rVar;
        this.f118741b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Context context = this.f118741b;
        di5.r rVar = this.f118740a;
        boolean z16 = true;
        if (i16 == 0 && fVar.f66521b == 0) {
            k31 k31Var = (k31) fVar.f66523d;
            xa2 xa2Var = (k31Var == null || (list = k31Var.getList(1)) == null) ? null : (xa2) list.getFirst();
            if (xa2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SessionInfoService", "sessionId:" + xa2Var.getString(1) + " , reject:" + xa2Var.getInteger(2) + ", enableAction:" + xa2Var.getInteger(3) + ", followFlag:" + xa2Var.getInteger(5) + "  disable_sendmsg_need_follow:" + xa2Var.getBoolean(6), null);
                rc0 rc0VarPe = ((w6) bv4.n0.c(w6.class)).pe();
                String string = xa2Var.getString(1);
                if (string == null) {
                    string = "";
                }
                rc0VarPe.e1(string, xa2Var.getInteger(2), xa2Var.getInteger(3), xa2Var.getInteger(5), xa2Var.getBoolean(6));
                rVar.E(Boolean.valueOf(xa2Var.getBoolean(6)), Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
            } else {
                rVar.E(Boolean.FALSE, Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), context.getString(R.string.f49147k22));
            }
        } else {
            Boolean bool = Boolean.FALSE;
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(fVar.f66521b);
            String str = fVar.f66522c;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            rVar.E(bool, numValueOf, numValueOf2, z16 ? context.getString(R.string.f49147k22) : fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}

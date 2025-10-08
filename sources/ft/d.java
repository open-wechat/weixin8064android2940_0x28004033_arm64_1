package ft;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wq4.om2;
import xn4.k;

/* loaded from: classes7.dex */
public abstract class d {
    public static final om2 a(k kVar) {
        o.g(kVar, "<this>");
        om2 om2Var = new om2();
        om2Var.set(0, Long.valueOf(x8.p0(kVar.p(), 0L)));
        om2Var.set(1, kVar.getTitle());
        om2Var.set(2, kVar.o());
        om2Var.set(3, kVar.getThumbUrl());
        om2Var.set(4, Integer.valueOf(kVar.getFeedCount()));
        om2Var.set(5, Integer.valueOf(kVar.r()));
        om2Var.set(6, Integer.valueOf(kVar.s()));
        om2Var.set(7, Integer.valueOf(kVar.getPrice()));
        om2Var.set(8, kVar.k());
        om2Var.set(9, kVar.getNickname());
        om2Var.set(10, kVar.m());
        return om2Var;
    }
}

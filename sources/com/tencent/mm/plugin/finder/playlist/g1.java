package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g1 f115405d = new g1();

    public g1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ss0 ss0Var;
        ss0 ss0Var2;
        FinderObject finderObject = (FinderObject) obj;
        StringBuilder sb6 = new StringBuilder();
        zd2 object_extend = finderObject.getObject_extend();
        Integer numValueOf = null;
        sb6.append((object_extend == null || (ss0Var2 = (ss0) object_extend.getCustom(0)) == null) ? null : ss0Var2.getString(1));
        sb6.append('_');
        zd2 object_extend2 = finderObject.getObject_extend();
        if (object_extend2 != null && (ss0Var = (ss0) object_extend2.getCustom(0)) != null) {
            numValueOf = Integer.valueOf(ss0Var.getInteger(6));
        }
        sb6.append(numValueOf);
        return sb6.toString();
    }
}

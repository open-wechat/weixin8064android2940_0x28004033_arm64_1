package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.to2;

/* loaded from: classes2.dex */
public final class kx extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final kx f101363d = new kx();

    public kx() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        to2 to2Var = (to2) obj;
        return ah0.v.t(to2Var.getLong(0)) + " type:" + to2Var.getInteger(2) + ' ' + j42.i0.l((FinderObject) to2Var.getCustom(1));
    }
}

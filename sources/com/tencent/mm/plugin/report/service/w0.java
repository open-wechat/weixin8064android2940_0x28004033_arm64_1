package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;
import wq4.yf;

/* loaded from: classes6.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w0 f148987d = new w0();

    public w0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        yf yfVar = new yf();
        try {
            c1 c1Var = c1.f148820a;
            yfVar.parseFrom(((r4) ((oh5.n) c1.f148821b).getValue()).j("userdatalistitem"));
        } catch (Exception e16) {
            m2.n("MicroMsg.UserDataOperationReporter", e16, null, new Object[0]);
        }
        LinkedList linkedList = yfVar.f415139d;
        if (linkedList == null || linkedList.size() > 10000) {
            yfVar.f415139d = new LinkedList();
        }
        return yfVar;
    }
}

package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import wq4.mt0;

/* loaded from: classes2.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f100468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderCommentInfo f100469f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(b7 b7Var, int i16, FinderCommentInfo finderCommentInfo) {
        super(4);
        this.f100467d = b7Var;
        this.f100468e = i16;
        this.f100469f = finderCommentInfo;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int i16;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        mt0 mt0Var = (mt0) obj4;
        if (iIntValue == 0 && iIntValue2 == 0) {
            b7 b7Var = this.f100467d;
            b7.s(b7Var, mt0Var);
            Context context = b7Var.f100473d;
            if (j42.s.e(context) && (i16 = this.f100468e) == 1 && !kotlin.jvm.internal.o.b(this.f100469f.getUsername(), b7Var.m0(context, i16))) {
                b7.s(b7Var, mt0Var);
                FinderMsgContract.f115902a.a(context, 2);
            }
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.storage.a20;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.jg2;

/* loaded from: classes2.dex */
public final class vh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ji f99088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh(ji jiVar) {
        super(0);
        this.f99088d = jiVar;
    }

    @Override // di5.a
    public Object invoke() {
        ji jiVar = this.f99088d;
        jiVar.getClass();
        jg2 jg2Var = new jg2();
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) a20.Sb.p();
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                byte[] bytes = str.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                jg2Var.parseFrom(bytes);
            }
            Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        com.tencent.mm.sdk.platformtools.m2.j(jiVar.f98101h, "FINDER_TL_CARD_NEED_SKIP_ENTER is " + jg2Var.getInteger(0), null);
        return Boolean.valueOf(jg2Var.getInteger(0) == 1);
    }
}

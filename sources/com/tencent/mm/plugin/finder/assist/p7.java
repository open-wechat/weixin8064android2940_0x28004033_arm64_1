package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import kotlin.Result;

/* loaded from: classes.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f96984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f96986f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(Intent intent, String str, kotlinx.coroutines.q qVar) {
        super(3);
        this.f96984d = intent;
        this.f96985e = str;
        this.f96986f = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((Number) obj3).intValue();
        kotlinx.coroutines.q qVar = this.f96986f;
        if (zBooleanValue) {
            Intent intent = this.f96984d;
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", this.f96985e);
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, str)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, null)));
        }
        return oh5.f0.f319900a;
    }
}

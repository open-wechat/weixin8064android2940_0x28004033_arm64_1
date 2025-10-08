package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.ui.FinderLiveShareProductUI;
import kotlin.Result;

/* loaded from: classes.dex */
public final class l7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f96874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96875e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f96876f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f96877g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(Intent intent, String str, kotlinx.coroutines.q qVar, Context context) {
        super(3);
        this.f96874d = intent;
        this.f96875e = str;
        this.f96876f = qVar;
        this.f96877g = context;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((Number) obj3).intValue();
        kotlinx.coroutines.q qVar = this.f96876f;
        if (zBooleanValue) {
            Intent intent = this.f96874d;
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", this.f96875e);
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, str)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, null)));
        }
        Context context = this.f96877g;
        FinderLiveShareProductUI finderLiveShareProductUI = context instanceof FinderLiveShareProductUI ? (FinderLiveShareProductUI) context : null;
        if (finderLiveShareProductUI == null) {
            return null;
        }
        finderLiveShareProductUI.finish();
        return oh5.f0.f319900a;
    }
}

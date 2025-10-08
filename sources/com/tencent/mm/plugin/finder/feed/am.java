package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class am extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f100416d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(cm cmVar) {
        super(1);
        this.f100416d = cmVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String phone = (String) obj;
        kotlin.jvm.internal.o.g(phone, "phone");
        Bundle bundle = new Bundle();
        ShowPhoneMenuEvent showPhoneMenuEvent = new ShowPhoneMenuEvent();
        MMActivity mMActivity = this.f100416d.f101159d;
        dl.qu quVar = showPhoneMenuEvent.f52124g;
        quVar.f213950a = mMActivity;
        quVar.f213951b = phone;
        quVar.f213953d = bundle;
        showPhoneMenuEvent.e();
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.widget.TextView;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class pp implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rp f112839d;

    public pp(rp rpVar) {
        this.f112839d = rpVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        rp rpVar;
        TextView textView;
        ny2 ny2Var = (ny2) obj;
        if (ny2Var != null && (textView = (rpVar = this.f112839d).f113073q) != null) {
            rpVar.R3(textView, (hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) rpVar.getStore().business(zd2.z0.class)).f444362f).getValue(), (zw2) ny2Var.getCustom(1));
        }
        return oh5.f0.f319900a;
    }
}

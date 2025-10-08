package com.tencent.mm.plugin.finder.profile;

import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f116477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f116478e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar, LinkedList linkedList) {
        super(0);
        this.f116477d = wVar;
        this.f116478e = linkedList;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        w.h(this.f116477d, this.f116478e, false, true, 2, null);
        return oh5.f0.f319900a;
    }
}

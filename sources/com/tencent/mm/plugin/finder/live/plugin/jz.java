package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class jz implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f107115d;

    public jz(oz ozVar) {
        this.f107115d = ozVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        ((Boolean) obj).booleanValue();
        this.f107115d.w1("CommentFloatMsgChange");
        return oh5.f0.f319900a;
    }
}

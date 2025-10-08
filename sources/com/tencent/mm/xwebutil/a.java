package com.tencent.mm.xwebutil;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public static final a f201447d = new a();

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        m2.j("MicroMsg.File.FileForwardHelper", "forward file event:" + ((i73.m) obj), null);
        return oh5.f0.f319900a;
    }
}

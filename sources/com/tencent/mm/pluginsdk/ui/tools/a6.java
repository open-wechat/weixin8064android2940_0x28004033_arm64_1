package com.tencent.mm.pluginsdk.ui.tools;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a6 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public static final a6 f181067d = new a6();

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBFileShareProxyUI", "forward file event:" + ((i73.m) obj), null);
        return oh5.f0.f319900a;
    }
}

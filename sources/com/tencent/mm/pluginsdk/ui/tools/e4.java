package com.tencent.mm.pluginsdk.ui.tools;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public abstract class e4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f181145a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f181146b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f181147c;

    public e4(i4 i4Var, int i16, ee5.b bVar) {
        this.f181145a = Math.max(1, i16);
        this.f181147c = new d4(this, bVar, i4Var);
    }

    public abstract Object a();
}

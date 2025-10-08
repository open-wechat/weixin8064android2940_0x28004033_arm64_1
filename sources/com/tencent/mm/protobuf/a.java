package com.tencent.mm.protobuf;

import java.util.LinkedList;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f181690d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(LinkedList linkedList) {
        super(0);
        this.f181690d = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        this.f181690d.clear();
        return f0.f319900a;
    }
}

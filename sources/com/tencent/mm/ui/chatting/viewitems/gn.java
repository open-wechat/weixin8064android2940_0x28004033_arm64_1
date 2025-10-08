package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes9.dex */
public final class gn implements pp2.e5 {

    /* renamed from: a */
    public final /* synthetic */ in f191128a;

    /* renamed from: b */
    public final /* synthetic */ nx4.c f191129b;

    public gn(in inVar, nx4.c cVar) {
        this.f191128a = inVar;
        this.f191129b = cVar;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        FinderObject finderObject = obj instanceof FinderObject ? (FinderObject) obj : null;
        if (finderObject != null) {
            this.f191128a.a0(this.f191129b, finderObject);
        }
    }
}

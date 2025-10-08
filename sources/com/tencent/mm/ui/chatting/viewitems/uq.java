package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes7.dex */
public class uq implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f192834a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192835b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192836c;

    public uq(int i16, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f192834a = i16;
        this.f192835b = cVar;
        this.f192836c = i8Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        or.n(this.f192834a, this.f192835b, this.f192836c);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemVoice", "onResultCancel: back play", null);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemVoice", "onResultRefuse: back play", null);
    }
}

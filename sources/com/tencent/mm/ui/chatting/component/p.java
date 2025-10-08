package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f187911a;

    /* renamed from: b, reason: collision with root package name */
    public final r f187912b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f187913c;

    /* renamed from: d, reason: collision with root package name */
    public s f187914d;

    public p(com.tencent.mm.storage.i8 msgInfo, r wxaType, com.tencent.mm.storage.i8 wxaMsgInfo, s sVar, int i16, kotlin.jvm.internal.i iVar) {
        sVar = (i16 & 8) != 0 ? null : sVar;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(wxaType, "wxaType");
        kotlin.jvm.internal.o.g(wxaMsgInfo, "wxaMsgInfo");
        this.f187911a = msgInfo;
        this.f187912b = wxaType;
        this.f187913c = wxaMsgInfo;
        this.f187914d = sVar;
    }
}

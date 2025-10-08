package com.tencent.mm.ui.contact;

/* loaded from: classes.dex */
public final class v8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f194270a;

    /* renamed from: b, reason: collision with root package name */
    public final String f194271b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f194272c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f194273d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f194274e;

    public v8(String contactUserName, String displayNickName, boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        z17 = (i16 & 8) != 0 ? false : z17;
        z18 = (i16 & 16) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(contactUserName, "contactUserName");
        kotlin.jvm.internal.o.g(displayNickName, "displayNickName");
        this.f194270a = contactUserName;
        this.f194271b = displayNickName;
        this.f194272c = z16;
        this.f194273d = z17;
        this.f194274e = z18;
    }
}

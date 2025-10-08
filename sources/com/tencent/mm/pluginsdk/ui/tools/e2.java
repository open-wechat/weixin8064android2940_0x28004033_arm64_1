package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public abstract class e2 {

    /* renamed from: a, reason: collision with root package name */
    public int f181141a;

    /* renamed from: b, reason: collision with root package name */
    public int f181142b;

    /* renamed from: c, reason: collision with root package name */
    public String f181143c;

    public e2(int i16, int i17, String str, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 3 : i16;
        i17 = (i18 & 2) != 0 ? 1 : i17;
        str = (i18 & 4) != 0 ? null : str;
        this.f181141a = i16;
        this.f181142b = i17;
        this.f181143c = str;
    }
}

package com.tencent.mm.plugin.game.chatroom.view;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.h3 f130621a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.recyclerview.widget.h3 f130622b;

    /* renamed from: c, reason: collision with root package name */
    public final int f130623c;

    /* renamed from: d, reason: collision with root package name */
    public final int f130624d;

    /* renamed from: e, reason: collision with root package name */
    public final int f130625e;

    /* renamed from: f, reason: collision with root package name */
    public final int f130626f;

    public b(androidx.recyclerview.widget.h3 oldHolder, androidx.recyclerview.widget.h3 newHolder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(oldHolder, "oldHolder");
        kotlin.jvm.internal.o.g(newHolder, "newHolder");
        this.f130621a = oldHolder;
        this.f130622b = newHolder;
        this.f130623c = i16;
        this.f130624d = i17;
        this.f130625e = i18;
        this.f130626f = i19;
    }

    public String toString() {
        return "ChangeInfo{oldHolder=" + this.f130621a + ", newHolder=" + this.f130622b + ", fromX=" + this.f130623c + ", fromY=" + this.f130624d + ", toX=" + this.f130625e + ", toY=" + this.f130626f + '}';
    }
}

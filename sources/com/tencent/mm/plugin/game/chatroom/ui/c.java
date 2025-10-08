package com.tencent.mm.plugin.game.chatroom.ui;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a */
    public final Context f130429a;

    /* renamed from: b */
    public boolean f130430b;

    /* renamed from: c */
    public boolean f130431c;

    /* renamed from: d */
    public long f130432d;

    /* renamed from: e */
    public final Queue f130433e;

    /* renamed from: f */
    public de5.c f130434f;

    /* renamed from: g */
    public final TimerTask f130435g;

    public c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f130429a = context;
        this.f130433e = new ArrayDeque();
        this.f130435g = new b(this);
    }
}

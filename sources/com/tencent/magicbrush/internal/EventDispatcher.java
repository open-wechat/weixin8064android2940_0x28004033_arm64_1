package com.tencent.magicbrush.internal;

import com.tencent.magicbrush.MagicBrush;
import hg.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mg.a;
import mg.b;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/magicbrush/internal/EventDispatcher;", "", "", "exception", "stack", "", "contextId", "Loh5/f0;", "onJSError", "output", "onConsole", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class EventDispatcher {

    /* renamed from: a, reason: collision with root package name */
    public final MagicBrush f30074a;

    public EventDispatcher(MagicBrush magicbrush) {
        o.g(magicbrush, "magicbrush");
        this.f30074a = magicbrush;
    }

    public final void onConsole(String output) {
        o.g(output, "output");
        try {
            this.f30074a.f30027k.c(new a(output));
        } catch (Exception e16) {
            i.c("MagicBrush", e16, "dispatch event failed", new Object[0]);
        }
    }

    public final void onJSError(String exception, String stack, int i16) {
        o.g(exception, "exception");
        o.g(stack, "stack");
        try {
            this.f30074a.f30027k.c(new b(exception, stack, i16));
        } catch (Exception e16) {
            i.c("MagicBrush", e16, "dispatch event failed", new Object[0]);
        }
    }
}

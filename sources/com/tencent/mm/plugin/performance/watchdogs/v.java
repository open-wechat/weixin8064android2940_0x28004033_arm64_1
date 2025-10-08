package com.tencent.mm.plugin.performance.watchdogs;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v f144333d = new v();

    public v() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.US);
    }
}

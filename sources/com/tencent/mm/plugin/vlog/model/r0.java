package com.tencent.mm.plugin.vlog.model;

import android.media.MediaFormat;

/* loaded from: classes7.dex */
public abstract class r0 {
    public static final int a(MediaFormat mediaFormat, String name, int i16) {
        kotlin.jvm.internal.o.g(mediaFormat, "<this>");
        kotlin.jvm.internal.o.g(name, "name");
        return mediaFormat.containsKey(name) ? mediaFormat.getInteger(name) : i16;
    }
}

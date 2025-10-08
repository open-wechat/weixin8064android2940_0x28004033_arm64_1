package com.tencent.mm.plugin.flutter.model;

import ar2.g;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.ea;
import io.flutter.embedding.engine.FlutterEngine;
import nr2.r0;
import wq2.c;
import wq2.d;
import wq2.e;
import wq2.f;

/* loaded from: classes12.dex */
public class ChannelRegistrant {
    public static void registerWith(FlutterEngine flutterEngine) {
        if (flutterEngine.getPlugins().has(d.class)) {
            m2.s("ChannelRegistrant", "already registered", null);
            return;
        }
        flutterEngine.getPlugins().add(new d());
        flutterEngine.getPlugins().add(new e());
        flutterEngine.getPlugins().add(new f());
        flutterEngine.getPlugins().add(new r0());
        flutterEngine.getPlugins().add(new g());
        flutterEngine.getPlugins().add(new ea());
        flutterEngine.getPlugins().add(new dd0.d());
        flutterEngine.addDataReportListener(new c(flutterEngine));
    }
}

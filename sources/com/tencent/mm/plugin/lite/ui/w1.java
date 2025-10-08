package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes11.dex */
public final class w1 extends PlatformViewFactory {

    /* renamed from: a, reason: collision with root package name */
    public final BinaryMessenger f135835a;

    /* renamed from: b, reason: collision with root package name */
    public final String f135836b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(BinaryMessenger messenger) {
        super(StandardMessageCodec.INSTANCE);
        kotlin.jvm.internal.o.g(messenger, "messenger");
        this.f135835a = messenger;
        this.f135836b = "NativeViewFactory." + hashCode();
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i16, Object obj) {
        kotlin.jvm.internal.o.g(context, "context");
        Map map = (Map) obj;
        com.tencent.mm.sdk.platformtools.m2.j(this.f135836b, "on create platformview, create params = " + map, null);
        String str = String.format("wxa_liteapp_platform_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return new v1(context, i16, map, new MethodChannel(this.f135835a, str));
    }
}

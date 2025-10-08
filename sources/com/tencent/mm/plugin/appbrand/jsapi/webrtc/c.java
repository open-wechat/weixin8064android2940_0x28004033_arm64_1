package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.content.Context;
import android.widget.FrameLayout;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class c extends FrameLayout implements b {

    /* renamed from: d */
    public VideoSink f78871d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final VideoSink getVideoSink() {
        return this.f78871d;
    }

    public final void setVideoSink(VideoSink videoSink) {
        this.f78871d = videoSink;
    }
}

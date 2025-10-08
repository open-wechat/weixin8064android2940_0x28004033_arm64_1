package com.tencent.mm.plugin.vlog.model;

import com.tencent.tav.decoder.muxer.IMediaMuxer;
import com.tencent.tav.decoder.muxer.MediaMuxerFactory;
import java.util.List;

/* loaded from: classes13.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f165506a = new d1();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f165507b = oh5.h.a(c1.f165503d);

    public final void a() {
        MediaMuxerFactory.setMuxerCreator(new MediaMuxerFactory.MediaMuxerCreator() { // from class: com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxerFactory
            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public IMediaMuxer createMediaMuxer(String path, int format) {
                kotlin.jvm.internal.o.g(path, "path");
                return new TAVKitMuxer$SightVideoJNIMediaMuxer(path, format);
            }

            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public int parallelMux(List<IMediaMuxer> muxers) {
                return 0;
            }
        });
    }
}

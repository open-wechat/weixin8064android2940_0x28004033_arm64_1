package com.tencent.liteav.extensions.codec;

import android.media.MediaFormat;
import com.tencent.liteav.extensions.codec.AacMediaCodecWrapper;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class HardwareAacEncoder {

    /* renamed from: a, reason: collision with root package name */
    private final AacMediaCodecWrapper f28011a = new AacMediaCodecWrapper(AacMediaCodecWrapper.a.f28007a);

    public ByteBuffer encode(ByteBuffer byteBuffer) {
        return this.f28011a.processFrame(byteBuffer);
    }

    public boolean init(int i16, int i17, int i18) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i16, i17);
        mediaFormatCreateAudioFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, i18);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        return this.f28011a.a(mediaFormatCreateAudioFormat);
    }

    public void unInit() {
        this.f28011a.a();
    }
}

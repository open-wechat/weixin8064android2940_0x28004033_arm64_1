package com.tencent.mm.plugin.ting.platform.player.tts.extension;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\b\"\u00020\u0006\u00a2\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"com/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$bufferPoolManager$1", "", "", "minSize", "", "copyData", "Ljava/nio/ByteBuffer;", "getBuffer", "", "buffers", "Loh5/f0;", "returnBuffers", "([Ljava/nio/ByteBuffer;)V", "Ljava/util/ArrayDeque;", "bufferPool", "Ljava/util/ArrayDeque;", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingTPAudioMixTts$bufferPoolManager$1 {
    private final ArrayDeque<ByteBuffer> bufferPool = new ArrayDeque<>(3);

    public static /* synthetic */ ByteBuffer getBuffer$default(TingTPAudioMixTts$bufferPoolManager$1 tingTPAudioMixTts$bufferPoolManager$1, int i16, byte[] bArr, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            bArr = null;
        }
        return tingTPAudioMixTts$bufferPoolManager$1.getBuffer(i16, bArr);
    }

    public final ByteBuffer getBuffer(int minSize, byte[] copyData) {
        ByteBuffer byteBufferPoll = this.bufferPool.poll();
        if (byteBufferPoll != null) {
            if (!(byteBufferPoll.capacity() >= minSize)) {
                byteBufferPoll = null;
            }
            if (byteBufferPoll != null) {
                byteBufferPoll.clear();
                if (copyData != null) {
                    byteBufferPoll.put(copyData);
                }
                return byteBufferPoll;
            }
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Math.max(minSize, copyData != null ? copyData.length : minSize));
        if (copyData != null) {
            byteBufferAllocateDirect.put(copyData);
        }
        o.f(byteBufferAllocateDirect, "apply(...)");
        return byteBufferAllocateDirect;
    }

    public final void returnBuffers(ByteBuffer... buffers) {
        o.g(buffers, "buffers");
        for (ByteBuffer byteBuffer : buffers) {
            byteBuffer.clear();
            if (this.bufferPool.size() < 5) {
                this.bufferPool.offer(byteBuffer);
            }
        }
    }
}

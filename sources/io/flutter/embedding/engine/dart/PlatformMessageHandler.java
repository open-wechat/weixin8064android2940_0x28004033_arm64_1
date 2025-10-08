package io.flutter.embedding.engine.dart;

import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public interface PlatformMessageHandler {
    void handleMessageFromDart(String str, ByteBuffer byteBuffer, int i16, long j16);

    void handlePlatformMessageResponse(int i16, ByteBuffer byteBuffer);
}

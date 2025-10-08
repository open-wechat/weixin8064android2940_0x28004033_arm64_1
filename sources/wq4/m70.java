package wq4;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes9.dex */
public enum m70 implements com.tencent.mm.protobuf.h {
    ORIGINAL_CONTENT(1),
    THUMBNAIL_CONTENT(2),
    AUTO_ELLIPSE_CONTENT(3),
    ORIGINAL_CONTENT_CLIENT_THUMBNAIL(4),
    THUMBNAIL_CONTENT_CLIENT_THUMBNAIL(5),
    RENDER_DROP(6),
    NO_DSL_ORIGINAL_CONTENT(10001),
    NO_DSL_THUMBNAIL_CONTENT(10002),
    NO_DSL_AUTO_ELLIPSE_CONTENT(CodecError.CONFIG_SURFACE_NULL);


    /* renamed from: d, reason: collision with root package name */
    public final int f404737d;

    m70(int i16) {
        this.f404737d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f404737d;
    }
}

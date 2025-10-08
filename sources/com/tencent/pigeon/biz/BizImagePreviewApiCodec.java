package com.tencent.pigeon.biz;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "Loh5/f0;", "writeValue", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class BizImagePreviewApiCodec extends StandardMessageCodec {
    public static final BizImagePreviewApiCodec INSTANCE = new BizImagePreviewApiCodec();

    private BizImagePreviewApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        o.g(buffer, "buffer");
        if (type == -128) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return BizImagePreviewAction.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -127) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return BizImagePreviewActionIdentity.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -126) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return BizImagePreviewActionPraiseInfo.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -125) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return BizImagePreviewActionReplyInfo.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -124) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return BizImagePreviewActionResult.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type != -123) {
            return super.readValueOfType(type, buffer);
        }
        Object value6 = readValue(buffer);
        List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
        if (list6 != null) {
            return BizImagePreviewActionSrcCommentInfo.INSTANCE.fromList(list6);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        o.g(stream, "stream");
        if (obj instanceof BizImagePreviewAction) {
            stream.write(128);
            writeValue(stream, ((BizImagePreviewAction) obj).toList());
            return;
        }
        if (obj instanceof BizImagePreviewActionIdentity) {
            stream.write(129);
            writeValue(stream, ((BizImagePreviewActionIdentity) obj).toList());
            return;
        }
        if (obj instanceof BizImagePreviewActionPraiseInfo) {
            stream.write(130);
            writeValue(stream, ((BizImagePreviewActionPraiseInfo) obj).toList());
            return;
        }
        if (obj instanceof BizImagePreviewActionReplyInfo) {
            stream.write(131);
            writeValue(stream, ((BizImagePreviewActionReplyInfo) obj).toList());
        } else if (obj instanceof BizImagePreviewActionResult) {
            stream.write(132);
            writeValue(stream, ((BizImagePreviewActionResult) obj).toList());
        } else if (!(obj instanceof BizImagePreviewActionSrcCommentInfo)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(133);
            writeValue(stream, ((BizImagePreviewActionSrcCommentInfo) obj).toList());
        }
    }
}

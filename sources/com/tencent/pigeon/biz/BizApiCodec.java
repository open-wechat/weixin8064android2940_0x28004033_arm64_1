package com.tencent.pigeon.biz;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/pigeon/biz/BizApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "Loh5/f0;", "writeValue", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class BizApiCodec extends StandardMessageCodec {
    public static final BizApiCodec INSTANCE = new BizApiCodec();

    private BizApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        o.g(buffer, "buffer");
        if (type == -128) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return BizFinderPreloadPigeonInfo.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -127) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return BizInteractiveUserInfo.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -126) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return BizNotificationTabInfo.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -125) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return BizPOIInfo.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -124) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return BizPayAlbum.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -123) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return Conversation.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -122) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return NotifyMsg.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -121) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return NotifyTabInfo.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -120) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return PersonalCenterGroupInfo.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -119) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return PersonalCenterJumpInfo.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type == -118) {
            Object value11 = readValue(buffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return PersonalCenterJumpPhotoInfo.INSTANCE.fromList(list11);
            }
            return null;
        }
        if (type == -117) {
            Object value12 = readValue(buffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return PersonalCenterSingleTabInfo.INSTANCE.fromList(list12);
            }
            return null;
        }
        if (type != -116) {
            return super.readValueOfType(type, buffer);
        }
        Object value13 = readValue(buffer);
        List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
        if (list13 != null) {
            return PersonalCenterTabInfo.INSTANCE.fromList(list13);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        o.g(stream, "stream");
        if (obj instanceof BizFinderPreloadPigeonInfo) {
            stream.write(128);
            writeValue(stream, ((BizFinderPreloadPigeonInfo) obj).toList());
            return;
        }
        if (obj instanceof BizInteractiveUserInfo) {
            stream.write(129);
            writeValue(stream, ((BizInteractiveUserInfo) obj).toList());
            return;
        }
        if (obj instanceof BizNotificationTabInfo) {
            stream.write(130);
            writeValue(stream, ((BizNotificationTabInfo) obj).toList());
            return;
        }
        if (obj instanceof BizPOIInfo) {
            stream.write(131);
            writeValue(stream, ((BizPOIInfo) obj).toList());
            return;
        }
        if (obj instanceof BizPayAlbum) {
            stream.write(132);
            writeValue(stream, ((BizPayAlbum) obj).toList());
            return;
        }
        if (obj instanceof Conversation) {
            stream.write(133);
            writeValue(stream, ((Conversation) obj).toList());
            return;
        }
        if (obj instanceof NotifyMsg) {
            stream.write(134);
            writeValue(stream, ((NotifyMsg) obj).toList());
            return;
        }
        if (obj instanceof NotifyTabInfo) {
            stream.write(135);
            writeValue(stream, ((NotifyTabInfo) obj).toList());
            return;
        }
        if (obj instanceof PersonalCenterGroupInfo) {
            stream.write(136);
            writeValue(stream, ((PersonalCenterGroupInfo) obj).toList());
            return;
        }
        if (obj instanceof PersonalCenterJumpInfo) {
            stream.write(137);
            writeValue(stream, ((PersonalCenterJumpInfo) obj).toList());
            return;
        }
        if (obj instanceof PersonalCenterJumpPhotoInfo) {
            stream.write(138);
            writeValue(stream, ((PersonalCenterJumpPhotoInfo) obj).toList());
        } else if (obj instanceof PersonalCenterSingleTabInfo) {
            stream.write(139);
            writeValue(stream, ((PersonalCenterSingleTabInfo) obj).toList());
        } else if (!(obj instanceof PersonalCenterTabInfo)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(140);
            writeValue(stream, ((PersonalCenterTabInfo) obj).toList());
        }
    }
}

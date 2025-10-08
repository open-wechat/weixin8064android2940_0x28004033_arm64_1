package com.tencent.pigeon.biz_base;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizBaseCallbackApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "Loh5/f0;", "writeValue", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class BizBaseCallbackApiCodec extends StandardMessageCodec {
    public static final BizBaseCallbackApiCodec INSTANCE = new BizBaseCallbackApiCodec();

    private BizBaseCallbackApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        o.g(buffer, "buffer");
        if (type == -128) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return BizFinderLiveInfo.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -127) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return BizNotifyInfo.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -126) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return BizNotifyTipsInfo.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -125) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return Finder_Data.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -124) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return FlowListArticleItemData.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -123) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return FlowListFinderItemData.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -122) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return FlowListItemData.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -121) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return MassSendCardMsg.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -120) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return MassSendCardMsg.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -119) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return MassSendCardMsgItem.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type == -118) {
            Object value11 = readValue(buffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return MockCanvasModel.INSTANCE.fromList(list11);
            }
            return null;
        }
        if (type == -117) {
            Object value12 = readValue(buffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return NativeBizCreationInfo.INSTANCE.fromList(list12);
            }
            return null;
        }
        if (type != -116) {
            return super.readValueOfType(type, buffer);
        }
        Object value13 = readValue(buffer);
        List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
        if (list13 != null) {
            return WeApp_Data.INSTANCE.fromList(list13);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        o.g(stream, "stream");
        if (obj instanceof BizFinderLiveInfo) {
            stream.write(128);
            writeValue(stream, ((BizFinderLiveInfo) obj).toList());
            return;
        }
        if (obj instanceof BizNotifyInfo) {
            stream.write(129);
            writeValue(stream, ((BizNotifyInfo) obj).toList());
            return;
        }
        if (obj instanceof BizNotifyTipsInfo) {
            stream.write(130);
            writeValue(stream, ((BizNotifyTipsInfo) obj).toList());
            return;
        }
        if (obj instanceof Finder_Data) {
            stream.write(131);
            writeValue(stream, ((Finder_Data) obj).toList());
            return;
        }
        if (obj instanceof FlowListArticleItemData) {
            stream.write(132);
            writeValue(stream, ((FlowListArticleItemData) obj).toList());
            return;
        }
        if (obj instanceof FlowListFinderItemData) {
            stream.write(133);
            writeValue(stream, ((FlowListFinderItemData) obj).toList());
            return;
        }
        if (obj instanceof FlowListItemData) {
            stream.write(134);
            writeValue(stream, ((FlowListItemData) obj).toList());
            return;
        }
        boolean z16 = obj instanceof MassSendCardMsg;
        if (z16) {
            stream.write(135);
            writeValue(stream, ((MassSendCardMsg) obj).toList());
            return;
        }
        if (z16) {
            stream.write(136);
            writeValue(stream, ((MassSendCardMsg) obj).toList());
            return;
        }
        if (obj instanceof MassSendCardMsgItem) {
            stream.write(137);
            writeValue(stream, ((MassSendCardMsgItem) obj).toList());
            return;
        }
        if (obj instanceof MockCanvasModel) {
            stream.write(138);
            writeValue(stream, ((MockCanvasModel) obj).toList());
        } else if (obj instanceof NativeBizCreationInfo) {
            stream.write(139);
            writeValue(stream, ((NativeBizCreationInfo) obj).toList());
        } else if (!(obj instanceof WeApp_Data)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(140);
            writeValue(stream, ((WeApp_Data) obj).toList());
        }
    }
}

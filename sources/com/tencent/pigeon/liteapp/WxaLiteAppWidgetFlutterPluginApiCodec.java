package com.tencent.pigeon.liteapp;

import com.tencent.thumbplayer.api.TPOptionalID;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetFlutterPluginApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "Loh5/f0;", "writeValue", "<init>", "()V", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class WxaLiteAppWidgetFlutterPluginApiCodec extends StandardMessageCodec {
    public static final WxaLiteAppWidgetFlutterPluginApiCodec INSTANCE = new WxaLiteAppWidgetFlutterPluginApiCodec();

    private WxaLiteAppWidgetFlutterPluginApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        o.g(buffer, "buffer");
        if (type == -128) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return WxaLiteAppWidgetCheckAndGetLiteAppPathMessage.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -127) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return WxaLiteAppWidgetCloseWindowMessage.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -126) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return WxaLiteAppWidgetCreateStoreMessage.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -125) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return WxaLiteAppWidgetCreateStoreWithPkgPathMessage.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -124) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return WxaLiteAppWidgetDestroyMessage.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -123) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return WxaLiteAppWidgetDispatchStoreMessage.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -122) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return WxaLiteAppWidgetGenLiteAppUuidMessage.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -121) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return WxaLiteAppWidgetNavigateBackMessage.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -120) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return WxaLiteAppWidgetPublishEventToTopPageMessage.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -119) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return WxaLiteAppWidgetPublishGlobalEventMessage.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type == -118) {
            Object value11 = readValue(buffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage.INSTANCE.fromList(list11);
            }
            return null;
        }
        if (type == -117) {
            Object value12 = readValue(buffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return WxaLiteAppWidgetPublishGlobalEventToAllMessage.INSTANCE.fromList(list12);
            }
            return null;
        }
        if (type == -116) {
            Object value13 = readValue(buffer);
            List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
            if (list13 != null) {
                return WxaLiteAppWidgetPublishGlobalEventToTopPageMessage.INSTANCE.fromList(list13);
            }
            return null;
        }
        if (type == -115) {
            Object value14 = readValue(buffer);
            List<? extends Object> list14 = value14 instanceof List ? (List) value14 : null;
            if (list14 != null) {
                return WxaLiteAppWidgetReleaseStoreMessage.INSTANCE.fromList(list14);
            }
            return null;
        }
        if (type == -114) {
            Object value15 = readValue(buffer);
            List<? extends Object> list15 = value15 instanceof List ? (List) value15 : null;
            if (list15 != null) {
                return WxaLiteAppWidgetSetForbidRightGestureEnableMessage.INSTANCE.fromList(list15);
            }
            return null;
        }
        if (type == -113) {
            Object value16 = readValue(buffer);
            List<? extends Object> list16 = value16 instanceof List ? (List) value16 : null;
            if (list16 != null) {
                return WxaLiteAppWidgetShowViewMessage.INSTANCE.fromList(list16);
            }
            return null;
        }
        if (type == -112) {
            Object value17 = readValue(buffer);
            List<? extends Object> list17 = value17 instanceof List ? (List) value17 : null;
            if (list17 != null) {
                return WxaLiteAppWidgetStoreIsAliveMessage.INSTANCE.fromList(list17);
            }
            return null;
        }
        if (type == -111) {
            Object value18 = readValue(buffer);
            List<? extends Object> list18 = value18 instanceof List ? (List) value18 : null;
            if (list18 != null) {
                return WxaLiteAppWidgetSubscribeStoreMessage.INSTANCE.fromList(list18);
            }
            return null;
        }
        if (type == -110) {
            Object value19 = readValue(buffer);
            List<? extends Object> list19 = value19 instanceof List ? (List) value19 : null;
            if (list19 != null) {
                return WxaLiteAppWidgetTapEventMessage.INSTANCE.fromList(list19);
            }
            return null;
        }
        if (type == -109) {
            Object value20 = readValue(buffer);
            List<? extends Object> list20 = value20 instanceof List ? (List) value20 : null;
            if (list20 != null) {
                return WxaLiteAppWidgetUnsubscribeStoreMessage.INSTANCE.fromList(list20);
            }
            return null;
        }
        if (type != -108) {
            return super.readValueOfType(type, buffer);
        }
        Object value21 = readValue(buffer);
        List<? extends Object> list21 = value21 instanceof List ? (List) value21 : null;
        if (list21 != null) {
            return WxaLiteAppWidgetUpdatePopGestureEnableMessage.INSTANCE.fromList(list21);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        o.g(stream, "stream");
        if (obj instanceof WxaLiteAppWidgetCheckAndGetLiteAppPathMessage) {
            stream.write(128);
            writeValue(stream, ((WxaLiteAppWidgetCheckAndGetLiteAppPathMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetCloseWindowMessage) {
            stream.write(129);
            writeValue(stream, ((WxaLiteAppWidgetCloseWindowMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetCreateStoreMessage) {
            stream.write(130);
            writeValue(stream, ((WxaLiteAppWidgetCreateStoreMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetCreateStoreWithPkgPathMessage) {
            stream.write(131);
            writeValue(stream, ((WxaLiteAppWidgetCreateStoreWithPkgPathMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetDestroyMessage) {
            stream.write(132);
            writeValue(stream, ((WxaLiteAppWidgetDestroyMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetDispatchStoreMessage) {
            stream.write(133);
            writeValue(stream, ((WxaLiteAppWidgetDispatchStoreMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetGenLiteAppUuidMessage) {
            stream.write(134);
            writeValue(stream, ((WxaLiteAppWidgetGenLiteAppUuidMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetNavigateBackMessage) {
            stream.write(135);
            writeValue(stream, ((WxaLiteAppWidgetNavigateBackMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetPublishEventToTopPageMessage) {
            stream.write(136);
            writeValue(stream, ((WxaLiteAppWidgetPublishEventToTopPageMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetPublishGlobalEventMessage) {
            stream.write(137);
            writeValue(stream, ((WxaLiteAppWidgetPublishGlobalEventMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage) {
            stream.write(138);
            writeValue(stream, ((WxaLiteAppWidgetPublishGlobalEventToAllByAppIdMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetPublishGlobalEventToAllMessage) {
            stream.write(139);
            writeValue(stream, ((WxaLiteAppWidgetPublishGlobalEventToAllMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetPublishGlobalEventToTopPageMessage) {
            stream.write(140);
            writeValue(stream, ((WxaLiteAppWidgetPublishGlobalEventToTopPageMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetReleaseStoreMessage) {
            stream.write(141);
            writeValue(stream, ((WxaLiteAppWidgetReleaseStoreMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetSetForbidRightGestureEnableMessage) {
            stream.write(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
            writeValue(stream, ((WxaLiteAppWidgetSetForbidRightGestureEnableMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetShowViewMessage) {
            stream.write(TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER);
            writeValue(stream, ((WxaLiteAppWidgetShowViewMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetStoreIsAliveMessage) {
            stream.write(144);
            writeValue(stream, ((WxaLiteAppWidgetStoreIsAliveMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetSubscribeStoreMessage) {
            stream.write(145);
            writeValue(stream, ((WxaLiteAppWidgetSubscribeStoreMessage) obj).toList());
            return;
        }
        if (obj instanceof WxaLiteAppWidgetTapEventMessage) {
            stream.write(146);
            writeValue(stream, ((WxaLiteAppWidgetTapEventMessage) obj).toList());
        } else if (obj instanceof WxaLiteAppWidgetUnsubscribeStoreMessage) {
            stream.write(147);
            writeValue(stream, ((WxaLiteAppWidgetUnsubscribeStoreMessage) obj).toList());
        } else if (!(obj instanceof WxaLiteAppWidgetUpdatePopGestureEnableMessage)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(148);
            writeValue(stream, ((WxaLiteAppWidgetUpdatePopGestureEnableMessage) obj).toList());
        }
    }
}

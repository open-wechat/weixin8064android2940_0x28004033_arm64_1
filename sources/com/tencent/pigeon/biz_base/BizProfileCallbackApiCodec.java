package com.tencent.pigeon.biz_base;

import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0014\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizProfileCallbackApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "Loh5/f0;", "writeValue", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class BizProfileCallbackApiCodec extends StandardMessageCodec {
    public static final BizProfileCallbackApiCodec INSTANCE = new BizProfileCallbackApiCodec();

    private BizProfileCallbackApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        o.g(buffer, "buffer");
        if (type == -128) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return BizArticleInfo.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -127) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return BizChattingJumpInfo.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -126) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return BizEnterStatusInfo.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -125) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return BizFinderJumpInfo.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -124) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return BizFinderLiveInfo.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -123) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return BizFinderLiveStats.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -122) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return BizFinderPigeonInfo.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -121) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return BizMinimizeInfo.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -120) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return BizNotifyInfo.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -119) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return BizNotifyTipsInfo.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type == -118) {
            Object value11 = readValue(buffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return BizProfileJumpInfo.INSTANCE.fromList(list11);
            }
            return null;
        }
        if (type == -117) {
            Object value12 = readValue(buffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return BizRecFollowActionInfo.INSTANCE.fromList(list12);
            }
            return null;
        }
        if (type == -116) {
            Object value13 = readValue(buffer);
            List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
            if (list13 != null) {
                return BizRect.INSTANCE.fromList(list13);
            }
            return null;
        }
        if (type == -115) {
            Object value14 = readValue(buffer);
            List<? extends Object> list14 = value14 instanceof List ? (List) value14 : null;
            if (list14 != null) {
                return BizTLPlayerInfo.INSTANCE.fromList(list14);
            }
            return null;
        }
        if (type == -114) {
            Object value15 = readValue(buffer);
            List<? extends Object> list15 = value15 instanceof List ? (List) value15 : null;
            if (list15 != null) {
                return BizTLTextureInfo.INSTANCE.fromList(list15);
            }
            return null;
        }
        if (type == -113) {
            Object value16 = readValue(buffer);
            List<? extends Object> list16 = value16 instanceof List ? (List) value16 : null;
            if (list16 != null) {
                return ContactInfo.INSTANCE.fromList(list16);
            }
            return null;
        }
        if (type == -112) {
            Object value17 = readValue(buffer);
            List<? extends Object> list17 = value17 instanceof List ? (List) value17 : null;
            if (list17 != null) {
                return FinderLivePlayInfo.INSTANCE.fromList(list17);
            }
            return null;
        }
        if (type == -111) {
            Object value18 = readValue(buffer);
            List<? extends Object> list18 = value18 instanceof List ? (List) value18 : null;
            if (list18 != null) {
                return FinderPageJumpInfo.INSTANCE.fromList(list18);
            }
            return null;
        }
        if (type == -110) {
            Object value19 = readValue(buffer);
            List<? extends Object> list19 = value19 instanceof List ? (List) value19 : null;
            if (list19 != null) {
                return FinderVideoPlayInfo.INSTANCE.fromList(list19);
            }
            return null;
        }
        if (type == -109) {
            Object value20 = readValue(buffer);
            List<? extends Object> list20 = value20 instanceof List ? (List) value20 : null;
            if (list20 != null) {
                return Finder_Data.INSTANCE.fromList(list20);
            }
            return null;
        }
        if (type == -108) {
            Object value21 = readValue(buffer);
            List<? extends Object> list21 = value21 instanceof List ? (List) value21 : null;
            if (list21 != null) {
                return FlowListArticleItemData.INSTANCE.fromList(list21);
            }
            return null;
        }
        if (type == -107) {
            Object value22 = readValue(buffer);
            List<? extends Object> list22 = value22 instanceof List ? (List) value22 : null;
            if (list22 != null) {
                return FlowListFinderItemData.INSTANCE.fromList(list22);
            }
            return null;
        }
        if (type == -106) {
            Object value23 = readValue(buffer);
            List<? extends Object> list23 = value23 instanceof List ? (List) value23 : null;
            if (list23 != null) {
                return FlowListItemData.INSTANCE.fromList(list23);
            }
            return null;
        }
        if (type == -105) {
            Object value24 = readValue(buffer);
            List<? extends Object> list24 = value24 instanceof List ? (List) value24 : null;
            if (list24 != null) {
                return MassSendCardMsg.INSTANCE.fromList(list24);
            }
            return null;
        }
        if (type == -104) {
            Object value25 = readValue(buffer);
            List<? extends Object> list25 = value25 instanceof List ? (List) value25 : null;
            if (list25 != null) {
                return MassSendCardMsgItem.INSTANCE.fromList(list25);
            }
            return null;
        }
        if (type == -103) {
            Object value26 = readValue(buffer);
            List<? extends Object> list26 = value26 instanceof List ? (List) value26 : null;
            if (list26 != null) {
                return MiniProgramLaunchBundle.INSTANCE.fromList(list26);
            }
            return null;
        }
        if (type == -102) {
            Object value27 = readValue(buffer);
            List<? extends Object> list27 = value27 instanceof List ? (List) value27 : null;
            if (list27 != null) {
                return MockCanvasModel.INSTANCE.fromList(list27);
            }
            return null;
        }
        if (type == -101) {
            Object value28 = readValue(buffer);
            List<? extends Object> list28 = value28 instanceof List ? (List) value28 : null;
            if (list28 != null) {
                return NativeBizCreationInfo.INSTANCE.fromList(list28);
            }
            return null;
        }
        if (type == -100) {
            Object value29 = readValue(buffer);
            List<? extends Object> list29 = value29 instanceof List ? (List) value29 : null;
            if (list29 != null) {
                return NetworkInfo.INSTANCE.fromList(list29);
            }
            return null;
        }
        if (type == -99) {
            Object value30 = readValue(buffer);
            List<? extends Object> list30 = value30 instanceof List ? (List) value30 : null;
            if (list30 != null) {
                return OftenReadAccountInfo.INSTANCE.fromList(list30);
            }
            return null;
        }
        if (type == -98) {
            Object value31 = readValue(buffer);
            List<? extends Object> list31 = value31 instanceof List ? (List) value31 : null;
            if (list31 != null) {
                return OpenFlowListParams.INSTANCE.fromList(list31);
            }
            return null;
        }
        if (type == -97) {
            Object value32 = readValue(buffer);
            List<? extends Object> list32 = value32 instanceof List ? (List) value32 : null;
            if (list32 != null) {
                return RecycleCardPigeon.INSTANCE.fromList(list32);
            }
            return null;
        }
        if (type != -96) {
            return super.readValueOfType(type, buffer);
        }
        Object value33 = readValue(buffer);
        List<? extends Object> list33 = value33 instanceof List ? (List) value33 : null;
        if (list33 != null) {
            return WeApp_Data.INSTANCE.fromList(list33);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        o.g(stream, "stream");
        if (obj instanceof BizArticleInfo) {
            stream.write(128);
            writeValue(stream, ((BizArticleInfo) obj).toList());
            return;
        }
        if (obj instanceof BizChattingJumpInfo) {
            stream.write(129);
            writeValue(stream, ((BizChattingJumpInfo) obj).toList());
            return;
        }
        if (obj instanceof BizEnterStatusInfo) {
            stream.write(130);
            writeValue(stream, ((BizEnterStatusInfo) obj).toList());
            return;
        }
        if (obj instanceof BizFinderJumpInfo) {
            stream.write(131);
            writeValue(stream, ((BizFinderJumpInfo) obj).toList());
            return;
        }
        if (obj instanceof BizFinderLiveInfo) {
            stream.write(132);
            writeValue(stream, ((BizFinderLiveInfo) obj).toList());
            return;
        }
        if (obj instanceof BizFinderLiveStats) {
            stream.write(133);
            writeValue(stream, ((BizFinderLiveStats) obj).toList());
            return;
        }
        if (obj instanceof BizFinderPigeonInfo) {
            stream.write(134);
            writeValue(stream, ((BizFinderPigeonInfo) obj).toList());
            return;
        }
        if (obj instanceof BizMinimizeInfo) {
            stream.write(135);
            writeValue(stream, ((BizMinimizeInfo) obj).toList());
            return;
        }
        if (obj instanceof BizNotifyInfo) {
            stream.write(136);
            writeValue(stream, ((BizNotifyInfo) obj).toList());
            return;
        }
        if (obj instanceof BizNotifyTipsInfo) {
            stream.write(137);
            writeValue(stream, ((BizNotifyTipsInfo) obj).toList());
            return;
        }
        if (obj instanceof BizProfileJumpInfo) {
            stream.write(138);
            writeValue(stream, ((BizProfileJumpInfo) obj).toList());
            return;
        }
        if (obj instanceof BizRecFollowActionInfo) {
            stream.write(139);
            writeValue(stream, ((BizRecFollowActionInfo) obj).toList());
            return;
        }
        if (obj instanceof BizRect) {
            stream.write(140);
            writeValue(stream, ((BizRect) obj).toList());
            return;
        }
        if (obj instanceof BizTLPlayerInfo) {
            stream.write(141);
            writeValue(stream, ((BizTLPlayerInfo) obj).toList());
            return;
        }
        if (obj instanceof BizTLTextureInfo) {
            stream.write(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
            writeValue(stream, ((BizTLTextureInfo) obj).toList());
            return;
        }
        if (obj instanceof ContactInfo) {
            stream.write(TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER);
            writeValue(stream, ((ContactInfo) obj).toList());
            return;
        }
        if (obj instanceof FinderLivePlayInfo) {
            stream.write(144);
            writeValue(stream, ((FinderLivePlayInfo) obj).toList());
            return;
        }
        if (obj instanceof FinderPageJumpInfo) {
            stream.write(145);
            writeValue(stream, ((FinderPageJumpInfo) obj).toList());
            return;
        }
        if (obj instanceof FinderVideoPlayInfo) {
            stream.write(146);
            writeValue(stream, ((FinderVideoPlayInfo) obj).toList());
            return;
        }
        if (obj instanceof Finder_Data) {
            stream.write(147);
            writeValue(stream, ((Finder_Data) obj).toList());
            return;
        }
        if (obj instanceof FlowListArticleItemData) {
            stream.write(148);
            writeValue(stream, ((FlowListArticleItemData) obj).toList());
            return;
        }
        if (obj instanceof FlowListFinderItemData) {
            stream.write(u1.CTRL_INDEX);
            writeValue(stream, ((FlowListFinderItemData) obj).toList());
            return;
        }
        if (obj instanceof FlowListItemData) {
            stream.write(150);
            writeValue(stream, ((FlowListItemData) obj).toList());
            return;
        }
        if (obj instanceof MassSendCardMsg) {
            stream.write(151);
            writeValue(stream, ((MassSendCardMsg) obj).toList());
            return;
        }
        if (obj instanceof MassSendCardMsgItem) {
            stream.write(152);
            writeValue(stream, ((MassSendCardMsgItem) obj).toList());
            return;
        }
        if (obj instanceof MiniProgramLaunchBundle) {
            stream.write(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
            writeValue(stream, ((MiniProgramLaunchBundle) obj).toList());
            return;
        }
        if (obj instanceof MockCanvasModel) {
            stream.write(154);
            writeValue(stream, ((MockCanvasModel) obj).toList());
            return;
        }
        if (obj instanceof NativeBizCreationInfo) {
            stream.write(155);
            writeValue(stream, ((NativeBizCreationInfo) obj).toList());
            return;
        }
        if (obj instanceof NetworkInfo) {
            stream.write(156);
            writeValue(stream, ((NetworkInfo) obj).toList());
            return;
        }
        if (obj instanceof OftenReadAccountInfo) {
            stream.write(157);
            writeValue(stream, ((OftenReadAccountInfo) obj).toList());
            return;
        }
        if (obj instanceof OpenFlowListParams) {
            stream.write(158);
            writeValue(stream, ((OpenFlowListParams) obj).toList());
        } else if (obj instanceof RecycleCardPigeon) {
            stream.write(e0.CTRL_INDEX);
            writeValue(stream, ((RecycleCardPigeon) obj).toList());
        } else if (!(obj instanceof WeApp_Data)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(160);
            writeValue(stream, ((WeApp_Data) obj).toList());
        }
    }
}

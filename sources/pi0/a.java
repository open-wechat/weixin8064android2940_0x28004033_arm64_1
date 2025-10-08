package pi0;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f327458a = new a();

    public final String a(int i16) {
        if (i16 == 0) {
            return "\u65e0\u9519\u8bef";
        }
        if (i16 == -1328) {
            return "\u8bbe\u7f6e\u7684 buffer type \u4e0d\u652f\u6301";
        }
        if (i16 == -1327) {
            return "\u8bbe\u7f6e\u7684 pixel format \u4e0d\u652f\u6301";
        }
        switch (i16) {
            case -102015:
                return "\u6ca1\u6709\u6743\u9650\u4e0a\u884c\u8f85\u8def";
            case -100013:
                return "\u670d\u52a1\u4e0d\u53ef\u7528\u3002\u8bf7\u68c0\u67e5\uff1a\u5957\u9910\u5305\u5269\u4f59\u5206\u949f\u6570\u662f\u5426\u5927\u4e8e0\uff0c\u817e\u8baf\u4e91\u8d26\u53f7\u662f\u5426\u6b20\u8d39";
            case -3330:
                return "\u5f53\u524d\u662f\u89c2\u4f17\u89d2\u8272\uff0c\u4e0d\u80fd\u8bf7\u6c42\u6216\u65ad\u5f00\u8de8\u623f\u8fde\u9ea6\uff0c\u9700\u8981\u5148 switchRole() \u5230\u4e3b\u64ad";
            case -3308:
                return "\u8bf7\u6c42\u8fdb\u623f\u8d85\u65f6\uff0c\u8bf7\u68c0\u67e5\u7f51\u7edc";
            case -3301:
                return "\u8fdb\u5165\u623f\u95f4\u5931\u8d25";
            case TXLiveConstants.PLAY_ERR_NET_DISCONNECT /* -2301 */:
                return "\u76f4\u64ad\uff0c\u7f51\u7edc\u65ad\u8fde\uff0c\u4e14\u7ecf\u591a\u6b21\u91cd\u8fde\u62a2\u6551\u65e0\u6548\uff0c\u53ef\u4ee5\u653e\u5f03\u6cbb\u7597\uff0c\u66f4\u591a\u91cd\u8bd5\u8bf7\u81ea\u884c\u91cd\u542f\u64ad\u653e";
            case TXLiteAVCode.ERR_SPEAKER_STOP_FAIL /* -1323 */:
                return "\u505c\u6b62\u626c\u58f0\u5668\u5931\u8d25";
            case TXLiteAVCode.ERR_SPEAKER_SET_PARAM_FAIL /* -1322 */:
                return "\u626c\u58f0\u5668\u8bbe\u7f6e\u53c2\u6570\u5931\u8d25";
            case TXLiteAVCode.ERR_SPEAKER_START_FAIL /* -1321 */:
                return "\u6253\u5f00\u626c\u58f0\u5668\u5931\u8d25\uff0c\u4f8b\u5982\u5728 Windows \u6216 Mac \u8bbe\u5907\uff0c\u626c\u58f0\u5668\u7684\u914d\u7f6e\u7a0b\u5e8f\uff08\u9a71\u52a8\u7a0b\u5e8f\uff09\u5f02\u5e38\uff0c\u7981\u7528\u540e\u91cd\u65b0\u542f\u7528\u8bbe\u5907\uff0c\u6216\u8005\u91cd\u542f\u673a\u5668\uff0c\u6216\u8005\u66f4\u65b0\u914d\u7f6e\u7a0b\u5e8f";
            case TXLiteAVCode.ERR_MIC_STOP_FAIL /* -1320 */:
                return "\u505c\u6b62\u9ea6\u514b\u98ce\u5931\u8d25";
            case -1319:
                return "\u9ea6\u514b\u98ce\u6b63\u5728\u88ab\u5360\u7528\u4e2d\uff0c\u4f8b\u5982\u79fb\u52a8\u8bbe\u5907\u6b63\u5728\u901a\u8bdd\u65f6\uff0c\u6253\u5f00\u9ea6\u514b\u98ce\u4f1a\u5931\u8d25";
            case TXLiteAVCode.ERR_MIC_SET_PARAM_FAIL /* -1318 */:
                return "\u9ea6\u514b\u98ce\u8bbe\u7f6e\u53c2\u6570\u5931\u8d25";
            case -1317:
                return "\u9ea6\u514b\u98ce\u8bbe\u5907\u672a\u6388\u6743\uff0c\u901a\u5e38\u5728\u79fb\u52a8\u8bbe\u5907\u51fa\u73b0\uff0c\u53ef\u80fd\u662f\u6743\u9650\u88ab\u7528\u6237\u62d2\u7edd\u4e86";
            case -1316:
                return "\u6444\u50cf\u5934\u6b63\u5728\u88ab\u5360\u7528\u4e2d\uff0c\u53ef\u5c1d\u8bd5\u6253\u5f00\u5176\u4ed6\u6444\u50cf\u5934";
            case TXLiteAVCode.ERR_CAMERA_SET_PARAM_FAIL /* -1315 */:
                return "\u6444\u50cf\u5934\u53c2\u6570\u8bbe\u7f6e\u51fa\u9519\uff08\u53c2\u6570\u4e0d\u652f\u6301\u6216\u5176\u5b83\uff09";
            case -1314:
                return "\u6444\u50cf\u5934\u8bbe\u5907\u672a\u6388\u6743\uff0c\u901a\u5e38\u5728\u79fb\u52a8\u8bbe\u5907\u51fa\u73b0\uff0c\u53ef\u80fd\u662f\u6743\u9650\u88ab\u7528\u6237\u62d2\u7edd\u4e86";
            case TXLiveConstants.PUSH_ERR_INVALID_ADDRESS /* -1313 */:
                return "\u76f4\u64ad\uff0c\u63a8\u6d41\u5730\u5740\u975e\u6cd5\uff0c\u4f8b\u5982\u4e0d\u662f RTMP \u534f\u8bae\u7684\u5730\u5740";
            case 0:
                return "\u65e0\u9519\u8bef";
            case 1107:
                return "\u5f53\u524d CPU \u4f7f\u7528\u7387\u592a\u9ad8\uff0c\u65e0\u6cd5\u6ee1\u8db3\u8f6f\u4ef6\u7f16\u7801\u9700\u6c42\uff0c\u81ea\u52a8\u5207\u6362\u5230\u786c\u4ef6\u7f16\u7801";
            case 1109:
                return "\u8f6f\u7f16\u7801\u542f\u52a8\u5931\u8d25";
            case 2001:
                return "\u76f4\u64ad\uff0c\u5df2\u7ecf\u8fde\u63a5 RTMP \u62c9\u6d41\u670d\u52a1\u5668";
            case 2002:
                return "\u76f4\u64ad\uff0c\u5df2\u7ecf\u4e0e RTMP \u670d\u52a1\u5668\u63e1\u624b\u5b8c\u6bd5\uff0c\u5f00\u59cb\u62c9\u6d41";
            case 2003:
                return "\u6e32\u67d3\u9996\u4e2a\u89c6\u9891\u6570\u636e\u5305\uff08IDR\uff09";
            case 2004:
                return "\u89c6\u9891\u64ad\u653e\u5f00\u59cb";
            case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                return "\u89c6\u9891\u64ad\u653e\u8fdb\u5ea6";
            case TXLiveConstants.PLAY_EVT_PLAY_END /* 2006 */:
                return "\u89c6\u9891\u64ad\u653e\u7ed3\u675f";
            case TXLiveConstants.PLAY_EVT_PLAY_LOADING /* 2007 */:
                return "\u89c6\u9891\u64ad\u653e loading";
            case 2008:
                return "\u89e3\u7801\u5668\u542f\u52a8";
            case TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION /* 2009 */:
                return "\u4e0b\u884c\u89c6\u9891\u5206\u8fa8\u7387\u6539\u53d8";
            case TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC /* 2010 */:
                return "\u70b9\u64ad\uff0c\u83b7\u53d6\u70b9\u64ad\u6587\u4ef6\u4fe1\u606f\u6210\u529f";
            case TXLiveConstants.PLAY_EVT_CHANGE_ROTATION /* 2011 */:
                return "\u89c6\u9891\u65cb\u8f6c\u89d2\u5ea6\u53d1\u751f\u6539\u53d8";
            case TXLiveConstants.PLAY_EVT_GET_MESSAGE /* 2012 */:
                return "\u6d88\u606f\u4e8b\u4ef6";
            case TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED /* 2013 */:
                return "\u70b9\u64ad\uff0c\u89c6\u9891\u52a0\u8f7d\u5b8c\u6bd5";
            case TXLiveConstants.PLAY_EVT_VOD_LOADING_END /* 2014 */:
                return "\u70b9\u64ad\uff0cloading \u7ed3\u675f";
            case TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC /* 2015 */:
                return "\u76f4\u64ad\uff0c\u5207\u6d41\u6210\u529f\uff08\u5207\u6d41\u53ef\u4ee5\u64ad\u653e\u4e0d\u540c\u753b\u9762\u5927\u5c0f\u7684\u89c6\u9891\uff09";
            case TXLiveConstants.PLAY_EVT_GET_METADATA /* 2028 */:
                return "\u89c6\u9891\u6d41MetaData\u4e8b\u4ef6";
            case 2101:
                return "\u5f53\u524d\u89c6\u9891\u5e27\u89e3\u7801\u5931\u8d25\u3002";
            case 2102:
                return "\u5f53\u524d\u97f3\u9891\u5e27\u89e3\u7801\u5931\u8d25\u3002";
            case TXLiveConstants.PLAY_WARNING_RECONNECT /* 2103 */:
                return "\u76f4\u64ad\uff0c\u7f51\u7edc\u65ad\u8fde; \u5df2\u542f\u52a8\u81ea\u52a8\u91cd\u8fde\uff08\u81ea\u52a8\u91cd\u8fde\u8fde\u7eed\u5931\u8d25\u8d85\u8fc7\u4e09\u6b21\u4f1a\u653e\u5f03\uff09";
            case 2105:
                return "\u5f53\u524d\u89c6\u9891\u64ad\u653e\u51fa\u73b0\u5361\u987f\u3002";
            case 2106:
                return "\u786c\u89e3\u542f\u52a8\u5931\u8d25\uff0c\u91c7\u7528\u8f6f\u89e3\u7801";
            case 2108:
                return "\u5f53\u524d\u6d41\u786c\u89e3\u7b2c\u4e00\u4e2a I \u5e27\u5931\u8d25\uff0cSDK \u81ea\u52a8\u5207\u8f6f\u89e3";
            case TXLiteAVCode.WARNING_SW_DECODER_START_FAIL /* 2109 */:
                return "\u8f6f\u89e3\u7801\u5668\u542f\u52a8\u5931\u8d25";
            case 2110:
                return "\u89c6\u9891\u6e32\u67d3\u5931\u8d25";
            case 3001:
                return "\u76f4\u64ad\uff0cDNS \u89e3\u6790\u5931\u8d25";
            case 3002:
                return "\u76f4\u64ad\uff0c\u670d\u52a1\u5668\u8fde\u63a5\u5931\u8d25";
            case 3003:
                return "\u76f4\u64ad\uff0c\u4e0e RTMP \u670d\u52a1\u5668\u63e1\u624b\u5931\u8d25";
            case 3004:
                return "\u76f4\u64ad\uff0c\u670d\u52a1\u5668\u4e3b\u52a8\u65ad\u5f00";
            case 3005:
                return "\u76f4\u64ad\uff0cRTMP \u8bfb/\u5199\u5931\u8d25\uff0c\u5c06\u4f1a\u65ad\u5f00\u8fde\u63a5";
            default:
                switch (i16) {
                    case -3328:
                        return "\u65e0\u6548\u53c2\u6570";
                    case -3327:
                        return "\u8bf7\u6c42\u9000\u51fa\u8fde\u9ea6\u8d85\u65f6";
                    case -3326:
                        return "\u8bf7\u6c42\u8fde\u9ea6\u8d85\u65f6";
                    default:
                        switch (i16) {
                            case -3322:
                                return "\u65c1\u8def\u8f6c\u63a8\u56de\u5305\u5f02\u5e38";
                            case -3321:
                                return "\u65c1\u8def\u8f6c\u63a8\u8bf7\u6c42\u8d85\u65f6";
                            case -3320:
                                return "\u8fdb\u623f\u53c2\u6570 userSig \u4e0d\u6b63\u786e";
                            case -3319:
                                return "\u8fdb\u623f\u53c2\u6570 userID \u4e0d\u6b63\u786e";
                            case -3318:
                                return "\u8fdb\u623f\u53c2\u6570 roomId \u9519\u8bef";
                            case -3317:
                                return "\u8fdb\u623f\u53c2\u6570 sdkAppId \u9519\u8bef";
                            case -3316:
                                return "\u8fdb\u623f\u53c2\u6570\u4e3a\u7a7a\uff0c\u8bf7\u68c0\u67e5 enterRoom:appScene: \u63a5\u53e3\u8c03\u7528\u662f\u5426\u4f20\u5165\u6709\u6548\u7684 param";
                            default:
                                switch (i16) {
                                    case TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL /* -2307 */:
                                        return "\u76f4\u64ad\uff0c\u5207\u6d41\u5931\u8d25\uff08\u5207\u6d41\u53ef\u4ee5\u64ad\u653e\u4e0d\u540c\u753b\u9762\u5927\u5c0f\u7684\u89c6\u9891\uff09";
                                    case TXLiveConstants.PLAY_ERR_GET_PLAYINFO_FAIL /* -2306 */:
                                        return "\u70b9\u64ad\uff0c\u83b7\u53d6\u70b9\u64ad\u6587\u4ef6\u4fe1\u606f\u5931\u8d25";
                                    case TXLiveConstants.PLAY_ERR_HLS_KEY /* -2305 */:
                                        return "\u70b9\u64ad\uff0c\u97f3\u89c6\u9891\u6d41\u89e3\u5bc6\u5931\u8d25";
                                    case -2304:
                                        return "H265 \u89e3\u7801\u5931\u8d25";
                                    case TXLiveConstants.PLAY_ERR_FILE_NOT_FOUND /* -2303 */:
                                        return "\u64ad\u653e\u7684\u6587\u4ef6\u4e0d\u5b58\u5728";
                                    default:
                                        switch (i16) {
                                            case -1309:
                                                return "\u5f55\u5c4f\u5931\u8d25\uff0c\u5728 Android \u5e73\u53f0\uff0c\u9700\u89815.0\u4ee5\u4e0a\u7684\u7cfb\u7edf";
                                            case -1308:
                                                return "\u5f00\u59cb\u5f55\u5c4f\u5931\u8d25\uff0c\u5982\u679c\u5728\u79fb\u52a8\u8bbe\u5907\u51fa\u73b0\uff0c\u53ef\u80fd\u662f\u6743\u9650\u88ab\u7528\u6237\u62d2\u7edd\u4e86\uff0c\u5982\u679c\u5728 Windows \u6216 Mac \u7cfb\u7edf\u7684\u8bbe\u5907\u51fa\u73b0\uff0c\u8bf7\u68c0\u67e5\u5f55\u5c4f\u63a5\u53e3\u7684\u53c2\u6570\u662f\u5426\u7b26\u5408\u8981\u6c42";
                                            case TXLiveConstants.PUSH_ERR_NET_DISCONNECT /* -1307 */:
                                                return "\u76f4\u64ad\uff0c\u63a8\u6d41\u51fa\u73b0\u7f51\u7edc\u65ad\u5f00\uff0c\u4e14\u7ecf\u8fc7\u591a\u6b21\u91cd\u8bd5\u65e0\u6cd5\u6062\u590d";
                                            case -1306:
                                                return "\u4e0d\u652f\u6301\u7684\u97f3\u9891\u91c7\u6837\u7387";
                                            case -1305:
                                                return "\u4e0d\u652f\u6301\u7684\u89c6\u9891\u5206\u8fa8\u7387";
                                            case -1304:
                                                return "\u97f3\u9891\u5e27\u7f16\u7801\u5931\u8d25\uff0c\u4f8b\u5982\u4f20\u5165\u81ea\u5b9a\u4e49\u97f3\u9891\u6570\u636e\uff0cSDK \u65e0\u6cd5\u5904\u7406";
                                            case -1303:
                                                return "\u89c6\u9891\u5e27\u7f16\u7801\u5931\u8d25\uff0c\u4f8b\u5982 iOS \u8bbe\u5907\u5207\u6362\u5230\u5176\u4ed6\u5e94\u7528\u65f6\uff0c\u786c\u7f16\u7801\u5668\u53ef\u80fd\u88ab\u7cfb\u7edf\u91ca\u653e\uff0c\u518d\u5207\u6362\u56de\u6765\u65f6\uff0c\u786c\u7f16\u7801\u5668\u91cd\u542f\u524d\uff0c\u53ef\u80fd\u4f1a\u629b\u51fa";
                                            case -1302:
                                                return "\u6253\u5f00\u9ea6\u514b\u98ce\u5931\u8d25\uff0c\u4f8b\u5982\u5728 Windows \u6216 Mac \u8bbe\u5907\uff0c\u9ea6\u514b\u98ce\u7684\u914d\u7f6e\u7a0b\u5e8f\uff08\u9a71\u52a8\u7a0b\u5e8f\uff09\u5f02\u5e38\uff0c\u7981\u7528\u540e\u91cd\u65b0\u542f\u7528\u8bbe\u5907\uff0c\u6216\u8005\u91cd\u542f\u673a\u5668\uff0c\u6216\u8005\u66f4\u65b0\u914d\u7f6e\u7a0b\u5e8f";
                                            case -1301:
                                                return "\u6253\u5f00\u6444\u50cf\u5934\u5931\u8d25\uff0c\u4f8b\u5982\u5728 Windows \u6216 Mac \u8bbe\u5907\uff0c\u6444\u50cf\u5934\u7684\u914d\u7f6e\u7a0b\u5e8f\uff08\u9a71\u52a8\u7a0b\u5e8f\uff09\u5f02\u5e38\uff0c\u7981\u7528\u540e\u91cd\u65b0\u542f\u7528\u8bbe\u5907\uff0c\u6216\u8005\u91cd\u542f\u673a\u5668\uff0c\u6216\u8005\u66f4\u65b0\u914d\u7f6e\u7a0b\u5e8f";
                                            default:
                                                switch (i16) {
                                                    case 1001:
                                                        return "\u76f4\u64ad\uff0c\u5df2\u7ecf\u8fde\u63a5 RTMP \u63a8\u6d41\u670d\u52a1\u5668";
                                                    case 1002:
                                                        return "\u76f4\u64ad\uff0c\u5df2\u7ecf\u4e0e RTMP \u670d\u52a1\u5668\u63e1\u624b\u5b8c\u6bd5\uff0c\u5f00\u59cb\u63a8\u6d41";
                                                    case 1003:
                                                        return "\u6253\u5f00\u6444\u50cf\u5934\u6210\u529f";
                                                    case 1004:
                                                        return "\u5f55\u5c4f\u542f\u52a8\u6210\u529f";
                                                    case 1005:
                                                        return "\u4e0a\u884c\u52a8\u6001\u8c03\u6574\u5206\u8fa8\u7387";
                                                    case 1006:
                                                        return "\u7801\u7387\u52a8\u6001\u8c03\u6574";
                                                    case 1007:
                                                        return "\u9996\u5e27\u753b\u9762\u91c7\u96c6\u5b8c\u6210";
                                                    case 1008:
                                                        return "\u7f16\u7801\u5668\u542f\u52a8\u6210\u529f";
                                                    default:
                                                        switch (i16) {
                                                            case 1018:
                                                                return "\u8fdb\u5165\u623f\u95f4\u6210\u529f";
                                                            case TXLiveConstants.PUSH_EVT_ROOM_OUT /* 1019 */:
                                                                return "\u9000\u51fa\u623f\u95f4";
                                                            case TXLiveConstants.PUSH_EVT_ROOM_USERLIST /* 1020 */:
                                                                return "\u4e0b\u53d1\u623f\u95f4\u6210\u5458\u5217\u8868\uff08\u4e0d\u5305\u62ec\u81ea\u5df1\uff09";
                                                            case TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER /* 1021 */:
                                                                return "WiFi \u5207\u6362\u52304G \u4f1a\u89e6\u53d1\u65ad\u7ebf\u91cd\u8fde\uff0c\u6b64\u65f6\u9700\u8981\u91cd\u65b0\u8fdb\u5165\u623f\u95f4\uff08\u62c9\u53d6\u6700\u4f18\u7684\u670d\u52a1\u5668\u5730\u5740\uff09";
                                                            default:
                                                                switch (i16) {
                                                                    case 1031:
                                                                        return "\u8fdb\u623f\u901a\u77e5";
                                                                    case 1032:
                                                                        return "\u9000\u623f\u901a\u77e5";
                                                                    case 1033:
                                                                        return "\u89c6\u9891\u72b6\u6001\u4f4d\u53d8\u5316\u901a\u77e5";
                                                                    case 1034:
                                                                        return "\u97f3\u9891\u72b6\u6001\u4f4d\u53d8\u5316\u901a\u77e5";
                                                                    default:
                                                                        switch (i16) {
                                                                            case 1101:
                                                                                return "\u7f51\u7edc\u72b6\u51b5\u4e0d\u4f73\uff1a\u4e0a\u884c\u5e26\u5bbd\u592a\u5c0f\uff0c\u4e0a\u4f20\u6570\u636e\u53d7\u963b";
                                                                            case 1102:
                                                                                return "\u76f4\u64ad\uff0c\u7f51\u7edc\u65ad\u8fde; \u5df2\u542f\u52a8\u81ea\u52a8\u91cd\u8fde\uff08\u81ea\u52a8\u91cd\u8fde\u8fde\u7eed\u5931\u8d25\u8d85\u8fc7\u4e09\u6b21\u4f1a\u653e\u5f03\uff09";
                                                                            case 1103:
                                                                                return "\u786c\u7f16\u7801\u542f\u52a8\u51fa\u73b0\u95ee\u9898\uff0c\u81ea\u52a8\u5207\u6362\u5230\u8f6f\u7f16\u7801";
                                                                            default:
                                                                                return "";
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }
}

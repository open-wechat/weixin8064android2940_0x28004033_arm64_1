package com.tencent.mm.plugin.music.player.base;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes5.dex */
public abstract class m {
    public static String a(int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("errCode:" + i16 + ", err:");
        if (i16 == 66) {
            sb6.append("create AudioTrack fail");
        } else if (i16 == 67) {
            sb6.append("decode audio fail");
        } else if (i16 == 69) {
            sb6.append("so file not found");
        } else if (i16 == 70) {
            sb6.append("create temp file fail");
        } else if (i16 == 74) {
            sb6.append("invalid seek or seek fail");
        } else if (i16 == 80) {
            sb6.append("connect network fail");
        } else if (i16 == 101) {
            sb6.append("recognition audio format error");
        } else if (i16 != 102) {
            switch (i16) {
                case 53:
                    sb6.append("file not found");
                    break;
                case 54:
                    sb6.append("file can not read");
                    break;
                case 55:
                    sb6.append("unknow format");
                    break;
                default:
                    switch (i16) {
                        case 62:
                            sb6.append("load or init native decode so fail");
                            break;
                        case 63:
                            sb6.append("get audio info fail");
                            break;
                        case 64:
                            sb6.append("invalid audio info");
                            break;
                        default:
                            switch (i16) {
                                case 500:
                                    sb6.append("error URL format");
                                    break;
                                case 501:
                                    sb6.append("error player to prepare");
                                    break;
                                case 502:
                                    sb6.append("error player to start");
                                    break;
                                case 503:
                                    sb6.append("error player to pause");
                                    break;
                                case 504:
                                    sb6.append("error player to stop");
                                    break;
                                default:
                                    switch (i16) {
                                        case 600:
                                            sb6.append("error create player fail, exceed max count audio players");
                                            break;
                                        case 601:
                                            sb6.append("error, not found audioId");
                                            break;
                                        case 602:
                                            sb6.append("error, not found param");
                                            break;
                                        case 603:
                                            sb6.append("error, ready exist audioId");
                                            break;
                                        case 604:
                                            sb6.append("error, invalid audioID");
                                            break;
                                        case 605:
                                            sb6.append("error, invalid param");
                                            break;
                                        default:
                                            switch (i16) {
                                                case 701:
                                                    sb6.append("error, invalid param");
                                                    break;
                                                case 702:
                                                    sb6.append("error, mmplayer set source occur error");
                                                    break;
                                                case 703:
                                                    sb6.append("error, mmplayer media format error");
                                                    break;
                                                case 704:
                                                    sb6.append("error, mmplayer create MediaCode error");
                                                    break;
                                                case 705:
                                                    sb6.append("error, mmplayer get audio info error");
                                                    break;
                                                case 706:
                                                    sb6.append("error, mmplayer decode error");
                                                    break;
                                                case 707:
                                                    sb6.append("error, mmplayer create audio track orror");
                                                    break;
                                                default:
                                                    sb6.append("unknow exception");
                                                    break;
                                            }
                                    }
                            }
                    }
            }
        } else {
            sb6.append("write AudioTrack data fail");
        }
        return sb6.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int b(int i16) {
        m2.j("MicroMsg.PlayerErrorHandler", "getErrCodeType, errorCode: %d", Integer.valueOf(i16));
        if (i16 != 66 && i16 != 67 && i16 != 69 && i16 != 70 && i16 != 74) {
            if (i16 == 80) {
                return 10002;
            }
            if (i16 == 101) {
                return CodecError.CONFIG_SURFACE_NOT_VALID;
            }
            if (i16 != 102) {
                switch (i16) {
                    case 53:
                    case 54:
                        return CodecError.CONFIG_SURFACE_NULL;
                    case 55:
                        return CodecError.CONFIG_SURFACE_NOT_VALID;
                    default:
                        switch (i16) {
                            case 62:
                                break;
                            case 63:
                            case 64:
                                return CodecError.CONFIG_SURFACE_NOT_VALID;
                            default:
                                switch (i16) {
                                    default:
                                        switch (i16) {
                                            case 600:
                                            case 601:
                                            case 602:
                                            case 603:
                                            case 604:
                                            case 605:
                                                break;
                                            default:
                                                switch (i16) {
                                                    case 701:
                                                    case 703:
                                                    case 705:
                                                        return CodecError.CONFIG_SURFACE_NOT_VALID;
                                                    case 702:
                                                    case 704:
                                                    case 706:
                                                    case 707:
                                                        break;
                                                    default:
                                                        return -1;
                                                }
                                        }
                                    case 500:
                                    case 501:
                                    case 502:
                                    case 503:
                                    case 504:
                                        return 10001;
                                }
                        }
                }
            }
        }
        return 10001;
    }
}

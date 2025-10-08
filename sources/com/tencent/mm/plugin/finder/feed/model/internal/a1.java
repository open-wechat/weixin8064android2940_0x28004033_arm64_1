package com.tencent.mm.plugin.finder.feed.model.internal;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* loaded from: classes2.dex */
public final class a1 {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        switch (i16) {
            case 1:
                return "ADD_LOADMORE";
            case 2:
                return "ADD_REFRESH";
            case 3:
                return TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT;
            case 4:
                return "CLEAN_REFRESH";
            case 5:
                return "LOADMORE_THAT_ALL";
            case 6:
                return "REFRESH_THAT_ALL";
            case 7:
            case 9:
            default:
                return String.valueOf(i16);
            case 8:
                return "INSERT";
            case 10:
                return "REFRESH_LEAVE_HISTORY";
            case 11:
                return "REFRESH_KEEP_LAST";
            case 12:
                return "INSERT_REFRESH";
            case 13:
                return "REFRESH_KEEP_FIRST_ITEM";
            case 14:
                return "LOADMORE_TO_TOP";
            case 15:
                return "LOADMORE_SLIDE_UP";
        }
    }
}

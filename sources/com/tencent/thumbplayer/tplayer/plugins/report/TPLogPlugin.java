package com.tencent.thumbplayer.tplayer.plugins.report;

import com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase;
import com.tencent.thumbplayer.utils.TPLogUtil;

/* loaded from: classes14.dex */
public class TPLogPlugin implements ITPPluginBase {
    public static final String TAG = "TPLogPlugin";

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onAttach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onDetach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onEvent(int i16, int i17, int i18, String str, Object obj) {
        switch (i16) {
            case 101:
                TPLogUtil.d(TAG, "create player adapter");
                break;
            case 102:
                TPLogUtil.d(TAG, "start prepare");
                break;
            case 103:
                TPLogUtil.d(TAG, "on prepared");
                break;
            case 104:
                TPLogUtil.d(TAG, "start play");
                break;
            case 106:
                TPLogUtil.d(TAG, "on paused");
                break;
            case 107:
                TPLogUtil.d(TAG, "on stoped");
                break;
            case 108:
                TPLogUtil.d(TAG, "on error:" + i17);
                break;
            case 109:
                TPLogUtil.d(TAG, "start seek");
                break;
            case 110:
                TPLogUtil.d(TAG, "seek complete");
                break;
            case 111:
                TPLogUtil.d(TAG, "on play complete");
                break;
            case 112:
                TPLogUtil.d(TAG, "on release");
                break;
            case 113:
                TPLogUtil.d(TAG, "on reset");
                break;
        }
    }
}

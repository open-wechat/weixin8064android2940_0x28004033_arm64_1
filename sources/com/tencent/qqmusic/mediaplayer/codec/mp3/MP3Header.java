package com.tencent.qqmusic.mediaplayer.codec.mp3;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.r;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;

/* loaded from: classes11.dex */
class MP3Header {
    public static final int MPEG1 = 3;
    public static final int MPEG2 = 2;
    public static final int MPEG25 = 0;
    private int bitrate_index;
    private int framesize;
    private int layer;
    private int lsf;
    private int mode;
    private int mode_extension;
    private int padding;
    private int protection_bit;
    private int sampling_frequency;
    private int sideinfosize;
    private int verID;
    private int[][][] bitrate = {new int[][]{new int[]{0, 32, 64, 96, 128, 160, 192, 224, 256, 288, km.f31538e, r.CTRL_INDEX, 384, v2helper.EMethodEhanceHeadsetEC, FileUtils.S_IRWXU}, new int[]{0, 32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e, 384}, new int[]{0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, km.f31538e}}, new int[][]{new int[]{0, 32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256}, new int[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}, new int[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}}};
    private int[][] samplingRate = {new int[]{11025, 12000, 8000, 0}, new int[]{0, 0, 0, 0}, new int[]{22050, 24000, 16000, 0}, new int[]{44100, 48000, 32000, 0}};

    public void decode(int i16) {
        int i17 = (i16 >> 19) & 3;
        this.verID = i17;
        int i18 = 4 - ((i16 >> 17) & 3);
        this.layer = i18;
        this.protection_bit = (i16 >> 16) & 1;
        int i19 = (i16 >> 12) & 15;
        this.bitrate_index = i19;
        int i26 = (i16 >> 10) & 3;
        this.sampling_frequency = i26;
        int i27 = (i16 >> 9) & 1;
        this.padding = i27;
        int i28 = (i16 >> 6) & 3;
        this.mode = i28;
        this.mode_extension = (i16 >> 4) & 3;
        int i29 = i17 == 3 ? 0 : 1;
        this.lsf = i29;
        if (i18 == 1) {
            int i36 = this.bitrate[i29][0][i19] * 12000;
            this.framesize = i36;
            this.framesize = ((i36 / this.samplingRate[i17][i26]) + i27) << 2;
        } else if (i18 == 2) {
            int i37 = this.bitrate[i29][1][i19] * 144000;
            this.framesize = i37;
            this.framesize = (i37 / this.samplingRate[i17][i26]) + i27;
        } else {
            if (i18 != 3) {
                return;
            }
            int i38 = this.bitrate[i29][2][i19] * 144000;
            this.framesize = i38;
            this.framesize = (i38 / (this.samplingRate[i17][i26] << i29)) + i27;
            if (i17 == 3) {
                this.sideinfosize = i28 != 3 ? 32 : 17;
            } else {
                this.sideinfosize = i28 == 3 ? 9 : 17;
            }
        }
    }

    public int getFrameSize() {
        return this.framesize;
    }

    public void initialize() {
        this.framesize = 0;
        this.sideinfosize = 0;
        this.layer = 0;
        this.verID = 1;
    }

    public boolean isProtected() {
        return this.protection_bit == 0;
    }
}

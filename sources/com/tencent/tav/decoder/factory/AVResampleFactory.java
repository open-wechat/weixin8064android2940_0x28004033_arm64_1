package com.tencent.tav.decoder.factory;

import com.tencent.tav.coremedia.IAVResample;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes13.dex */
public class AVResampleFactory {
    private static final String TAG = "AVResampleFactory";
    private static AVResampleFactory instance;
    private boolean tavResampleEnable;

    public AVResampleFactory() throws ClassNotFoundException {
        this.tavResampleEnable = false;
        try {
            Class.forName("com.tencent.tavkit.resample.TAVResample");
            this.tavResampleEnable = true;
        } catch (ClassNotFoundException e16) {
            Logger.w(TAG, "newAVResample: " + e16);
        }
    }

    public static synchronized AVResampleFactory getInstance() {
        if (instance == null) {
            instance = new AVResampleFactory();
        }
        return instance;
    }

    public static synchronized void setInstance(AVResampleFactory aVResampleFactory) {
        instance = aVResampleFactory;
    }

    public boolean isResampleEnable() {
        return this.tavResampleEnable;
    }

    public IAVResample newAVResample(int i16, int i17, int i18, int i19) {
        return null;
    }
}

package ot4;

import android.os.HandlerThread;

/* loaded from: classes8.dex */
public abstract class a {
    public static HandlerThread a(String str) {
        HandlerThread handlerThread = new HandlerThread("[D]#" + str);
        handlerThread.start();
        return handlerThread;
    }
}

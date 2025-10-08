package com.tencent.stubs.logger;

import com.tencent.stubs.logger.Log;

/* loaded from: classes11.dex */
final class AndroidLogcat implements Log.Logger {
    @Override // com.tencent.stubs.logger.Log.Logger
    public boolean isLoggable(String str, int i16) {
        return android.util.Log.isLoggable(str, i16);
    }

    @Override // com.tencent.stubs.logger.Log.Logger
    public void println(int i16, String str, String str2) {
        android.util.Log.println(i16, str, str2);
    }
}

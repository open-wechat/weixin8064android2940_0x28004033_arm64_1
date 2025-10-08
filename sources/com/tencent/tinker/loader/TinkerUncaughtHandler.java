package com.tencent.tinker.loader;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.Thread;

/* loaded from: classes11.dex */
public class TinkerUncaughtHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "Tinker.UncaughtHandler";
    private final Context context;
    private final File crashFile;
    private final Thread.UncaughtExceptionHandler ueh = Thread.getDefaultUncaughtExceptionHandler();

    public TinkerUncaughtHandler(Context context) {
        this.context = context;
        this.crashFile = SharePatchFileUtil.getPatchLastCrashFile(context);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) throws Throwable {
        PrintWriter printWriter;
        Throwable th7;
        IOException e16;
        ShareTinkerLog.e(TAG, "TinkerUncaughtHandler catch exception:" + Log.getStackTraceString(th6), new Object[0]);
        this.ueh.uncaughtException(thread, th6);
        if (this.crashFile == null || !(Thread.getDefaultUncaughtExceptionHandler() instanceof TinkerUncaughtHandler)) {
            return;
        }
        File parentFile = this.crashFile.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            ShareTinkerLog.e(TAG, "print crash file error: create directory fail!", new Object[0]);
            return;
        }
        try {
            printWriter = new PrintWriter(new FileWriter(this.crashFile, false));
        } catch (IOException e17) {
            printWriter = null;
            e16 = e17;
        } catch (Throwable th8) {
            printWriter = null;
            th7 = th8;
            SharePatchFileUtil.closeQuietly(printWriter);
            throw th7;
        }
        try {
            try {
                printWriter.println("process:" + ShareTinkerInternals.getProcessName(this.context));
                printWriter.println(ShareTinkerInternals.getExceptionCauseString(th6));
            } catch (Throwable th9) {
                th7 = th9;
                SharePatchFileUtil.closeQuietly(printWriter);
                throw th7;
            }
        } catch (IOException e18) {
            e16 = e18;
            ShareTinkerLog.e(TAG, "print crash file error:" + Log.getStackTraceString(e16), new Object[0]);
            SharePatchFileUtil.closeQuietly(printWriter);
            Process.killProcess(Process.myPid());
        }
        SharePatchFileUtil.closeQuietly(printWriter);
        Process.killProcess(Process.myPid());
    }
}

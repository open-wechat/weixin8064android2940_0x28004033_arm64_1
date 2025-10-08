package com.tencent.qqmusic.mediaplayer.perf;

import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes11.dex */
public class FileLogger {
    private static final String TAG = "FileLogger";

    public static void write(StringBuilder sb6, File file, boolean z16) throws Throwable {
        FileWriter fileWriter = null;
        try {
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(file, z16);
                    try {
                        fileWriter2.write(sb6.toString());
                        fileWriter2.flush();
                        fileWriter2.close();
                    } catch (IOException e16) {
                        e = e16;
                        fileWriter = fileWriter2;
                        Logger.e(TAG, "[write] failed!", e);
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e17) {
                    e = e17;
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}

package com.tencent.xweb;

import android.content.SharedPreferences;
import gg5.w3;
import gg5.x3;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f204271a = new Object();

    public static void a(String str) {
        if (str == null || str.isEmpty()) {
            w3.c("FileReaderCrashDetector", "onFinish param is empty");
            return;
        }
        String lowerCase = str.toLowerCase();
        synchronized (f204271a) {
            SharedPreferences sharedPreferencesC = x3.c();
            if (sharedPreferencesC == null) {
                w3.c("FileReaderCrashDetector", "onFinish sp is null");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            if (editorEdit == null) {
                w3.c("FileReaderCrashDetector", "onFinish editor is null");
                return;
            }
            editorEdit.putLong(lowerCase + "_count", 0L);
            editorEdit.putLong(lowerCase + "_time", System.currentTimeMillis());
            editorEdit.commit();
        }
    }

    public static void b(String str) {
        if (str == null || str.isEmpty()) {
            w3.c("FileReaderCrashDetector", "onStart param is empty");
            return;
        }
        String lowerCase = str.toLowerCase();
        synchronized (f204271a) {
            SharedPreferences sharedPreferencesC = x3.c();
            if (sharedPreferencesC == null) {
                w3.c("FileReaderCrashDetector", "onStart sp is null");
                return;
            }
            long j16 = sharedPreferencesC.getLong(lowerCase + "_count", 0L);
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            if (editorEdit == null) {
                w3.c("FileReaderCrashDetector", "onStart editor is null");
                return;
            }
            editorEdit.putLong(lowerCase + "_count", j16 + 1);
            editorEdit.putLong(lowerCase + "_time", System.currentTimeMillis());
            editorEdit.commit();
        }
    }

    public static void c(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        synchronized (f204271a) {
            SharedPreferences sharedPreferencesC = x3.c();
            if (sharedPreferencesC == null) {
                w3.c("FileReaderCrashDetector", "resetCrashInfo sp is null");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            if (editorEdit == null) {
                w3.c("FileReaderCrashDetector", "resetCrashInfo editor is null");
                return;
            }
            for (String str : strArr) {
                if (str != null && !str.isEmpty()) {
                    String lowerCase = str.toLowerCase();
                    editorEdit.remove(lowerCase + "_count");
                    editorEdit.remove(lowerCase + "_time");
                }
            }
            editorEdit.commit();
        }
    }
}

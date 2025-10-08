package com.tencent.xweb;

import gg5.w3;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f204276a = new Object();

    public static String a() {
        try {
            return new SimpleDateFormat("yyyyMMdd").format(new Date());
        } catch (Throwable th6) {
            w3.c("FileReaderDownloadLimiter", "getCurrentDate error: " + th6.getMessage());
            return "";
        }
    }
}

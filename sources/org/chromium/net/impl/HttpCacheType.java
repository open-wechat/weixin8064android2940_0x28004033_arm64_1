package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes11.dex */
public @interface HttpCacheType {
    public static final int DISABLED = 0;
    public static final int DISK = 1;
    public static final int DISK_BLOCKFILE = 4;
    public static final int DISK_SIMPLE = 3;
    public static final int MEMORY = 2;
}

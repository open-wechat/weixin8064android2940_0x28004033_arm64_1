package com.tencent.skyline.jni;

/* loaded from: classes8.dex */
public interface ISkylineLibraryLoader {
    boolean afterLoad();

    boolean beforeLoad();

    boolean load(String str);
}

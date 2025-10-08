package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class FinderJsApiMediaThumbInfo extends e {
    public FinderJsApiMediaThumbInfo() {
        super(new j[]{j.c(1, "thumbWidth", 2, false, 0), j.c(2, "thumbHeight", 2, false, 0), j.c(3, "thumbPath", 1, false, null)});
        this.__printBytes = true;
    }

    public static FinderJsApiMediaThumbInfo create() {
        return new FinderJsApiMediaThumbInfo();
    }

    public final int getThumbHeight() {
        return getInteger(1);
    }

    public final String getThumbPath() {
        return getString(2);
    }

    public final int getThumbWidth() {
        return getInteger(0);
    }

    public final FinderJsApiMediaThumbInfo setThumbHeight(int i16) {
        set(1, Integer.valueOf(i16));
        return this;
    }

    public final FinderJsApiMediaThumbInfo setThumbPath(String str) {
        set(2, str);
        return this;
    }

    public final FinderJsApiMediaThumbInfo setThumbWidth(int i16) {
        set(0, Integer.valueOf(i16));
        return this;
    }
}

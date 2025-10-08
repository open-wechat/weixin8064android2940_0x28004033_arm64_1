package com.tencent.tmassistantsdk.util;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes11.dex */
public class Res {
    private static final String TAG = "Res";
    protected final String RclassName;
    protected Context ctx;

    public Res(Context context) {
        this.ctx = context;
        this.RclassName = this.ctx.getPackageName() + ".R";
    }

    private int reflectResouce(String str, String str2) throws ClassNotFoundException {
        if (this.RclassName == null || str == null || str2 == null) {
            return 0;
        }
        try {
            Class<?> cls = Class.forName(this.RclassName + "$" + str);
            return x8.O(cls.getField(str2).get(cls.newInstance()).toString(), -1);
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return -1;
        }
    }

    public int drawable(String str) {
        return reflectResouce("drawable", str);
    }

    public int id(String str) {
        return reflectResouce(d4.COL_ID, str);
    }

    public int layout(String str) {
        return reflectResouce("layout", str);
    }

    public int string(String str) {
        return reflectResouce("string", str);
    }

    public int style(String str) {
        return reflectResouce("style", str);
    }
}

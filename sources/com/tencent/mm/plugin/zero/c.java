package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.wcdb.support.Log;

@cv4.b
/* loaded from: classes10.dex */
public class c extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        if (!eo.d0.d("wcdb_legacy")) {
            eo.d0.o("wcdb_legacy");
        }
        if (!eo.d0.d("WCDB")) {
            eo.d0.o("WCDB");
        }
        Log.setLogger(new b(this));
    }
}

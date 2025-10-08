package xc1;

import android.content.ContentValues;
import gl.w;
import ht4.e0;

/* loaded from: classes4.dex */
public final class b extends w {

    /* renamed from: v */
    public static final e0 f422322v = w.initAutoDBInfo(b.class);

    /* renamed from: w */
    public static final com.tencent.mm.ipcinvoker.extension.a f422323w = new a();

    @Override // gl.w, ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValuesConvertTo = super.convertTo();
        if (contentValuesConvertTo.containsKey("isDarkMode")) {
            contentValuesConvertTo.put("isDarkMode", Integer.valueOf(this.field_isDarkMode ? 1 : 0));
        }
        return contentValuesConvertTo;
    }

    @Override // gl.w, ht4.f0
    public e0 getDBInfo() {
        return f422322v;
    }
}

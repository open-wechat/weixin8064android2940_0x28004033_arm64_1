package hs4;

import android.content.ContentValues;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import vj.d0;

/* loaded from: classes6.dex */
public class b {
    public void a(int i16, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i16));
        contentValues.put("value", str);
        try {
            a3.f181960a.getContentResolver().update(Uri.parse("content://" + d0.f382995a + "/userinfo/"), contentValues, null, null);
        } catch (IllegalArgumentException e16) {
            m2.n("MicroMsg.EmotionStorageResolver", e16, "", new Object[0]);
        }
    }
}

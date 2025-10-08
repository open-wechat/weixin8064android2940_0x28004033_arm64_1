package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

/* loaded from: classes6.dex */
public class j3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        SharedPreferences.Editor editorEdit;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("disable_file_reader_crash_detect", false);
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF != null && (editorEdit = sharedPreferencesF.edit()) != null) {
            editorEdit.putBoolean("fr_disable_crash_detect", booleanQueryParameter);
            editorEdit.commit();
        }
        return wf5.a.b();
    }
}

package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class i3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        SharedPreferences.Editor editorEdit;
        int iF;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("disable_file_reader_cache", false);
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        SharedPreferences sharedPreferencesF = x3.f();
        if (sharedPreferencesF != null && (editorEdit = sharedPreferencesF.edit()) != null) {
            editorEdit.putBoolean("fr_disable_cache", booleanQueryParameter);
            editorEdit.commit();
            if (booleanQueryParameter) {
                Iterator it = ((ArrayList) hg5.m.b()).iterator();
                while (it.hasNext()) {
                    hg5.h hVar = (hg5.h) it.next();
                    if ((hVar instanceof hg5.y) && (iF = hVar.f(true)) >= 0) {
                        String strN = hVar.n(iF);
                        if (!strN.isEmpty()) {
                            v.h(strN);
                        }
                    }
                }
            }
        }
        return wf5.a.b();
    }
}

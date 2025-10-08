package hg5;

import android.content.Context;
import android.content.SharedPreferences;
import eg5.k0;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class p implements k0 {

    /* renamed from: a */
    public String f261533a = "";

    /* renamed from: b */
    public o f261534b = null;

    /* renamed from: c */
    public t f261535c = null;

    public static boolean a() {
        boolean z16;
        Iterator it = ((ArrayList) m.b()).iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            h hVar = (h) it.next();
            if (hVar != null && b.a(hVar.m()).B(false)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            w3.a("XWalkPluginUpdater", "has plugin need update, fetch plugin config first");
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferencesH = x3.h("xwalk_plugin_update_info");
        long j16 = 0;
        if (sharedPreferencesH == null) {
            w3.a("XWalkPluginUpdater", "get time sp is null");
        } else {
            j16 = sharedPreferencesH.getLong("nLastFetchPluginConfigTime", 0L);
        }
        return jCurrentTimeMillis - j16 >= ((long) y3.c()) || jCurrentTimeMillis < j16;
    }

    public static void b(long j16) {
        SharedPreferences sharedPreferencesH = x3.h("xwalk_plugin_update_info");
        if (sharedPreferencesH == null) {
            w3.a("XWalkPluginUpdater", "set time sp is null");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
        editorEdit.putLong("nLastFetchPluginConfigTime", j16);
        editorEdit.commit();
    }

    public void c(Context context, HashMap map) {
        synchronized (this) {
            t tVar = new t();
            this.f261535c = tVar;
            tVar.n(map, this.f261533a, this.f261534b);
            this.f261535c.e(new String[0]);
            this.f261533a = "";
            this.f261534b = null;
        }
    }
}

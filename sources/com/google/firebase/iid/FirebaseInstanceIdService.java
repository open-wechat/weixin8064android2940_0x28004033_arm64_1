package com.google.firebase.iid;

import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayDeque;
import sa.o;
import sa.p;

/* loaded from: classes11.dex */
public class FirebaseInstanceIdService extends zzb {
    @Override // com.google.firebase.iid.zzb
    public final Intent b(Intent intent) {
        return (Intent) ((ArrayDeque) o.a().f354175c).poll();
    }

    @Override // com.google.firebase.iid.zzb
    public final void d(Intent intent) {
        if ("com.google.firebase.iid.TOKEN_REFRESH".equals(intent.getAction())) {
            e();
            return;
        }
        String stringExtra = intent.getStringExtra("CMD");
        if (stringExtra != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                new StringBuilder(stringExtra.length() + 21 + String.valueOf(intent.getExtras()).length());
            }
            if ("RST".equals(stringExtra) || "RST_FULL".equals(stringExtra)) {
                FirebaseInstanceId.b().n();
                return;
            }
            if ("SYNC".equals(stringExtra)) {
                FirebaseInstanceId firebaseInstanceIdB = FirebaseInstanceId.b();
                firebaseInstanceIdB.getClass();
                p pVar = FirebaseInstanceId.f26282h;
                synchronized (pVar) {
                    String strConcat = "".concat("|T|");
                    SharedPreferences.Editor editorEdit = pVar.f354178a.edit();
                    for (String str : pVar.f354178a.getAll().keySet()) {
                        if (str.startsWith(strConcat)) {
                            editorEdit.remove(str);
                        }
                    }
                    editorEdit.commit();
                }
                firebaseInstanceIdB.d();
            }
        }
    }

    public void e() {
    }
}

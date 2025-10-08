package com.tencent.tmsqmsp.oaid2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class d0 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        boolean z16 = false;
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        f0.b("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra != 1) {
            if (intExtra == 2) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
                if (stringArrayListExtra == null) {
                    return;
                }
                boolean zContains = stringArrayListExtra.contains(context.getPackageName());
                if (zContains) {
                    e0 e0VarA = f0.a().a(intent.getStringExtra("openIdType"));
                    if (e0VarA != null) {
                        e0VarA.b();
                        return;
                    }
                    return;
                }
                z16 = zContains;
            } else {
                z16 = true;
            }
            if (intExtra == 0 && z16) {
                e0 e0VarA2 = f0.a().a(intent.getStringExtra("openIdType"));
                if (e0VarA2 != null) {
                    e0VarA2.b();
                    return;
                }
                return;
            }
        } else if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
            z16 = true;
        }
        if (z16) {
            e0 e0VarA3 = f0.a().a(intent.getStringExtra("openIdType"));
            if (e0VarA3 != null) {
                e0VarA3.b();
            }
        }
    }
}

package com.tencent.mm.plugin.account.ui;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.provider.ContactsContract;
import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class c1 implements vz0.d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f69446a;

    /* renamed from: b, reason: collision with root package name */
    public final yy0.p0 f69447b = new z0(this);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ContactsSyncUI f69448c;

    public c1(ContactsSyncUI contactsSyncUI, boolean z16) {
        this.f69448c = contactsSyncUI;
        this.f69446a = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058 A[PHI: r7
  0x0058: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:13:0x003c, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // vz0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.c1.a(android.content.Context):int");
    }

    public final int b(Context context, String str) {
        char c16;
        AccountManager accountManager;
        Account account;
        if (context == null) {
            return 1;
        }
        yy0.p0 p0Var = this.f69447b;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAccountManager", "account username is null or nil", null);
            c16 = 0;
        } else {
            String strC = yy0.q0.c(context);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                strC = str;
            }
            try {
                accountManager = AccountManager.get(context);
                account = new Account(strC, "com.tencent.mm.account");
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMAccountManager", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAccountManager", "exception in addAccount() " + e16.getMessage(), null);
            }
            if (!pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                c16 = 2;
            } else if (yy0.q0.a(context, strC)) {
                ContentResolver.setSyncAutomatically(account, "com.android.contacts", true);
                c16 = 3;
            } else {
                yy0.q0.d(context);
                if (accountManager.addAccountExplicitly(account, "", null)) {
                    ContentResolver.setSyncAutomatically(account, "com.android.contacts", true);
                    Bundle bundle = new Bundle();
                    bundle.putString("authAccount", strC);
                    bundle.putString("accountType", "com.tencent.mm.account");
                    if (p0Var != null) {
                        ContactsSyncUI contactsSyncUI = ((z0) p0Var).f69984a.f69448c;
                        contactsSyncUI.f69026f = bundle;
                        contactsSyncUI.finish();
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(Constants.KEY_ACCOUNT_NAME, strC);
                    contentValues.put("account_type", "com.tencent.mm.account");
                    contentValues.put("should_sync", (Integer) 1);
                    contentValues.put("ungrouped_visible", (Integer) 1);
                    context.getContentResolver().insert(ContactsContract.Settings.CONTENT_URI, contentValues);
                    c16 = 1;
                }
                if (p0Var != null) {
                    ContactsSyncUI contactsSyncUI2 = ((z0) p0Var).f69984a.f69448c;
                    contactsSyncUI2.f69026f = null;
                    contactsSyncUI2.finish();
                }
                c16 = 2;
            }
        }
        ContactsSyncUI contactsSyncUI3 = this.f69448c;
        if (c16 == 2) {
            co.a.makeText(context, contactsSyncUI3.getString(R.string.bkm), 1).show();
            return 1;
        }
        if (c16 != 3) {
            return 0;
        }
        co.a.makeText(context, contactsSyncUI3.getString(R.string.bkl), 1).show();
        return 1;
    }
}

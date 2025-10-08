package com.tencent.mm.plugin.account.model;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import b45.u5;
import bv4.n0;
import com.google.android.search.verification.client.SearchActionVerificationClientService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g70.f;
import h70.j;
import java.security.NoSuchAlgorithmException;
import nt0.b2;
import nz0.k;
import p53.s1;
import pp4.u;
import qo4.b;

/* loaded from: classes7.dex */
public class VoiceActionService extends SearchActionVerificationClientService {
    @Override // com.google.android.search.verification.client.SearchActionVerificationClientService
    public boolean a(Intent intent, boolean z16, Bundle bundle) throws NoSuchAlgorithmException {
        if (!z16) {
            m2.j("MicroMsg.VoiceActionService", "Action is not verified", null);
            return false;
        }
        String stringExtra = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID");
        String stringExtra2 = intent.getStringExtra("android.intent.extra.TEXT");
        String strI = k.aa().h(rj.k.g(b.a(stringExtra).getBytes())).i();
        ((u5) s1.a()).Fa(strI, stringExtra2, b2.A(strI), 0);
        try {
            b(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI"), stringExtra);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.VoiceActionService", e16, "updateContactMarked error", new Object[0]);
            return true;
        }
    }

    public final void b(String str, String str2) {
        String[] strArrSplit = str.split("/");
        String str3 = (strArrSplit == null || strArrSplit.length <= 0) ? "" : strArrSplit[strArrSplit.length - 1];
        if (x8.K0(str3)) {
            m2.e("MicroMsg.VoiceActionService", "extract contact Id error, %s %s", str, str2);
            return;
        }
        ((f) ((j) n0.c(j.class))).getClass();
        if (!u.d(this, "android.permission.READ_CONTACTS", true)) {
            m2.e("MicroMsg.VoiceActionService", "no contacts permission", null);
            return;
        }
        Cursor cursorQuery = getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"_id"}, "contact_id=? AND data1=? AND account_type=? AND mimetype=?", new String[]{str3, str2, "com.tencent.mm.account", "vnd.android.cursor.item/vnd.com.tencent.mm.chatting.voiceaction"}, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            m2.j("MicroMsg.VoiceActionService", "updateContactMarked: false", null);
        } else {
            cursorQuery.moveToNext();
            m2.j("MicroMsg.VoiceActionService", "updateContactMarked: %b", Boolean.valueOf(getContentResolver().update(ContactsContract.DataUsageFeedback.FEEDBACK_URI.buildUpon().appendPath(String.valueOf(cursorQuery.getLong(0))).appendQueryParameter("type", "short_text").build(), new ContentValues(), null, null) > 0));
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }
}

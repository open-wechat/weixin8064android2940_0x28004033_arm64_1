package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import sa.y;

/* loaded from: classes11.dex */
public final class FirebaseInstanceIdReceiver extends WakefulBroadcastReceiver {

    /* renamed from: d, reason: collision with root package name */
    public static y f26290d;

    /* renamed from: e, reason: collision with root package name */
    public static y f26291e;

    /* JADX WARN: Removed duplicated region for block: B:103:0x019f A[Catch: IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, TryCatch #6 {IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, blocks: (B:101:0x019b, B:103:0x019f, B:106:0x01a8, B:107:0x01ae, B:109:0x01b6, B:110:0x01bb), top: B:132:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b6 A[Catch: IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, TryCatch #6 {IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, blocks: (B:101:0x019b, B:103:0x019f, B:106:0x01a8, B:107:0x01ae, B:109:0x01b6, B:110:0x01bb), top: B:132:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bb A[Catch: IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, TRY_LEAVE, TryCatch #6 {IllegalStateException -> 0x01c4, SecurityException -> 0x01d7, blocks: (B:101:0x019b, B:103:0x019f, B:106:0x01a8, B:107:0x01ae, B:109:0x01b6, B:110:0x01bb), top: B:132:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Context r9, android.content.Intent r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.FirebaseInstanceIdReceiver.a(android.content.Context, android.content.Intent, java.lang.String):void");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
        if (parcelableExtra instanceof Intent) {
            a(context, (Intent) parcelableExtra, intent.getAction());
        } else {
            a(context, intent, intent.getAction());
        }
    }
}

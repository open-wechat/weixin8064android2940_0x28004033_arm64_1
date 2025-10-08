package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes11.dex */
public class GoogleApiActivity extends HellActivity implements DialogInterface.OnCancelListener {
    private int zzct = 0;

    public static PendingIntent zza(Context context, PendingIntent pendingIntent, int i16) {
        return PendingIntent.getActivity(context, 0, zza(context, pendingIntent, i16, true), 134217728);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.zzct = 0;
            setResult(i17, intent);
            if (booleanExtra) {
                GoogleApiManager googleApiManagerZzb = GoogleApiManager.zzb(this);
                if (i17 == -1) {
                    googleApiManagerZzb.zzr();
                } else if (i17 == 0) {
                    googleApiManagerZzb.zza(new ConnectionResult(13, null), getIntent().getIntExtra("failing_client_id", -1));
                }
            }
        } else if (i16 == 2) {
            this.zzct = 0;
            setResult(i17, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.zzct = 0;
        setResult(0);
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IntentSender.SendIntentException {
        super.onCreate(bundle);
        if (bundle != null) {
            this.zzct = bundle.getInt(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION);
        }
        if (this.zzct != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get(StateEvent.Name.ERROR_CODE);
            if (pendingIntent == null && num == null) {
                finish();
                return;
            }
            if (pendingIntent == null) {
                GoogleApiAvailability.getInstance().showErrorDialogFragment(this, num.intValue(), 2, this);
                this.zzct = 1;
            } else {
                try {
                    startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                    this.zzct = 1;
                } catch (IntentSender.SendIntentException unused) {
                    finish();
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION, this.zzct);
        super.onSaveInstanceState(bundle);
    }

    public static Intent zza(Context context, PendingIntent pendingIntent, int i16, boolean z16) {
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent);
        intent.putExtra("failing_client_id", i16);
        intent.putExtra("notify_manager", z16);
        return intent;
    }
}

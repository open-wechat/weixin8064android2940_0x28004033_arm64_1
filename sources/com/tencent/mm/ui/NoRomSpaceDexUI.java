package com.tencent.mm.ui;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class NoRomSpaceDexUI extends HellActivity implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public PendingIntent f185457d;

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return com.tencent.mm.sdk.platformtools.a3.f181964e;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws PendingIntent.CanceledException {
        ActivityManager activityManager;
        List<ActivityManager.AppTask> appTasks;
        PendingIntent pendingIntent = this.f185457d;
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && (activityManager = (ActivityManager) getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) != null && (appTasks = activityManager.getAppTasks()) != null) {
            Iterator<ActivityManager.AppTask> it = appTasks.iterator();
            while (it.hasNext()) {
                it.next().finishAndRemoveTask();
            }
        }
        finish();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/NoRomSpaceDexUI", "onClick", "(Landroid/content/DialogInterface;I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/ui/NoRomSpaceDexUI", "onClick", "(Landroid/content/DialogInterface;I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.k2.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
        setContentView(R.layout.c7z);
        Intent intent = getIntent();
        this.f185457d = (PendingIntent) intent.getParcelableExtra("action");
        a9 a9Var = new a9(this);
        if (intent.hasExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            a9Var.setTitle(intent.getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        } else {
            a9Var.setTitle(intent.getIntExtra("titleRes", R.string.f46865b72));
        }
        if (intent.hasExtra(StateEvent.Name.MESSAGE)) {
            String stringExtra = intent.getStringExtra(StateEvent.Name.MESSAGE);
            a9Var.f185537m.setVisibility(0);
            a9Var.f185535h.setVisibility(0);
            a9Var.f185535h.setText(stringExtra);
        } else {
            int intExtra = intent.getIntExtra("messageRes", R.string.f46864b71);
            a9Var.f185537m.setVisibility(0);
            a9Var.f185535h.setVisibility(0);
            a9Var.f185535h.setText(intExtra);
        }
        if (intent.hasExtra("button")) {
            String stringExtra2 = intent.getStringExtra(StateEvent.Name.MESSAGE);
            a9Var.f185537m.setVisibility(0);
            a9Var.f185535h.setVisibility(0);
            a9Var.f185535h.setText(stringExtra2);
        } else {
            String string = getString(intent.getIntExtra("buttonRes", R.string.f46863b70));
            Button button = a9Var.f185533f;
            if (button != null) {
                button.setVisibility(0);
                a9Var.f185533f.setText(string);
                a9Var.f185533f.setOnClickListener(new y8(a9Var, this, true));
            }
        }
        a9Var.setCancelable(false);
        a9Var.d(false);
        a9Var.show();
    }
}

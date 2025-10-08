package io.flutter.plugins.urllauncher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
class UrlLauncher {
    private static final String TAG = "UrlLauncher";
    private byte _hellAccFlag_;
    private Activity activity;
    private final Context applicationContext;

    public enum LaunchStatus {
        OK,
        NO_ACTIVITY,
        ACTIVITY_NOT_FOUND
    }

    public UrlLauncher(Context context, Activity activity) {
        this.applicationContext = context;
        this.activity = activity;
    }

    public boolean canLaunch(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName componentNameResolveActivity = intent.resolveActivity(this.applicationContext.getPackageManager());
        if (componentNameResolveActivity == null) {
            return false;
        }
        componentNameResolveActivity.toShortString();
        return !"{com.android.fallback/com.android.fallback.Fallback}".equals(componentNameResolveActivity.toShortString());
    }

    public void closeWebView() {
        this.applicationContext.sendBroadcast(new Intent(WebViewActivity.ACTION_CLOSE));
    }

    public LaunchStatus launch(String str, Bundle bundle, boolean z16, boolean z17, boolean z18) {
        Activity activity = this.activity;
        if (activity == null) {
            return LaunchStatus.NO_ACTIVITY;
        }
        Intent intentCreateIntent = z16 ? WebViewActivity.createIntent(activity, str, z17, z18, bundle) : new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", bundle);
        try {
            Activity activity2 = this.activity;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateIntent);
            Collections.reverse(arrayList);
            a.d(activity2, arrayList.toArray(), "io/flutter/plugins/urllauncher/UrlLauncher", "launch", "(Ljava/lang/String;Landroid/os/Bundle;ZZZ)Lio/flutter/plugins/urllauncher/UrlLauncher$LaunchStatus;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList.get(0));
            a.f(activity2, "io/flutter/plugins/urllauncher/UrlLauncher", "launch", "(Ljava/lang/String;Landroid/os/Bundle;ZZZ)Lio/flutter/plugins/urllauncher/UrlLauncher$LaunchStatus;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return LaunchStatus.OK;
        } catch (ActivityNotFoundException unused) {
            return LaunchStatus.ACTIVITY_NOT_FOUND;
        }
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }
}

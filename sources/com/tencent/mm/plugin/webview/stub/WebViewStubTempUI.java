package com.tencent.mm.plugin.webview.stub;

import android.app.Dialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import tw4.e1;

@tw4.a(7)
/* loaded from: classes.dex */
public class WebViewStubTempUI extends MMActivity implements v9 {

    /* renamed from: e, reason: collision with root package name */
    public int f173450e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f173451f = false;

    /* renamed from: g, reason: collision with root package name */
    public Dialog f173452g = null;

    public static final class StartActivityForResultTask implements Parcelable {
        public static final Parcelable.Creator<StartActivityForResultTask> CREATOR = new r0();

        /* renamed from: d, reason: collision with root package name */
        public String f173455d;

        /* renamed from: e, reason: collision with root package name */
        public String f173456e;

        /* renamed from: f, reason: collision with root package name */
        public Intent f173457f;

        /* renamed from: g, reason: collision with root package name */
        public int f173458g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f173459h;

        /* renamed from: i, reason: collision with root package name */
        public int f173460i;

        public StartActivityForResultTask(Parcel parcel) {
            this.f173455d = parcel.readString();
            this.f173456e = parcel.readString();
            this.f173457f = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
            this.f173458g = parcel.readInt();
            this.f173459h = parcel.readByte() != 0;
            this.f173460i = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f173455d);
            parcel.writeString(this.f173456e);
            parcel.writeParcelable(this.f173457f, i16);
            parcel.writeInt(this.f173458g);
            parcel.writeByte(this.f173459h ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f173460i);
        }
    }

    public static boolean K6(Context context, z0 z0Var, String[] strArr, int i16, int i17) {
        if (context == null || strArr == null || strArr.length == 0) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (u3.j.a(context, str) != 0) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() == 0) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("key_action_code", 1);
        bundle.putStringArray("key_permission_types", (String[]) arrayList.toArray(new String[arrayList.size()]));
        bundle.putInt("key_permission_request_code", i16);
        bundle.putInt("key_binder_id", i17);
        com.tencent.mm.plugin.webview.ui.tools.z0.e(bundle, "webview", ".stub.WebViewStubTempUI", z0Var, null);
        return false;
    }

    public static void L6(Context context, z0 z0Var, boolean z16, String str, String str2, String str3, String str4, final DialogInterface.OnClickListener onClickListener, final DialogInterface.OnClickListener onClickListener2) {
        Intent intent = new Intent(context, (Class<?>) WebViewStubTempUI.class);
        if (context instanceof Service) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key_action_code", 0);
        intent.putExtra("key_alert_cancelable", z16);
        intent.putExtra("key_alert_message", str);
        intent.putExtra("key_alert_title", str2);
        intent.putExtra("key_alert_yes", str3);
        intent.putExtra("key_alert_no", str4);
        intent.putExtra("key_alert_result_receiver", new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.webview.stub.WebViewStubTempUI.1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                if (i16 == 0) {
                    onClickListener.onClick(null, 0);
                } else {
                    if (i16 != 1) {
                        return;
                    }
                    onClickListener2.onClick(null, 0);
                }
            }
        });
        com.tencent.mm.plugin.webview.ui.tools.z0.e(intent.getExtras(), "webview", ".stub.WebViewStubTempUI", z0Var, null);
    }

    public static void M6(Context context, String str, String str2, Intent intent, int i16, boolean z16, int i17) {
        Intent intent2 = new Intent(context, (Class<?>) WebViewStubTempUI.class);
        if (context instanceof Service) {
            intent2.addFlags(268435456);
        }
        intent2.putExtra("key_action_code", 2);
        StartActivityForResultTask startActivityForResultTask = new StartActivityForResultTask();
        startActivityForResultTask.f173455d = str;
        startActivityForResultTask.f173456e = str2;
        startActivityForResultTask.f173457f = intent;
        startActivityForResultTask.f173458g = i16;
        startActivityForResultTask.f173459h = z16;
        startActivityForResultTask.f173460i = i17;
        intent2.putExtra("key_activity_result_task", startActivityForResultTask);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubTempUI", "startActivityForResult", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;IZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/stub/WebViewStubTempUI", "startActivityForResult", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;IZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA;
        if (this.f173451f && (y0VarA = h8.a(this.f173450e)) != null) {
            y0VarA.mmOnActivityResult(i16, i17, intent);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("key_action_code", -1);
        if (intExtra == 0) {
            ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("key_alert_result_receiver");
            if (resultReceiver == null) {
                finish();
                return;
            }
            com.tencent.mm.ui.widget.dialog.g0 g0VarJ = e1.J(this, getIntent().getBooleanExtra("key_alert_cancelable", false), getIntent().getStringExtra("key_alert_message"), getIntent().getStringExtra("key_alert_title"), getIntent().getStringExtra("key_alert_yes"), getIntent().getStringExtra("key_alert_no"), new o0(this, resultReceiver), new p0(this, resultReceiver));
            this.f173452g = g0VarJ;
            g0VarJ.setOnCancelListener(new q0(this));
            return;
        }
        if (intExtra == 1) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, getIntent().getStringArrayExtra("key_permission_types"), getIntent().getIntExtra("key_permission_request_code", 0), null, null);
        } else {
            if (intExtra != 2) {
                finish();
                return;
            }
            StartActivityForResultTask startActivityForResultTask = (StartActivityForResultTask) getIntent().getParcelableExtra("key_activity_result_task");
            this.f173450e = startActivityForResultTask.f173460i;
            this.f173451f = true;
            mmSetOnActivityResultCallback(this);
            oq4.l.o(this, startActivityForResultTask.f173455d, startActivityForResultTask.f173456e, startActivityForResultTask.f173457f, startActivityForResultTask.f173458g, startActivityForResultTask.f173459h);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.f173452g;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r3, java.lang.String[] r4, int[] r5) throws org.json.JSONException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            r2 = this;
            android.content.Intent r4 = r2.getIntent()
            java.lang.String r0 = "key_binder_id"
            r1 = 0
            int r4 = r4.getIntExtra(r0, r1)
            r0 = 72
            if (r3 == r0) goto L1b
            r0 = 75
            if (r3 == r0) goto L1b
            r0 = 113(0x71, float:1.58E-43)
            if (r3 == r0) goto L1b
            switch(r3) {
                case 115: goto L1b;
                case 116: goto L1b;
                case 117: goto L1b;
                case 118: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L34
        L1b:
            int r0 = r5.length
            if (r0 != 0) goto L1f
            goto L34
        L1f:
            r5 = r5[r1]
            r0 = 0
            if (r5 != 0) goto L2d
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r4 = com.tencent.mm.plugin.webview.ui.tools.jsapi.h8.a(r4)
            r5 = -1
            r4.mmOnActivityResult(r3, r5, r0)
            goto L34
        L2d:
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r4 = com.tencent.mm.plugin.webview.ui.tools.jsapi.h8.a(r4)
            r4.mmOnActivityResult(r3, r1, r0)
        L34:
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.WebViewStubTempUI.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}

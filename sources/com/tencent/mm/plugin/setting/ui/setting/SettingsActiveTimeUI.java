package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.TimePickerDialog;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.sql.Time;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes9.dex */
public class SettingsActiveTimeUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150901e;

    /* renamed from: f, reason: collision with root package name */
    public int f150902f;

    /* renamed from: g, reason: collision with root package name */
    public int f150903g;

    /* renamed from: h, reason: collision with root package name */
    public int f150904h;

    /* renamed from: i, reason: collision with root package name */
    public int f150905i;

    /* renamed from: n, reason: collision with root package name */
    public Preference f150907n;

    /* renamed from: o, reason: collision with root package name */
    public Preference f150908o;

    /* renamed from: m, reason: collision with root package name */
    public boolean f150906m = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f150909p = false;

    /* renamed from: q, reason: collision with root package name */
    public final TimePickerDialog.OnTimeSetListener f150910q = new d7(this);

    public static String M6(Context context, int i16, int i17) {
        String strO = com.tencent.mm.sdk.platformtools.k2.o(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        if (!strO.equalsIgnoreCase("zh_CN") && (!strO.equalsIgnoreCase("language_default") || !"zh_CN".equalsIgnoreCase(strD))) {
            return DateFormat.getTimeInstance(3, com.tencent.mm.sdk.platformtools.k2.r(strO)).format((Date) new Time(i16, i17, 0));
        }
        return ((Object) qp4.m1.c(context, (i16 * 3600000) + (i17 * 60000))) + String.format("%02d:%02d", Integer.valueOf(i16 > 12 ? i16 - 12 : i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50454c3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f150901e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f150901e).g(R.xml.f50454c3);
        this.f150909p = !ho.b.o();
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150901e).h("settings_active_silence_time")).W(this.f150909p);
        this.f150908o = ((com.tencent.mm.ui.base.preference.h0) this.f150901e).h("settings_active_begin_time");
        this.f150902f = ho.b.s().getInt("settings_active_end_time_hour", 23);
        int i16 = ho.b.s().getInt("settings_active_end_time_min", 0);
        this.f150903g = i16;
        this.f150908o.P(M6(this, this.f150902f, i16));
        this.f150907n = ((com.tencent.mm.ui.base.preference.h0) this.f150901e).h("settings_active_end_time");
        this.f150904h = ho.b.s().getInt("settings_active_begin_time_hour", 8);
        int i17 = ho.b.s().getInt("settings_active_begin_time_min", 0);
        this.f150905i = i17;
        this.f150907n.P(M6(this, this.f150904h, i17));
        if (this.f150909p) {
            this.f150908o.H(true);
            this.f150907n.H(true);
        } else {
            this.f150908o.H(false);
            this.f150907n.H(false);
        }
        if (!this.f150909p) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150901e).v(this.f150908o);
            ((com.tencent.mm.ui.base.preference.h0) this.f150901e).v(this.f150907n);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150901e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f48812ip4);
        initView();
        setBackBtn(new c7(this));
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i16) {
        if (i16 != 1) {
            return null;
        }
        boolean z16 = this.f150906m;
        TimePickerDialog.OnTimeSetListener onTimeSetListener = this.f150910q;
        return z16 ? new TimePickerDialog(getContext(), onTimeSetListener, this.f150902f, this.f150903g, false) : new TimePickerDialog(getContext(), onTimeSetListener, this.f150904h, this.f150905i, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nt0.k8.a(2);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (preference.f186190q.equals("settings_active_begin_time")) {
            this.f150906m = true;
            showDialog(1);
            return true;
        }
        if (preference.f186190q.equals("settings_active_end_time")) {
            this.f150906m = false;
            showDialog(1);
            return true;
        }
        if (!preference.f186190q.equals("settings_active_silence_time")) {
            return false;
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150901e).h("settings_active_silence_time");
        boolean z16 = !checkBoxPreference.V();
        ho.b.s().edit().putBoolean("settings_active_time_full", z16).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsActiveTime: %B", Boolean.valueOf(z16));
        if (eo.h.c(26)) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager.getNotificationChannel("message_dnd_mode_channel_id") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("message_dnd_mode_channel_id", context.getString(R.string.hb7), 4);
                notificationChannel.setDescription(context.getString(R.string.hb6));
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-16711936);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = 0;
        objArr[1] = Integer.valueOf(checkBoxPreference.V() ? 1 : 2);
        g0Var.c(11351, objArr);
        initView();
        return true;
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i16, Dialog dialog) {
        if (i16 != 1) {
            return;
        }
        if (this.f150906m) {
            ((TimePickerDialog) dialog).updateTime(this.f150902f, this.f150903g);
        } else {
            ((TimePickerDialog) dialog).updateTime(this.f150904h, this.f150905i);
        }
    }
}

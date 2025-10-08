package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class SettingsRingtoneUI extends MMActivity implements Runnable, AdapterView.OnItemClickListener {

    /* renamed from: e, reason: collision with root package name */
    public RingtoneManager f151219e;

    /* renamed from: f, reason: collision with root package name */
    public Cursor f151220f;

    /* renamed from: g, reason: collision with root package name */
    public LayoutInflater f151221g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f151222h;

    /* renamed from: i, reason: collision with root package name */
    public int f151223i = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f151224m = -1;

    /* renamed from: n, reason: collision with root package name */
    public Ringtone f151225n;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f151222h = new com.tencent.mm.sdk.platformtools.q3();
        this.f151221g = LayoutInflater.from(this);
        RingtoneManager ringtoneManager = new RingtoneManager((Activity) this);
        this.f151219e = ringtoneManager;
        ringtoneManager.setType(2);
        setVolumeControlStream(5);
        this.f151225n = RingtoneManager.getRingtone(this, RingtoneManager.getDefaultUri(2));
        setMMTitle(R.string.iuj);
        setBackBtn(new jk(this));
        addTextOptionMenu(0, getString(R.string.irq), new kk(this), null, com.tencent.mm.ui.xa.GREEN);
        ListView listView = (ListView) findViewById(R.id.mq7);
        View view = new View(this);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36677hf);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, dimensionPixelSize));
        View view2 = new View(this);
        view2.setLayoutParams(new AbsListView.LayoutParams(-1, dimensionPixelSize));
        view.setClickable(false);
        view2.setClickable(false);
        listView.addHeaderView(view);
        listView.addFooterView(view2);
        this.f151220f = this.f151219e.getCursor();
        listView.setAdapter((ListAdapter) new lk(this, this.f151220f));
        listView.setItemsCanFocus(false);
        listView.setOnItemClickListener(this);
        String str = (String) ho.l.h().second;
        if (str != null) {
            int ringtonePosition = this.f151219e.getRingtonePosition(Uri.parse(str));
            int i16 = ringtonePosition > -1 ? ringtonePosition + 2 : 1;
            this.f151223i = i16;
            if (i16 == 1) {
                getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putString("settings.ringtone.name", getString(R.string.iui)).commit();
            }
            this.f151224m = this.f151223i - 1;
        } else {
            this.f151223i = 1;
        }
        listView.setItemChecked(this.f151223i, true);
        listView.setSelection(this.f151223i);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.f151222h.removeCallbacks(this);
        Cursor cursor = this.f151220f;
        if (cursor != null && !cursor.isClosed()) {
            this.f151220f.close();
            this.f151220f = null;
        }
        RingtoneManager ringtoneManager = this.f151219e;
        if (ringtoneManager != null) {
            try {
                Field declaredField = ringtoneManager.getClass().getDeclaredField("mActivity");
                bq1.a.a(declaredField);
                declaredField.setAccessible(true);
                declaredField.set(ringtoneManager, null);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsRingtoneUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f151222h.removeCallbacks(this);
        this.f151224m = i16 - 1;
        this.f151222h.postDelayed(this, 300);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsRingtoneUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return (i16 == 24 || i16 == 25) ? super.onKeyUp(i16, keyEvent) : super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        this.f151219e.stopPreviousRingtone();
        super.onStop();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isFinishing()) {
            return;
        }
        int i16 = this.f151224m;
        Ringtone ringtone = i16 == 0 ? this.f151225n : this.f151219e.getRingtone(i16 - 1);
        if (ringtone != null) {
            try {
                ringtone.play();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("RingtonePickerActivity", e16, "play ringtone error", new Object[0]);
            }
        }
    }
}

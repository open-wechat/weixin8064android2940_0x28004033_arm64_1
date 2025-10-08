package com.tencent.mm.sdk.platformtools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class s4 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ MultiProcessSharedPreferences f182488a;

    public s4(MultiProcessSharedPreferences multiProcessSharedPreferences) {
        this.f182488a = multiProcessSharedPreferences;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        List list;
        String stringExtra = intent.getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        List list2 = (List) intent.getSerializableExtra("value");
        if (!this.f182488a.f181926e.equals(stringExtra) || list2 == null) {
            return;
        }
        synchronized (this.f182488a) {
            list = this.f182488a.f181929h;
        }
        ArrayList arrayList = new ArrayList(list);
        for (int size = list2.size() - 1; size >= 0; size--) {
            String str = (String) list2.get(size);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) ((SoftReference) it.next()).get();
                if (onSharedPreferenceChangeListener != null) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f182488a, str);
                }
            }
        }
    }
}

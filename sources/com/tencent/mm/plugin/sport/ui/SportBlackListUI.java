package com.tencent.mm.plugin.sport.ui;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m14.g;
import n14.a;
import n14.b;
import nt0.b2;
import nt0.n8;
import qp4.c;
import xp4.c2;
import xp4.t1;
import zw.f;

/* loaded from: classes7.dex */
public class SportBlackListUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public ContactListExpandPreference f161942e;

    /* renamed from: f, reason: collision with root package name */
    public List f161943f;

    /* renamed from: g, reason: collision with root package name */
    public final c2 f161944g = new b(this);

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50480cr;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ArrayList arrayListP1;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 0 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        if (x8.K0(stringExtra) || (arrayListP1 = x8.P1(stringExtra.split(","))) == null) {
            return;
        }
        ((ArrayList) this.f161943f).addAll(arrayListP1);
        this.f161942e.X(this.f161943f);
        f fVar = this.f161942e.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.h();
        }
        Iterator it = arrayListP1.iterator();
        while (it.hasNext()) {
            b2.t0(((o3) n8.b().r()).n((String) it.next(), true));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g.a(39);
        List listA = c.a();
        if (this.f161943f == null) {
            this.f161943f = new ArrayList();
        }
        Cursor cursorX = ((o3) n8.b().r()).x("@werun.black.android", "", null);
        while (cursorX.moveToNext()) {
            String string = cursorX.getString(cursorX.getColumnIndex(d4.COL_USERNAME));
            if (!((ArrayList) listA).contains(string)) {
                ((ArrayList) this.f161943f).add(string);
            }
        }
        cursorX.close();
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((h0) getPreferenceScreen()).h("black_contact_list_pref");
        this.f161942e = contactListExpandPreference;
        contactListExpandPreference.Y(getPreferenceScreen(), this.f161942e.f186190q);
        ContactListExpandPreference contactListExpandPreference2 = this.f161942e;
        contactListExpandPreference2.a0(true);
        contactListExpandPreference2.b0(true);
        this.f161942e.X(this.f161943f);
        this.f161942e.f0(this.f161944g);
        this.f161942e.O(R.string.c5m);
        setMMTitle(getString(R.string.c48));
        setBackBtn(new a(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        return false;
    }
}

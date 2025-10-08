package com.tencent.mm.plugin.exdevice.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class ExdeviceLikeUI extends MMActivity {

    /* renamed from: e */
    public ArrayList f93740e;

    /* renamed from: f */
    public String f93741f;

    /* renamed from: g */
    public boolean f93742g;

    /* renamed from: h */
    public ListView f93743h;

    /* renamed from: i */
    public f3 f93744i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9w;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f93741f = getIntent().getStringExtra("app_username");
        String stringExtra = getIntent().getStringExtra("key_rank_info");
        getIntent().getStringExtra("key_rank_semi");
        this.f93742g = getIntent().getBooleanExtra("key_is_like_read_only", false);
        ArrayList arrayList = null;
        if (x8.K0(stringExtra)) {
            String stringExtra2 = getIntent().getStringExtra("rank_id");
            nh5.a.g(null, !x8.K0(stringExtra2));
            wv1.e eVarIa = com.tencent.mm.plugin.exdevice.model.l3.Ia();
            eVarIa.getClass();
            if (x8.K0(stringExtra2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceRankLikeUserStg", "hy: param error", null);
            } else {
                String str = String.format("select *, rowid from %s where %s = ? order by %s desc", "HardDeviceLikeUser", "rankID", AppMeasurement.Param.TIMESTAMP);
                String[] strArr = new String[1];
                strArr[0] = stringExtra2 != null ? stringExtra2 : "";
                Cursor cursorA = eVarIa.f417594d.a(str, strArr, 2);
                if (cursorA == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceRankLikeUserStg", "Get no rank in DB", null);
                } else {
                    if (cursorA.moveToFirst()) {
                        ArrayList arrayList2 = new ArrayList();
                        do {
                            vv1.e eVar = new vv1.e();
                            eVar.convertFrom(cursorA);
                            arrayList2.add(eVar);
                        } while (cursorA.moveToNext());
                        arrayList = arrayList2;
                    }
                    cursorA.close();
                }
            }
            this.f93740e = arrayList;
        } else {
            String str2 = this.f93741f;
            if (x8.K0(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceMsgXmlParser", "like info is null or nil", null);
            } else {
                rn0.q qVarU = rn0.q.u(stringExtra);
                if (qVarU != null) {
                    Map map = qVarU.f347411c;
                    ArrayList arrayList3 = new ArrayList();
                    if (map != null && !map.isEmpty()) {
                        int i16 = 0;
                        while (true) {
                            StringBuilder sb6 = new StringBuilder(".msg.appmsg.hardwareinfo.likeuserlist.userinfo");
                            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                            sb6.append(".username");
                            String str3 = (String) map.get(sb6.toString());
                            if (x8.K0(str3)) {
                                break;
                            }
                            StringBuilder sb7 = new StringBuilder(".msg.appmsg.hardwareinfo.likeuserlist.userinfo");
                            sb7.append(i16 == 0 ? "" : Integer.valueOf(i16));
                            sb7.append(".rankid");
                            String str4 = (String) map.get(sb7.toString());
                            StringBuilder sb8 = new StringBuilder(".msg.appmsg.hardwareinfo.likeuserlist.userinfo");
                            sb8.append(i16 == 0 ? "" : Integer.valueOf(i16));
                            sb8.append(".liketip");
                            String str5 = (String) map.get(sb8.toString());
                            StringBuilder sb9 = new StringBuilder(".msg.appmsg.hardwareinfo.likeuserlist.userinfo");
                            sb9.append(i16 == 0 ? "" : Integer.valueOf(i16));
                            sb9.append(".timestamp");
                            String str6 = (String) map.get(sb9.toString());
                            vv1.e eVar2 = new vv1.e();
                            eVar2.field_appusername = str2;
                            eVar2.field_rankID = str4;
                            eVar2.field_username = str3;
                            eVar2.field_timestamp = x8.O(str6, 0);
                            eVar2.field_liketips = str5;
                            arrayList3.add(eVar2);
                            i16++;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceMsgXmlParser", "should break now : %d", Integer.valueOf(i16));
                        arrayList = arrayList3;
                    }
                }
            }
            this.f93740e = arrayList;
        }
        ListView listView = (ListView) findViewById(R.id.dj5);
        this.f93743h = listView;
        listView.setEmptyView(findViewById(R.id.dez));
        f3 f3Var = new f3(this);
        this.f93744i = f3Var;
        this.f93743h.setAdapter((ListAdapter) f3Var);
        if (!this.f93742g) {
            this.f93743h.setOnItemClickListener(new c3(this));
        }
        this.f93743h.setOnItemClickListener(new d3(this));
        setMMTitle(R.string.c3q);
        if (!this.f93742g) {
            addTextOptionMenu(0, getString(R.string.c3o), new a3(this));
        }
        setBackBtn(new b3(this));
    }
}

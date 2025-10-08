package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import wq4.xl0;

/* loaded from: classes13.dex */
public abstract class BaseFavSearchReportUI extends MMSecDataActivity {

    /* renamed from: e */
    public boolean f95019e = false;

    /* renamed from: f */
    public z02.a f95020f;

    /* renamed from: g */
    public long f95021g;

    public void L6(int i16) {
        if (this.f95019e) {
            this.f95020f.f440934d = ((int) (System.currentTimeMillis() - this.f95021g)) / 1000;
            z02.a aVar = this.f95020f;
            aVar.f440931a = i16;
            aVar.b();
        }
        if (i16 == 3) {
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).aa();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f95020f = new z02.a();
        this.f95019e = this.f95020f.d((xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).sa(this, 1, 17, xl0.class));
        this.f95021g = System.currentTimeMillis();
        this.f95020f.f440937g = z02.a.a();
        this.f95020f.f440941k = this.f95021g;
    }
}

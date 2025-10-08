package com.tencent.mm.kiss;

import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;
import java.util.concurrent.ConcurrentHashMap;
import nh5.a;
import y55.f;
import y55.h;
import y55.i;

/* loaded from: classes10.dex */
public abstract class WxPresenterActivity extends MMActivity {

    /* renamed from: e */
    public final i f64480e = new i();

    public f K6() {
        f fVar;
        h hVar;
        i iVar = this.f64480e;
        synchronized (iVar) {
            if (iVar.f430123e == null && (hVar = iVar.f430122d) != null) {
                iVar.f430123e = (f) ((ConcurrentHashMap) hVar.f430119a).get(iVar);
            }
            a.d("You must pair this presenter with a interactor!", iVar.f430123e);
            fVar = iVar.f430123e;
        }
        return fVar;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, c65.b
    public void keep(c65.a aVar) {
        this.f64480e.keep(aVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64480e.c(getIntent(), this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        i iVar = this.f64480e;
        iVar.f430125g.dead();
        iVar.e(4);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f64480e.e(3);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f64480e.e(2);
    }
}

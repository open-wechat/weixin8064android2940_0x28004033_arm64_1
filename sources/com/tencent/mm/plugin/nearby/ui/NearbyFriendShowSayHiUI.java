package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import r53.i3;

/* loaded from: classes3.dex */
public class NearbyFriendShowSayHiUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ImageView f143256e;

    /* renamed from: f, reason: collision with root package name */
    public String f143257f = "";

    /* renamed from: g, reason: collision with root package name */
    public View f143258g = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c69;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new m(this));
        ((Button) findViewById(R.id.k5n)).setOnClickListener(new n(this));
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(13L);
        View viewFindViewById = findViewById(R.id.gta);
        this.f143258g = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f143258g.setOnClickListener(new o(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2009 && i17 == -1) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.h6j);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        TextView textView = (TextView) findViewById(R.id.m9z);
        rg0.j1.b().c();
        int iE1 = ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).e1();
        if (iE1 == 0) {
            View view = this.f143258g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/nearby/ui/NearbyFriendShowSayHiUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        textView.setText(getResources().getQuantityString(R.plurals.f45664a1, iE1, Integer.valueOf(iE1)));
        this.f143256e = (ImageView) findViewById(R.id.f42245jd0);
        w7 w7VarD1 = ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).d1();
        if (w7VarD1 != null) {
            this.f143257f = w7VarD1.field_sayhiuser;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f143256e, this.f143257f);
        }
    }
}

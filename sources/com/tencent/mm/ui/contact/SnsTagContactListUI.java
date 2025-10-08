package com.tencent.mm.ui.contact;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class SnsTagContactListUI extends MMActivity {

    /* renamed from: e */
    public ListView f193643e;

    /* renamed from: f */
    public bc f193644f;

    /* renamed from: g */
    public final List f193645g = new ArrayList();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.db;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.jfy);
        View viewFindViewById = findViewById(R.id.imk);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/SnsTagContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/SnsTagContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f193643e = (ListView) findViewById(R.id.mf);
        long[] longArrayExtra = getIntent().getLongArrayExtra("sns_tag_list");
        if (longArrayExtra == null) {
            finish();
            return;
        }
        int i16 = 0;
        while (true) {
            int length = longArrayExtra.length;
            List list = this.f193645g;
            if (i16 >= length) {
                ((TextView) findViewById(R.id.df4)).setVisibility(8);
                View viewFindViewById2 = findViewById(R.id.mx);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/contact/SnsTagContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/contact/SnsTagContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f193643e.setBackgroundColor(getResources().getColor(R.color.aaw));
                ((View) this.f193643e.getParent()).setBackgroundColor(getResources().getColor(R.color.aaw));
                bc bcVar = new bc(this, list);
                this.f193644f = bcVar;
                this.f193643e.setAdapter((ListAdapter) bcVar);
                this.f193643e.setVisibility(0);
                this.f193643e.setOnItemClickListener(new zb(this));
                setBackBtn(new ac(this));
                showOptionMenu(false);
                return;
            }
            ((ArrayList) list).add(Long.valueOf(longArrayExtra[i16]));
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bc bcVar = this.f193644f;
        if (bcVar != null) {
            bcVar.notifyDataSetChanged();
        }
    }
}

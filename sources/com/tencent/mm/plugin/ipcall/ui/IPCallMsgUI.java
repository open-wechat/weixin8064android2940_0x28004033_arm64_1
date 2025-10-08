package com.tencent.mm.plugin.ipcall.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class IPCallMsgUI extends MMActivity {

    /* renamed from: e */
    public ListView f134161e;

    /* renamed from: f */
    public q2 f134162f;

    /* renamed from: g */
    public View f134163g;

    /* renamed from: h */
    public View f134164h;

    /* renamed from: i */
    public final ht4.o0 f134165i = new o2(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bm1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.g5f);
        this.f134164h = findViewById(R.id.hgq);
        this.f134161e = (ListView) findViewById(R.id.hgr);
        View viewInflate = ad.b(this).inflate(R.layout.byg, (ViewGroup) null);
        this.f134163g = viewInflate;
        this.f134161e.addFooterView(viewInflate);
        this.f134162f = new q2(this, this, new bz2.g());
        q2 q2Var = this.f134162f;
        q2Var.f196428h = new j2(this);
        this.f134161e.setAdapter((ListAdapter) q2Var);
        this.f134161e.setOnItemClickListener(new k2(this));
        this.f134161e.setOnScrollListener(new l2(this));
        if (this.f134162f.getCount() == 0) {
            this.f134161e.setVisibility(8);
            View view = this.f134164h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(false);
        } else {
            this.f134161e.setVisibility(0);
            View view2 = this.f134164h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(true);
        }
        q2 q2Var2 = this.f134162f;
        if (q2Var2.f134511o >= q2Var2.f134512p) {
            this.f134161e.removeFooterView(this.f134163g);
        }
        setBackBtn(new m2(this));
        q2 q2Var3 = this.f134162f;
        if (q2Var3.f134511o >= q2Var3.f134512p) {
            this.f134161e.removeFooterView(this.f134163g);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.ipcall.model.r.sa().add(this.f134165i);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.plugin.ipcall.model.r.sa().remove(this.f134165i);
        this.f134162f.c();
        bz2.h hVarSa = com.tencent.mm.plugin.ipcall.model.r.sa();
        hVarSa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("isRead", (Short) 1);
        hVarSa.f18736d.e(hVarSa.getTableName(), contentValues, "isRead!=? ", new String[]{"1"});
        super.onDestroy();
    }
}

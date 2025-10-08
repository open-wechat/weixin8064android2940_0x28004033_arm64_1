package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.wcdb.core.Database;
import ho1.k0;
import ho1.l0;
import ko1.d4;
import ko1.h3;
import ko1.r3;
import ko1.t2;
import ko1.u2;
import ko1.v2;
import ko1.v3;
import kotlin.Metadata;
import lq1.a;
import qq1.c;
import vl1.x;
import xl1.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CleanChattingChooseUI extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public long f90328e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44728a15;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1 && intent != null) {
            this.f90328e += intent.getLongExtra("tds", 0L);
            setResult(-1, new Intent().putExtra("tds", this.f90328e));
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideActionbarLine();
        setMMTitle(R.string.bxx);
        setBackBtn(new t2(this));
        k0 k0VarA = k0.f263672p.a(getIntent().getIntExtra("session", -1));
        boolean booleanExtra = getIntent().getBooleanExtra("withOrigin", true);
        View viewFindViewById = findViewById(R.id.t7x);
        viewFindViewById.setOnClickListener(new u2(this, booleanExtra));
        View viewFindViewById2 = findViewById(R.id.t7z);
        viewFindViewById2.setOnClickListener(new v2(this, booleanExtra));
        h3 h3Var = d4.f291929s;
        r3 r3Var = (r3) d4.f291930t.get(new v3(null, null, h.M, new long[]{0, Database.DictDefaultMatchValue}, 0, null, 0, booleanExtra, false, false));
        if (r3Var != null) {
            if (l0.f263696c) {
                r3Var.f281593e = true;
            }
            r3Var.d();
        }
        x.q(28, 0L, new Long[0]);
        a.e(this, c.ChatHistoryManagePage);
        String str = k0VarA.f263675b;
        a.f(this, "storage_manage_sessionid", str);
        a.g(this, 4, 32903);
        a.h(viewFindViewById, "sort_by_chat_size_chat_history");
        a.i(viewFindViewById, "storage_manage_sessionid", str);
        a.k(viewFindViewById, 8, 32903);
        a.h(viewFindViewById2, "sort_by_file_size_chat_history");
        a.i(viewFindViewById2, "storage_manage_sessionid", str);
        a.k(viewFindViewById2, 8, 32903);
    }
}

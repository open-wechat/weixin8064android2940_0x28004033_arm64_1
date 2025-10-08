package com.tencent.mm.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.ListIterator;
import wq4.qp5;

/* loaded from: classes7.dex */
public class AllRemindMsgUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f184977e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f184978f;

    /* renamed from: g, reason: collision with root package name */
    public View f184979g;

    /* renamed from: h, reason: collision with root package name */
    public j0 f184980h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f184981i;

    /* renamed from: m, reason: collision with root package name */
    public final i0 f184982m = new i0(this);

    static {
        new mn0.i(32);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String K6(android.content.Context r16, java.lang.String r17, com.tencent.mm.storage.i8 r18) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.AllRemindMsgUI.K6(android.content.Context, java.lang.String, com.tencent.mm.storage.i8):java.lang.String");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44094dw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.hy_);
        this.f184977e = (RecyclerView) findViewById(R.id.f39682sf);
        this.f184978f = (ProgressBar) findViewById(R.id.lbl);
        this.f184979g = findViewById(R.id.h0g);
        this.f184977e.setVisibility(8);
        this.f184977e.setLayoutManager(new LinearLayoutManager(getContext()));
        j0 j0Var = new j0(this);
        this.f184980h = j0Var;
        this.f184977e.setAdapter(j0Var);
        this.f184980h.registerAdapterDataObserver(new e0(this));
        setBackBtn(new f0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        nt0.n8.e().a(866, this.f184982m);
        nt0.n8.e().a(525, this);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 3L, 1L, false);
        initView();
        ot4.d.b(new i0(this), "load remind data!");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nt0.n8.e().s(866, this.f184982m);
        nt0.n8.e().s(525, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            AppCompatActivity context = getContext();
            String string = getString(R.string.hcq);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = string;
            }
            co.a.makeText(context, str, 0).show();
            return;
        }
        if (n1Var.getType() != 525) {
            return;
        }
        qp5 qp5Var = (qp5) ((com.tencent.mm.modelsimple.f1) n1Var).f67182e.f66620a.f66594a;
        LinkedList linkedList = this.f184981i;
        if (linkedList != null) {
            ListIterator listIterator = linkedList.listIterator();
            while (listIterator.hasNext()) {
                if (((q0) listIterator.next()).f196370j == qp5Var.f408431e.f402270d) {
                    listIterator.remove();
                }
            }
        }
        this.f184980h.notifyDataSetChanged();
    }
}

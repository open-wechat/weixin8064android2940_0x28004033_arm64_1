package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes9.dex */
public class SelectServiceNotifySenderUI extends MMActivity {

    /* renamed from: e */
    public ListView f61048e;

    /* renamed from: f */
    public MMEditText f61049f;

    /* renamed from: g */
    public View f61050g;

    /* renamed from: h */
    public SelectMemberScrollBar f61051h;

    /* renamed from: i */
    public mb f61052i;

    /* renamed from: m */
    public String f61053m;

    /* renamed from: n */
    public boolean f61054n;

    /* renamed from: o */
    public String f61055o;

    /* renamed from: p */
    public TextView f61056p;

    /* renamed from: q */
    public final List f61057q = new ArrayList();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str = this.f61053m;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        setMMTitle(str);
        ListView listView = (ListView) findViewById(R.id.jf5);
        this.f61048e = listView;
        listView.setBackgroundResource(R.color.BW_93);
        this.f61050g = findViewById(R.id.mjl);
        this.f61056p = (TextView) findViewById(R.id.dg2);
        this.f61052i = new mb(this, this);
        new HashSet().add(nt0.w1.s());
        this.f61048e.setAdapter((ListAdapter) this.f61052i);
        SelectMemberScrollBar selectMemberScrollBar = (SelectMemberScrollBar) findViewById(R.id.jft);
        this.f61051h = selectMemberScrollBar;
        selectMemberScrollBar.setOnScrollBarTouchListener(new db(this));
        this.f61051h.setVisibility(0);
        MMEditText mMEditText = (MMEditText) findViewById(R.id.mjh);
        this.f61049f = mMEditText;
        mMEditText.addTextChangedListener(new fb(this));
        mb mbVar = this.f61052i;
        View view = mbVar.f61396n.f61050g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "loadData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter", "loadData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rg0.j1.e().j(new ib(mbVar));
        setBackBtn(new gb(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectServiceNotifySenderUI", "[onCreate]", null);
        getIntent().getIntExtra("from_scene", 0);
        this.f61053m = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f61054n = getIntent().getBooleanExtra("is_show_owner", true);
        this.f61055o = getIntent().getStringExtra("service_notify_session_id");
        initView();
    }
}

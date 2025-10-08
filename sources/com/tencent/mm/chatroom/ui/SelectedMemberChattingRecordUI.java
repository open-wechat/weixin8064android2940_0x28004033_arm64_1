package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class SelectedMemberChattingRecordUI extends MMActivity {

    /* renamed from: o */
    public static final rj.j f61058o = new mn0.i(32);

    /* renamed from: e */
    public MMLoadMoreListView f61059e;

    /* renamed from: f */
    public View f61060f;

    /* renamed from: g */
    public View f61061g;

    /* renamed from: h */
    public ub f61062h;

    /* renamed from: i */
    public String f61063i;

    /* renamed from: m */
    public String f61064m;

    /* renamed from: n */
    public int f61065n = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cjv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        View view = this.f61061g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMLoadMoreListView mMLoadMoreListView = (MMLoadMoreListView) findViewById(R.id.jf5);
        this.f61059e = mMLoadMoreListView;
        mMLoadMoreListView.g();
        ub ubVar = new ub(this, this, this.f61063i, this.f61064m, this.f61065n);
        this.f61062h = ubVar;
        this.f61059e.setAdapter((ListAdapter) ubVar);
        View viewFindViewById = findViewById(R.id.mjj);
        this.f61060f = viewFindViewById;
        if (this.f61065n == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/chatroom/ui/SelectedMemberChattingRecordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f61059e.setVisibility(8);
        }
        this.f61059e.setOnItemClickListener(new rb(this));
        this.f61059e.setOnLoadMoreListener(new sb(this));
        setBackBtn(new tb(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectedMemberChattingRecordUI", "[onCreate]", null);
        this.f61063i = getIntent().getStringExtra("RoomInfo_Id");
        this.f61064m = getIntent().getStringExtra("room_member");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectedMemberChattingRecordUI", "roomId:%s", this.f61063i);
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMMTitle(stringExtra);
        this.f61061g = findViewById(R.id.mjk);
        ((rd5.t0) rd5.t0.f344539d).p(new qb(this));
    }
}

package com.tencent.mm.ui.contact;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsObjectDetailEvent;
import com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.oh5;

/* loaded from: classes4.dex */
public class SnsLabelContactListUI extends MMActivity {

    /* renamed from: e */
    public ListView f193634e;

    /* renamed from: f */
    public fb f193635f;

    /* renamed from: g */
    public final ArrayList f193636g = new ArrayList();

    /* renamed from: h */
    public int f193637h;

    /* renamed from: i */
    public String f193638i;

    /* renamed from: m */
    public SnsObject f193639m;

    /* renamed from: n */
    public ReturnSnsObjectDetailEventListener f193640n;

    public class ReturnSnsObjectDetailEventListener extends IListener<ReturnSnsObjectDetailEvent> {
        public ReturnSnsObjectDetailEventListener() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = -1656522510;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ReturnSnsObjectDetailEvent returnSnsObjectDetailEvent = (ReturnSnsObjectDetailEvent) iEvent;
            if (!(returnSnsObjectDetailEvent instanceof ReturnSnsObjectDetailEvent)) {
                return false;
            }
            SnsObject snsObject = returnSnsObjectDetailEvent.f52058g.f212437a;
            SnsLabelContactListUI snsLabelContactListUI = SnsLabelContactListUI.this;
            snsLabelContactListUI.f193639m = snsObject;
            if (snsObject != null) {
                snsLabelContactListUI.K6();
                snsLabelContactListUI.initView();
            } else {
                snsLabelContactListUI.initView();
                tw4.e1.s(snsLabelContactListUI, snsLabelContactListUI.getString(R.string.jb4), "", new gb(this));
            }
            return true;
        }
    }

    public final void K6() {
        int i16 = this.f193639m.ExtFlag;
        if ((i16 & 1) == 0) {
            return;
        }
        int i17 = i16 & 2;
        ArrayList arrayList = this.f193636g;
        if (i17 > 0) {
            this.f193638i = getString(R.string.jb1);
            Iterator<oh5> it = this.f193639m.BlackList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f406577d);
            }
            return;
        }
        if ((i16 & 4) > 0) {
            this.f193638i = getString(R.string.jb2);
            Iterator<oh5> it5 = this.f193639m.GroupUser.iterator();
            while (it5.hasNext()) {
                arrayList.add(it5.next().f406577d);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.db;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f193638i);
        View viewFindViewById = findViewById(R.id.imk);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/contact/SnsLabelContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/contact/SnsLabelContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f193634e = (ListView) findViewById(R.id.mf);
        ((TextView) findViewById(R.id.df4)).setVisibility(8);
        View viewFindViewById2 = findViewById(R.id.mx);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/contact/SnsLabelContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/contact/SnsLabelContactListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f193634e.setBackgroundColor(getResources().getColor(R.color.aaw));
        ((View) this.f193634e.getParent()).setBackgroundColor(getResources().getColor(R.color.aaw));
        setBackBtn(new db(this));
        showOptionMenu(false);
        ArrayList arrayList3 = this.f193636g;
        if (arrayList3 == null || arrayList3.size() == 0) {
            return;
        }
        fb fbVar = new fb(this, arrayList3);
        this.f193635f = fbVar;
        this.f193634e.setAdapter((ListAdapter) fbVar);
        this.f193634e.setVisibility(0);
        this.f193634e.setOnItemClickListener(new eb(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LinkedList<oh5> linkedList;
        LinkedList<oh5> linkedList2;
        super.onCreate(bundle);
        ReturnSnsObjectDetailEventListener returnSnsObjectDetailEventListener = new ReturnSnsObjectDetailEventListener();
        this.f193640n = returnSnsObjectDetailEventListener;
        returnSnsObjectDetailEventListener.alive();
        int intExtra = getIntent().getIntExtra("sns_label_sns_info", -1);
        this.f193637h = intExtra;
        if (intExtra == -1) {
            finish();
            return;
        }
        GetSnsObjectDetailEvent getSnsObjectDetailEvent = new GetSnsObjectDetailEvent();
        getSnsObjectDetailEvent.f51757g.f213588a = this.f193637h;
        getSnsObjectDetailEvent.e();
        SnsObject snsObject = getSnsObjectDetailEvent.f51758h.f213669a;
        this.f193639m = snsObject;
        if (snsObject != null) {
            if (snsObject.ExtFlag != 3 || (linkedList2 = snsObject.BlackList) == null || linkedList2.size() <= 0) {
                SnsObject snsObject2 = this.f193639m;
                if (snsObject2.ExtFlag != 5 || (linkedList = snsObject2.GroupUser) == null || linkedList.size() <= 0) {
                    return;
                }
            }
            K6();
            initView();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f193640n.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        fb fbVar = this.f193635f;
        if (fbVar != null) {
            fbVar.notifyDataSetChanged();
        }
    }
}

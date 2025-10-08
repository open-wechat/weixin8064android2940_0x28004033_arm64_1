package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SelectDelMemberUI extends SelectMemberUI {

    /* renamed from: w */
    public static final /* synthetic */ int f61027w = 0;

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public HashSet L6() {
        HashSet hashSet = new HashSet();
        if (this.f61038o.R0(nt0.w1.s())) {
            return hashSet;
        }
        for (String str : this.f61038o.J0()) {
            if (this.f61038o.O0(str) || this.f61038o.R0(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void N6() {
        super.N6();
        getIntent().getIntExtra("room_member_count", 0);
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        if (this.f61031e.getAdapter() != this.f61036m) {
            ((bb) view.getTag()).f61128f.performClick();
            return;
        }
        com.tencent.mm.ui.contact.item.i iVar = (com.tencent.mm.ui.contact.item.i) view.getTag();
        ImageView imageView = iVar.f193955b;
        if (imageView == null || !(imageView.getTag() instanceof String)) {
            return;
        }
        String str = (String) iVar.f193955b.getTag();
        if (this.f61041r.contains(str)) {
            this.f61041r.remove(str);
        } else {
            this.f61041r.add(str);
        }
        V6();
        this.f61036m.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void S6(View view, LinearLayout linearLayout, ImageButton imageButton, int i16, String str) {
        super.S6(view, linearLayout, imageButton, i16, str);
        V6();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean T6() {
        return false;
    }

    public final List U6(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList.add((String) ((HashMap) this.f61042s).get((String) it.next()));
        }
        return linkedList;
    }

    public final void V6() {
        if (this.f61041r.size() <= 0) {
            updateOptionMenuText(1, getString(R.string.boq));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.boq) + "(" + this.f61041r.size() + ")");
        enableOptionMenu(1, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        hideVKB();
        super.finish();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(getString(R.string.i4q));
        addTextOptionMenu(1, getString(R.string.boq), new ha(this), null, com.tencent.mm.ui.xa.RED);
        V6();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.f61041r.contains(str);
    }
}

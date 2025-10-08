package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.f04;
import wq4.iw;

/* loaded from: classes7.dex */
public class SelectRoomFollowMemberManagerUI extends SelectMemberUI {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f61046x = 0;

    /* renamed from: w, reason: collision with root package name */
    public final HashSet f61047w = new HashSet();

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void N6() {
        LinkedList linkedList;
        super.N6();
        f04 f04Var = this.f61038o.field_localChatRoomWatchMembers;
        if (f04Var == null || (linkedList = f04Var.f398686e) == null) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            HashSet hashSet = this.f61047w;
            if (!zHasNext) {
                this.f61041r.addAll(hashSet);
                return;
            }
            iw iwVar = (iw) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(iwVar.f401917d) && !hashSet.contains(iwVar.f401917d) && this.f61038o.J0().contains(iwVar.f401917d)) {
                hashSet.add(iwVar.f401917d);
            }
        }
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public List Q6() {
        return this.f61038o.J0();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        String str;
        if (this.f61031e.getAdapter() == this.f61036m) {
            com.tencent.mm.ui.contact.item.i iVar = (com.tencent.mm.ui.contact.item.i) view.getTag();
            ImageView imageView = iVar.f193955b;
            str = (imageView == null || !(imageView.getTag() instanceof String)) ? "" : (String) iVar.f193955b.getTag();
        } else {
            bb bbVar = (bb) view.getTag();
            String strH1 = bbVar.f61123a.f61503a.h1();
            bbVar.f61123a.f61503a.l2();
            bbVar.f61123a.f61503a.k2();
            str = strH1;
        }
        if (!this.f61041r.contains(str) && this.f61041r.size() >= com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("RoomLimitWatchMemberMax"), 4)) {
            tw4.e1.D(getContext(), getString(R.string.i6k, com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("RoomLimitWatchMemberMax"), 4) + ""), "", getString(R.string.f46425vi), false, null);
            return;
        }
        if (this.f61031e.getAdapter() == this.f61036m) {
            ImageView imageView2 = ((com.tencent.mm.ui.contact.item.i) view.getTag()).f193955b;
            if (imageView2 != null && (imageView2.getTag() instanceof String)) {
                if (this.f61041r.contains(str)) {
                    this.f61041r.remove(str);
                } else {
                    this.f61041r.add(str);
                }
                this.f61036m.notifyDataSetChanged();
            }
        } else {
            bb bbVar2 = (bb) view.getTag();
            if (this.f61041r.contains(str)) {
                this.f61041r.remove(str);
                bbVar2.f61127e.setImageResource(R.drawable.f38060oo);
            } else {
                this.f61041r.add(str);
                bbVar2.f61127e.setImageResource(R.raw.checkbox_selected);
            }
        }
        U6(true);
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void S6(View view, LinearLayout linearLayout, ImageButton imageButton, int i16, String str) {
        R6(view, i16, 0L);
    }

    public final void U6(boolean z16) {
        boolean z17;
        if (this.f61041r.size() > 0) {
            updateOptionMenuText(1, getString(R.string.f46412v5) + "(" + this.f61041r.size() + ")");
        } else {
            updateOptionMenuText(1, getString(R.string.f46412v5));
        }
        int size = this.f61041r.size();
        HashSet hashSet = this.f61047w;
        if (size == hashSet.size()) {
            Iterator it = this.f61041r.iterator();
            z17 = true;
            while (it.hasNext()) {
                if (!hashSet.contains((String) it.next())) {
                    z17 = false;
                }
            }
            if (!z17) {
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    if (!this.f61041r.contains((String) it5.next())) {
                        z17 = false;
                    }
                }
            }
        } else {
            z17 = false;
        }
        if (z17) {
            enableOptionMenu(1, false);
        } else {
            enableOptionMenu(1, z16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        hideVKB();
        super.finish();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(getString(R.string.i6i));
        addTextOptionMenu(1, getString(R.string.f46412v5), new cb(this), null, com.tencent.mm.ui.xa.GREEN);
        U6(false);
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

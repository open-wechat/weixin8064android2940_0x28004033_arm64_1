package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class SelectAddRoomManagerUI extends SelectMemberUI {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f61016x = 0;

    /* renamed from: w, reason: collision with root package name */
    public final HashSet f61017w = new HashSet();

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public HashSet M6() {
        return this.f61017w;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void N6() {
        super.N6();
        for (String str : this.f61038o.J0()) {
            if (this.f61038o.O0(str)) {
                this.f61017w.add(str);
            }
        }
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        bb bbVar = (bb) view.getTag();
        bbVar.f61123a.f61503a.l2();
        String strH1 = bbVar.f61123a.f61503a.h1();
        bbVar.f61123a.f61503a.k2();
        this.f61041r.size();
        HashSet hashSet = this.f61017w;
        hashSet.size();
        if (this.f61041r.contains(strH1) || this.f61041r.size() + hashSet.size() < 3) {
            bbVar.f61128f.performClick();
            U6();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        r1Var.t(getString(R.string.lno));
        r1Var.m(R.string.f46425vi);
        r1Var.l(new y9(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void S6(View view, LinearLayout linearLayout, ImageButton imageButton, int i16, String str) {
        super.S6(view, linearLayout, imageButton, i16, str);
        U6();
    }

    public final void U6() {
        if (this.f61041r.size() <= 0) {
            updateOptionMenuText(1, getString(R.string.f46412v5));
            enableOptionMenu(1, false);
            return;
        }
        updateOptionMenuText(1, getString(R.string.f46412v5) + "(" + this.f61041r.size() + ")");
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
        setMMTitle(getString(R.string.i6i));
        addTextOptionMenu(1, getString(R.string.f46412v5), new x9(this), null, com.tencent.mm.ui.xa.GREEN);
        U6();
    }
}

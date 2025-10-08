package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SelectDelRoomManagerUI extends SelectMemberUI {

    /* renamed from: y */
    public static final /* synthetic */ int f61028y = 0;

    /* renamed from: w */
    public boolean f61029w = false;

    /* renamed from: x */
    public final List f61030x = new ArrayList();

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public BaseAdapter K6() {
        return this.f61037n;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void N6() {
        super.N6();
        String stringExtra = getIntent().getStringExtra("RoomManagers");
        if (stringExtra != null) {
            for (String str : stringExtra.split(",")) {
                ((ArrayList) this.f61030x).add(str);
            }
        }
        this.f61029w = true;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean O6() {
        return true;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean P6() {
        return false;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public List Q6() {
        return this.f61030x;
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        ((bb) view.getTag()).f61128f.performClick();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void S6(View view, LinearLayout linearLayout, ImageButton imageButton, int i16, String str) {
        super.S6(view, linearLayout, imageButton, i16, str);
        if (this.f61041r.size() > 0) {
            enableOptionMenu(1, true);
        } else {
            enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public boolean T6() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        hideVKB();
        super.finish();
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(getString(this.f61029w ? R.string.i6b : R.string.i6a));
        addTextOptionMenu(1, getString(R.string.v5), new ka(this), null, this.f61029w ? com.tencent.mm.ui.xa.RED : com.tencent.mm.ui.xa.GREEN);
        if (this.f61041r.size() > 0) {
            enableOptionMenu(1, true);
        } else {
            enableOptionMenu(1, false);
        }
    }
}

package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.DelChatroomMemberUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f187288d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187289e;

    /* renamed from: f */
    public final /* synthetic */ LinkedList f187290f;

    /* renamed from: g */
    public final /* synthetic */ int f187291g;

    /* renamed from: h */
    public final /* synthetic */ LinkedList f187292h;

    /* renamed from: i */
    public final /* synthetic */ int f187293i;

    /* renamed from: m */
    public final /* synthetic */ g2 f187294m;

    public e1(g2 g2Var, boolean z16, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, int i16, LinkedList linkedList2, int i17) {
        this.f187294m = g2Var;
        this.f187288d = z16;
        this.f187289e = i8Var;
        this.f187290f = linkedList;
        this.f187291g = i16;
        this.f187292h = linkedList2;
        this.f187293i = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (!this.f187288d) {
            g2.i0(this.f187294m, this.f187289e, this.f187290f, this.f187292h, this.f187293i, this.f187291g, false);
            return;
        }
        g2 g2Var = this.f187294m;
        g2Var.f187415q = null;
        s80.f fVarM6 = DelChatroomMemberUI.M6(g2Var.f186947d.v(), this.f187289e, 2, (String) this.f187290f.get(0), new d1(this));
        ProgressDialog progressDialog = g2Var.f187409h;
        if (progressDialog == null) {
            g2Var.f187409h = tw4.e1.P(g2Var.f186947d.g(), g2Var.f186947d.g().getString(R.string.yv), g2Var.f186947d.g().getString(R.string.i4_), true, true, new g1(g2Var, fVarM6));
        } else {
            progressDialog.show();
        }
    }
}

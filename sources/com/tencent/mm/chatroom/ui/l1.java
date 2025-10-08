package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class l1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f61350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f61351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f61352c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DelChatroomMemberUI f61353d;

    public l1(DelChatroomMemberUI delChatroomMemberUI, String str, boolean z16, List list) {
        this.f61353d = delChatroomMemberUI;
        this.f61350a = str;
        this.f61351b = z16;
        this.f61352c = list;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        com.tencent.mm.storage.d3 d3Var;
        DelChatroomMemberUI delChatroomMemberUI = this.f61353d;
        if (delChatroomMemberUI.f60808o == 1) {
            DelChatroomMemberUI.L6(delChatroomMemberUI, delChatroomMemberUI.f60813t, delChatroomMemberUI.f60809p, delChatroomMemberUI.f60805i, delChatroomMemberUI.f60802f.getCount(), 1, 2, this.f61350a);
        }
        ProgressDialog progressDialog = delChatroomMemberUI.f60812s;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        tw4.e1.S(delChatroomMemberUI, this.f61351b ? delChatroomMemberUI.getString(R.string.igm) : delChatroomMemberUI.getString(R.string.i4o));
        w1 w1Var = delChatroomMemberUI.f60802f;
        w1Var.getClass();
        boolean z16 = false;
        for (String str2 : this.f61352c) {
            List list = w1Var.f61592d;
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    d3Var = (com.tencent.mm.storage.d3) it.next();
                    if (d3Var.h1().equals(str2)) {
                        break;
                    }
                } else {
                    d3Var = null;
                    break;
                }
            }
            if (d3Var != null) {
                ((LinkedList) list).remove(d3Var);
                z16 = true;
            }
        }
        if (z16) {
            w1Var.notifyDataSetChanged();
        }
        delChatroomMemberUI.f60801e.post(new k1(this));
    }
}

package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i9 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61298d;

    public i9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61298d = seeRoomMemberUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        SeeRoomMemberUI seeRoomMemberUI = this.f61298d;
        if (seeRoomMemberUI.f61009u) {
            com.tencent.mm.storage.d3 d3Var = seeRoomMemberUI.f60997f.getItem(i16).f61438b;
            if (d3Var == null) {
                return true;
            }
            if (seeRoomMemberUI.f60998g.field_roomowner.equals(d3Var.h1())) {
                return true;
            }
            tw4.e1.t(seeRoomMemberUI, seeRoomMemberUI.getString(R.string.i4b), "", new g9(this, i16), new h9(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "U are not a roomowner", null);
        }
        return true;
    }
}

package com.tencent.mm.ui.chatting.presenter;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;
import java.util.Set;

/* loaded from: classes7.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f189983d;

    /* renamed from: e */
    public final /* synthetic */ Set f189984e;

    /* renamed from: f */
    public final /* synthetic */ i8 f189985f;

    /* renamed from: g */
    public final /* synthetic */ s f189986g;

    public r(s sVar, int i16, Set set, i8 i8Var) {
        this.f189986g = sVar;
        this.f189983d = i16;
        this.f189984e = set;
        this.f189985f = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "delete message", null);
        bz4.a.f18829a.h(19, this.f189983d);
        com.tencent.mm.ui.chatting.e3.a(this.f189986g.f189995d, this.f189984e, new q(this));
    }
}

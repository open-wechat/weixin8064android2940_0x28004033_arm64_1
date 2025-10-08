package com.tencent.mm.ui.chatting.presenter;

import android.content.DialogInterface;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Set f189922d;

    /* renamed from: e */
    public final /* synthetic */ List f189923e;

    /* renamed from: f */
    public final /* synthetic */ u1 f189924f;

    public h1(u1 u1Var, Set set, List list) {
        this.f189924f = u1Var;
        this.f189922d = set;
        this.f189923e = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "delete message", null);
        com.tencent.mm.ui.chatting.e3.a(this.f189924f.f190017f, this.f189922d, new g1(this));
    }
}

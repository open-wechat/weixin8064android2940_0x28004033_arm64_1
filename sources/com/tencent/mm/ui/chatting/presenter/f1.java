package com.tencent.mm.ui.chatting.presenter;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.storage.i8;
import dl.d4;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DoFavoriteEvent f189900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f189901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u1 f189902f;

    public f1(u1 u1Var, DoFavoriteEvent doFavoriteEvent, List list) {
        this.f189902f = u1Var;
        this.f189900d = doFavoriteEvent;
        this.f189901e = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DoFavoriteEvent doFavoriteEvent = this.f189900d;
        d4 d4Var = doFavoriteEvent.f51437g;
        if (d4Var.f212559c == 14 && d4Var.f212557a.f410838f.size() == 0) {
            return;
        }
        this.f189902f.c(doFavoriteEvent);
        Iterator it = this.f189901e.iterator();
        while (it.hasNext()) {
            com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (i8) it.next(), 0);
        }
    }
}

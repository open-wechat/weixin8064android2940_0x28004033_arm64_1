package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class b5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f187032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DoFavoriteEvent f187033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f187034f;

    public b5(c5 c5Var, List list, DoFavoriteEvent doFavoriteEvent) {
        this.f187034f = c5Var;
        this.f187032d = list;
        this.f187033e = doFavoriteEvent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws UnsupportedEncodingException {
        for (com.tencent.mm.storage.i8 i8Var : this.f187032d) {
            if (!i8Var.p2() && !i8Var.F2()) {
                DoFavoriteEvent doFavoriteEvent = this.f187033e;
                dl.d4 d4Var = doFavoriteEvent.f51437g;
                int i17 = d4Var.f212559c;
                c5 c5Var = this.f187034f;
                if (i17 == 14 && d4Var.f212557a.f410838f.size() == 0) {
                    c5Var.f187160d.j0();
                    return;
                }
                c5Var.b(doFavoriteEvent);
                Iterator it = c5Var.f187160d.k0().iterator();
                while (it.hasNext()) {
                    com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (com.tencent.mm.storage.i8) it.next(), 0);
                }
                return;
            }
        }
    }
}

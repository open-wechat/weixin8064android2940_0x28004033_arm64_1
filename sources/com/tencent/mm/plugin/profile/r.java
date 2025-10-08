package com.tencent.mm.plugin.profile;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.storage.d3;
import dl.x00;
import tw4.t4;

/* loaded from: classes7.dex */
public class r implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f144864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f144865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f144866f;

    public r(l lVar, Context context, d3 d3Var) {
        this.f144866f = lVar;
        this.f144864d = context;
        this.f144865e = d3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        int itemId = menuItem.getItemId();
        Context context = this.f144864d;
        d3 d3Var = this.f144865e;
        l lVar = this.f144866f;
        if (itemId == 1) {
            lVar.getClass();
            VoipEvent voipEvent = new VoipEvent();
            x00 x00Var = voipEvent.f52286g;
            x00Var.f214525b = 5;
            x00Var.f214528e = d3Var.h1();
            x00Var.f214527d = context;
            x00Var.f214529f = 4;
            voipEvent.e();
            return;
        }
        if (itemId != 2) {
            return;
        }
        lVar.getClass();
        VoipEvent voipEvent2 = new VoipEvent();
        x00 x00Var2 = voipEvent2.f52286g;
        x00Var2.f214525b = 5;
        x00Var2.f214528e = d3Var.h1();
        x00Var2.f214527d = context;
        x00Var2.f214529f = 2;
        voipEvent2.e();
    }
}

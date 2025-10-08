package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.os.Message;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public class b0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ AddFavoriteUI f197037a;

    public b0(AddFavoriteUI addFavoriteUI) {
        this.f197037a = addFavoriteUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        ArrayList<? extends Parcelable> arrayList;
        int i16 = AddFavoriteUI.f196753q;
        AddFavoriteUI addFavoriteUI = this.f197037a;
        addFavoriteUI.O6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "filepath:[%s]", addFavoriteUI.f196757h);
        int iP6 = addFavoriteUI.P6(addFavoriteUI.getIntent().resolveType(addFavoriteUI));
        if (iP6 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "launch, msgType is invalid", null);
            addFavoriteUI.finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "filepath:[%s] dealWithMultiItem msgType is %d", addFavoriteUI.f196757h, Integer.valueOf(iP6));
        if (iP6 == 8 && !com.tencent.mm.sdk.platformtools.x8.K0(addFavoriteUI.f196757h)) {
            addFavoriteUI.N6(iP6, addFavoriteUI.f196757h, null, false);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.c2.c(addFavoriteUI.getIntent(), "Intro_Switch", false) || !nt0.n8.h() || rg0.m.s()) {
            Intent intent = new Intent(addFavoriteUI, (Class<?>) AddFavoriteUI.class);
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            if (com.tencent.mm.sdk.platformtools.x8.L0(addFavoriteUI.f196759m)) {
                arrayList = new ArrayList<>(0);
            } else {
                arrayList = new ArrayList<>(addFavoriteUI.f196759m.size());
                Iterator it = addFavoriteUI.f196759m.iterator();
                while (it.hasNext()) {
                    arrayList.add(com.tencent.mm.sdk.platformtools.i1.b(addFavoriteUI.getContext(), new com.tencent.mm.vfs.r6((String) it.next())));
                }
            }
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            intent.addFlags(268435456).addFlags(32768);
            intent.setType(addFavoriteUI.getIntent().getType());
            MMWizardActivity.P6(addFavoriteUI, new Intent(addFavoriteUI, (Class<?>) SimpleLoginUI.class).addFlags(32768).addFlags(268435456), intent);
            addFavoriteUI.finish();
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ArrayList<String> arrayList2 = addFavoriteUI.f196759m;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or paths is empty", null);
            d4Var.f212568l = R.string.cac;
        } else if (arrayList2.size() > 9) {
            d4Var.f212568l = -20240419;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavDataSource", "do fill event info(fav simple images), paths %s sourceType %d", arrayList2, 13);
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            for (String str : arrayList2) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    zk0 zk0Var = new zk0();
                    zk0Var.k0(2);
                    zk0Var.V = str;
                    zk0Var.B0(true);
                    tl0Var.f410838f.add(zk0Var);
                }
            }
            bm0Var.e(nt0.w1.s());
            bm0Var.j(nt0.w1.s());
            bm0Var.g(13);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            bm0Var.c(System.currentTimeMillis());
            tl0Var.o(bm0Var);
            d4Var.f212560d = "";
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 2;
        }
        d4Var.f212565i = addFavoriteUI;
        d4Var.f212571o = new d0(addFavoriteUI);
        d4Var.f212572p = new e0(addFavoriteUI);
        nt0.n8.e().a(837, addFavoriteUI);
        rg0.j1.d().g(new com.tencent.mm.modelsimple.b0(1, addFavoriteUI.f196759m, addFavoriteUI.getCallerPackage()));
        addFavoriteUI.Q6();
        addFavoriteUI.f196756g = doFavoriteEvent;
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;

/* renamed from: com.tencent.mm.ui.chatting.viewitems.do */
/* loaded from: classes7.dex */
public class Cdo implements oq4.g {

    /* renamed from: a */
    public final /* synthetic */ eo f190829a;

    public Cdo(eo eoVar) {
        this.f190829a = eoVar;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 2002) {
            return;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LocationClickListener", "[onActivityResult] null == data, requestCode:%s resultCode:%s", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        if (intent.getBooleanExtra("kfavorite", false)) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.l(doFavoriteEvent, intent);
            BaseChattingUIFragment baseChattingUIFragment = this.f190829a.f190062d.f315264l;
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212566j = baseChattingUIFragment;
            d4Var.f212569m = 42;
            doFavoriteEvent.e();
        }
    }
}

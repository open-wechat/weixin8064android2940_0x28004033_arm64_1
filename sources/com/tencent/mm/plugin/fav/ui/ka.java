package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import dl.zl;

/* loaded from: classes13.dex */
public class ka implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95555d;

    public ka(FavoriteIndexUI favoriteIndexUI) {
        this.f95555d = favoriteIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FavoriteIndexUI.Y;
        FavoriteIndexUI favoriteIndexUI = this.f95555d;
        favoriteIndexUI.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = new NotifyWNNoteOperationEvent();
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        zlVar.field_localId = jCurrentTimeMillis;
        zlVar.f214752d = favoriteIndexUI.getContext();
        notifyWNNoteOperationEvent.f51900g.f214749a = 9;
        notifyWNNoteOperationEvent.e();
        return true;
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class yi implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSharePostUI f104938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f104939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104940f;

    public yi(FinderSharePostUI finderSharePostUI, String str, String str2) {
        this.f104938d = finderSharePostUI;
        this.f104939e = str;
        this.f104940f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        String str = this.f104939e;
        String str2 = this.f104940f;
        FinderSharePostUI finderSharePostUI = this.f104938d;
        finderSharePostUI.V6(-8, "", str, str2);
        finderSharePostUI.T6();
    }
}

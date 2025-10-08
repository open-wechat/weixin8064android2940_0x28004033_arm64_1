package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class aj implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSharePostUI f103942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f103943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f103944f;

    public aj(FinderSharePostUI finderSharePostUI, String str, String str2) {
        this.f103942d = finderSharePostUI;
        this.f103943e = str;
        this.f103944f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        String str = this.f103943e;
        String str2 = this.f103944f;
        FinderSharePostUI finderSharePostUI = this.f103942d;
        finderSharePostUI.V6(-9, "", str, str2);
        finderSharePostUI.T6();
    }
}

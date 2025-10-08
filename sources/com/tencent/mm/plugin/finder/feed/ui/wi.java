package com.tencent.mm.plugin.finder.feed.ui;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class wi implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSharePostUI f104859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f104860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104861f;

    public wi(FinderSharePostUI finderSharePostUI, String str, String str2) {
        this.f104859d = finderSharePostUI;
        this.f104860e = str;
        this.f104861f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        String str = this.f104860e;
        String str2 = this.f104861f;
        FinderSharePostUI finderSharePostUI = this.f104859d;
        finderSharePostUI.V6(-7, "", str, str2);
        finderSharePostUI.T6();
    }
}

package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes13.dex */
public class lb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f95579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nb f95581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f95582g;

    public lb(List list, int i16, nb nbVar, Dialog dialog) {
        this.f95579d = list;
        this.f95580e = i16;
        this.f95581f = nbVar;
        this.f95582g = dialog;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        vz1.o1.o(this.f95579d, this.f95580e);
        nb nbVar = this.f95581f;
        if (nbVar != null) {
            nbVar.a();
        }
        com.tencent.mm.sdk.platformtools.x3.h(new kb(this));
    }
}

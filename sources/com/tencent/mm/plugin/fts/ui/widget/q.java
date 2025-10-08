package com.tencent.mm.plugin.fts.ui.widget;

import android.view.MenuItem;
import java.util.ArrayList;
import org.json.JSONException;
import tw4.t4;

/* loaded from: classes9.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ts2.f f129970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f129971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f129972f;

    public q(ts2.f fVar, s sVar, long j16) {
        this.f129970d = fVar;
        this.f129971e = sVar;
        this.f129972f = j16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        ts2.i iVar = (ts2.i) ((ArrayList) this.f129970d.f366805f).get(i16);
        kotlin.jvm.internal.o.d(iVar);
        this.f129971e.b(iVar, this.f129972f);
    }
}

package com.tencent.mm.plugin.offline;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f143685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f143686e;

    public t(u uVar, MMActivity mMActivity) {
        this.f143686e = uVar;
        this.f143685d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v vVar = this.f143686e.f143687c;
        vVar.o(this.f143685d, 0, vVar.f200444c);
    }
}

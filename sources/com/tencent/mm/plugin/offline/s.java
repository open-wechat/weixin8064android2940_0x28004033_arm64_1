package com.tencent.mm.plugin.offline;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f143682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f143683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f143684f;

    public s(u uVar, MMActivity mMActivity, int i16) {
        this.f143684f = uVar;
        this.f143682d = mMActivity;
        this.f143683e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f143683e;
        MMActivity mMActivity = this.f143682d;
        mq4.z.b(mMActivity, i17);
        v vVar = this.f143684f.f143687c;
        vVar.o(mMActivity, 0, vVar.f200444c);
    }
}

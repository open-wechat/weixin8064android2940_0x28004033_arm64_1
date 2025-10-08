package at;

import android.content.DialogInterface;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordDetailUI f9024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f9025e;

    public e(RecordDetailUI recordDetailUI, i8 i8Var) {
        this.f9024d = recordDetailUI;
        this.f9025e = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        RecordDetailUI.L6(this.f9024d, this.f9025e);
        dialogInterface.dismiss();
    }
}

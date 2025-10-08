package cz4;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.e3;
import java.util.Set;

/* loaded from: classes7.dex */
public final class y1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f207287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f207288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f207289f;

    public y1(a2 a2Var, Set set, i8 i8Var) {
        this.f207287d = a2Var;
        this.f207288e = set;
        this.f207289f = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        a2 a2Var = this.f207287d;
        com.tencent.mm.sdk.platformtools.m2.j(a2Var.f207058d, "delete message", null);
        bz4.a.f18829a.b(19);
        e3.a(a2Var.getActivity(), this.f207288e, new x1(this.f207289f, a2Var));
    }
}

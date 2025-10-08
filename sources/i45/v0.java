package i45;

import android.content.DialogInterface;
import java.util.LinkedList;
import xp4.d4;

/* loaded from: classes7.dex */
public final class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f266950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f266951e;

    public v0(z0 z0Var, LinkedList linkedList) {
        this.f266950d = z0Var;
        this.f266951e = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        z0 z0Var = this.f266950d;
        z0Var.getClass();
        LinkedList linkedList = this.f266951e;
        nh5.a.g(null, linkedList.size() > 0);
        LinkedList linkedList2 = new LinkedList();
        int size = linkedList.size();
        for (int i17 = 0; i17 < size; i17++) {
            linkedList2.add(3);
        }
        new d4(z0Var.getActivity(), w0.f266954a).f(linkedList, linkedList2, null);
    }
}

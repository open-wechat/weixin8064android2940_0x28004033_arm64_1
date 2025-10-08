package i45;

import android.content.DialogInterface;
import java.util.LinkedList;
import xp4.d4;

/* loaded from: classes7.dex */
public final class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f266924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f266925e;

    public n0(s0 s0Var, LinkedList linkedList) {
        this.f266924d = s0Var;
        this.f266925e = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        s0 s0Var = this.f266924d;
        s0Var.getClass();
        LinkedList linkedList = this.f266925e;
        nh5.a.g(null, linkedList.size() > 0);
        LinkedList linkedList2 = new LinkedList();
        int size = linkedList.size();
        for (int i17 = 0; i17 < size; i17++) {
            linkedList2.add(3);
        }
        new d4(s0Var.getActivity(), o0.f266927a).f(linkedList, linkedList2, null);
    }
}
